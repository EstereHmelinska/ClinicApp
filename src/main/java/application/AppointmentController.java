package application;

import java.sql.*;
import java.time.LocalTime;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AppointmentController {
    @FXML private Label lblPatientName;
    @FXML private DatePicker dpAppointment;
    @FXML private TextField txtTime;
    @FXML private Button btnBook, btnBack, btnSaveNotes;
    @FXML private TableView<Appointment> tblAppointments;
    @FXML private TableColumn<Appointment,java.time.LocalDate> colDate;
    @FXML private TableColumn<Appointment,LocalTime> colTime;
    @FXML private TextArea txtNotes;

    private Patient currentPatient;
    private ObservableList<Appointment> appointmentdata = FXCollections.observableArrayList();

    public void initData(Patient patient) {
        this.currentPatient = patient;
        lblPatientName.setText("Patient: " + patient.getName());
        loadAppointments();
    }

    @FXML
    public void initialize() {
        colDate.setCellValueFactory(new PropertyValueFactory<Appointment, java.time.LocalDate>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<Appointment, LocalTime>("time"));
        tblAppointments.setItems(appointmentdata);

        btnBook.setOnAction(e -> {
            if (dpAppointment.getValue() == null || txtTime.getText().trim().isEmpty())
                return;
         
            try (Connection conn = Database.methodConnect();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO appointments(patient_id,appt_date,appt_time) VALUES(?,?,?)")) {
                ps.setInt(1, currentPatient.getId());
                ps.setDate(2, java.sql.Date.valueOf(dpAppointment.getValue()));
                ps.setTime(3, java.sql.Time.valueOf(LocalTime.parse(txtTime.getText().trim())));
                ps.executeUpdate();
                loadAppointments();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        tblAppointments.getSelectionModel().selectedItemProperty().addListener((obs,old,sel) -> {
            txtNotes.setText(sel == null ? "" : sel.getNotes());
        });

        btnSaveNotes.setOnAction(e -> {
            Appointment sel = tblAppointments.getSelectionModel().getSelectedItem();
            if (sel == null) return;
        
            try (Connection conn = Database.methodConnect();
                PreparedStatement ps = conn.prepareStatement("UPDATE appointments SET notes=? WHERE id=?")) {
                ps.setString(1, txtNotes.getText());
                ps.setInt(2, sel.getId());
                ps.executeUpdate();
                loadAppointments();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            loadAppointments();
        });

        btnBack.setOnAction(e -> {
            Main.appointmentStage.hide();
            Main.checkInStage.show();
        });
    }

    private void loadAppointments() {
    	appointmentdata.clear();
   
        try (Connection conn = Database.methodConnect();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM appointments WHERE patient_id=? ORDER BY appt_date, appt_time")) {
            ps.setInt(1, currentPatient.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                	appointmentdata.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getDate("appt_date").toLocalDate(),
                        rs.getTime("appt_time").toLocalTime(),
                        rs.getString("notes")
                    ));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

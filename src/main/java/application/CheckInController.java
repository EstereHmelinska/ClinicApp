package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class CheckInController {
    @FXML private TextField txtSearchPatient;
    @FXML private Button btnSearch, btnNewPatient, btnSelectPatient;
    @FXML private TableView<Patient> tblPatients;
    @FXML private TableColumn<Patient,Integer> colId;
    @FXML private TableColumn<Patient,String> colName;
    @FXML private TableColumn<Patient,LocalDate> colDoB;
    @FXML private TableColumn<Patient,String> colPhoneNr;
    @FXML private Button btnLogOut;

    private final ObservableList<Patient> patientdata = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
      
        colId.setCellValueFactory(new PropertyValueFactory<Patient, Integer>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<Patient, String>("name"));
        colDoB.setCellValueFactory(new PropertyValueFactory<Patient, LocalDate>("dob"));
        colPhoneNr.setCellValueFactory(new PropertyValueFactory<Patient, String>("phone"));
        tblPatients.setItems(patientdata);

        btnSelectPatient.setDisable(true);

        
        btnSearch.setOnAction(e -> refreshPatientTable());

        
        btnNewPatient.setOnAction(e -> {
            Main.newPatientCtrl.clearForm();
            Main.checkInStage.hide();
            Main.newPatientStage.show();
        });

        // Enable Next only when a patient is selected
        tblPatients.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) ->
            btnSelectPatient.setDisable(sel == null)
        );
        
        btnLogOut.setOnAction(e -> {       	
        	Main.checkInStage.hide();
        	Main.loginStage.show();  
        	Main.loginCtrl.clearForm();  
        	
        });

        // Next → go to Appointment screen
        btnSelectPatient.setOnAction(e -> {
            Patient p = tblPatients.getSelectionModel().getSelectedItem();
            Main.appointmentCtrl.initData(p);
            Main.checkInStage.hide();
            Main.appointmentStage.show();
        });
    }

    //re-run the current search and reload the table
    public void refreshPatientTable() {
        loadPatients(txtSearchPatient.getText().trim());
    }

    //execute the SQL and populate the `data` list
    private void loadPatients(String nameFilter) {
        patientdata.clear();
        try (Connection conn = Database.methodConnect();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM patients WHERE name LIKE ? ORDER BY name")) {
            ps.setString(1, "%" + nameFilter + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    patientdata.add(new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getString("phone")
                    ));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

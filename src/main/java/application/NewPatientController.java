package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class NewPatientController {
    @FXML private TextField txtPatientName;
    @FXML private TextField txtPatientDoB;      // format: YYYY-MM-DD
    @FXML private TextField txtPatientPhoneNr;
    @FXML private Button btnSaveNewPatient;

    @FXML
    public void initialize() {
        btnSaveNewPatient.setOnAction(e -> {
            String name  = txtPatientName.getText().trim();
            String dob = txtPatientDoB.getText().trim();
            String phone = txtPatientPhoneNr.getText().trim();

            if (name.isEmpty() || dob.isEmpty()) {
                return;
            }

            try (Connection conn = Database.methodConnect();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO patients(name,dob,phone) VALUES(?,?,?)")) {
                ps.setString(1, name);
                ps.setDate(2, java.sql.Date.valueOf(LocalDate.parse(dob)));
                ps.setString(3, phone.isEmpty() ? null : phone);
                ps.executeUpdate();
                Main.newPatientStage.hide();
                Main.checkInStage.show();
                Main.checkInCtrl.refreshPatientTable();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }

    public void clearForm() {
        txtPatientName.clear();
        txtPatientDoB.clear();
        txtPatientPhoneNr.clear();
    }
}

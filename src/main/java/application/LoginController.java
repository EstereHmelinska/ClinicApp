package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField txtUser;
    @FXML
    private PasswordField txtPass;
    @FXML private Button btnLogin;
    @FXML private Label lblError;
    @FXML private Label lblErrorInvCred;

    @FXML
    public void initialize() {
        btnLogin.setOnAction(e -> {
        	lblError.setText("");
            String user = txtUser.getText().trim();
            String pass = txtPass.getText().trim();
            if (user.isEmpty() || pass.isEmpty()) {
                lblError.setText("Enter both username & password!");
                return;
            }
            
            try (Connection conn = Database.methodConnect();
                 PreparedStatement ps = conn.prepareStatement("SELECT id FROM users WHERE username=? AND password=?")) {
                ps.setString(1, user);
                ps.setString(2, pass);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                    	lblErrorInvCred.setText("");
                        Main.checkInStage.show();
                        Main.loginStage.hide();
                    } else {
                    	lblErrorInvCred.setText("Invalid credentials!");
                    }
                }
            } catch (SQLException ex) {
                lblError.setText("Database error");
                ex.printStackTrace();
            }
        });
              
    }
    public void clearForm() {
        txtUser.clear();
        txtPass.clear();
        lblError.setText("");
    }
 
}

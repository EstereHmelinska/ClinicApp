package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    // Stages
    public static Stage loginStage;
    public static Stage checkInStage;
    public static Stage newPatientStage;
    public static Stage appointmentStage;

    // Controllers
    public static LoginController loginCtrl;
    
    public static CheckInController checkInCtrl;
    public static NewPatientController newPatientCtrl;
    public static AppointmentController appointmentCtrl;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // 1) Login window
        FXMLLoader loginLoader = new FXMLLoader(getClass().getResource("Login.fxml"));
        Parent loginRoot = loginLoader.load();
        loginStage = primaryStage;
        loginStage.setTitle("Clinic System — Login");
        loginStage.setScene(new Scene(loginRoot));
        loginCtrl = loginLoader.getController();

        // 2) Check-In window (hidden initially)
        FXMLLoader checkInLoader = new FXMLLoader(getClass().getResource("CheckIn.fxml"));
        Parent checkInRoot = checkInLoader.load();
        checkInStage = new Stage();
        checkInStage.setTitle("Clinic System — Patient Check-In");
        checkInStage.setScene(new Scene(checkInRoot));
        checkInCtrl = checkInLoader.getController();

        // 2a) New Patient window (hidden)
        FXMLLoader newPatientLoader = new FXMLLoader(getClass().getResource("NewPatient.fxml"));
        Parent newPatientRoot = newPatientLoader.load();
        newPatientStage = new Stage();
        newPatientStage.setTitle("Clinic System — Add New Patient");
        newPatientStage.setScene(new Scene(newPatientRoot));
        newPatientCtrl = newPatientLoader.getController();

        // 3) Appointment window (hidden)
        FXMLLoader appointmentLoader = new FXMLLoader(getClass().getResource("Appointment.fxml"));
        Parent appointmentRoot = appointmentLoader.load();
        appointmentStage = new Stage();
        appointmentStage.setTitle("Clinic System — Appointments & Notes");
        appointmentStage.setScene(new Scene(appointmentRoot));
        appointmentCtrl = appointmentLoader.getController();

        // Show login first
        loginStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

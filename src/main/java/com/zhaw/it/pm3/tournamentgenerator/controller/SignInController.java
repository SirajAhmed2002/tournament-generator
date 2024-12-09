package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.domain.DataModel;
import com.zhaw.it.pm3.tournamentgenerator.persistence.UserDataManager;
import com.zhaw.it.pm3.tournamentgenerator.persons.Administrator;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;


public class SignInController extends BaseMainController {

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private TextField senderEmailTextField;

    @FXML
    private TextField AppPasswordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Button cancelButton;

    @FXML
    private Button confirmButton;

    @FXML
    private Label noAccountAvailable;

    public static boolean isLoginSuccessful = false;

    public static Administrator currentAdmin;

    public static String currentAdminName;

    private MainMenuUIController mainMenuUIController;


    public void setSignInController(MainMenuUIController controller) {
        this.mainMenuUIController = controller;
    }


    @FXML
    private void confirmUser(ActionEvent event) {
        String username = usernameTextField.getText();
        String password = userPasswordField.getText();

        if(isInputValid(username, password)){
            if(UserDataManager.validateCredentials(username, password)){
                handleSuccessfulLogin(username, password);
                closeStageAfterDelay(event);
            } else {
                showError("Invalid username or password");
            }
        } else {
            showError("Please enter a valid username and password");
        }
    }

    @FXML
    private void openNewAccountUI() {
        Stage oldStage = (Stage) noAccountAvailable.getScene().getWindow();
        oldStage.close();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/NewAccountUI.fxml"));
            Parent loginUIParent = loader.load();

            NewAccountController loginController = loader.getController();
            loginController.setNewAccountController(this);
            loginController.setMainMenuUIController(mainMenuUIController);

            Stage stage = new Stage();
            stage.setScene(new Scene(loginUIParent));
            stage.setOnCloseRequest(e -> mainMenuUIController.enableSignInButton());
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Error loading the UI", e.getMessage());
        }
    }

    @FXML
    private void backToMainMenu(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
        mainMenuUIController.enableSignInButton();
    }

    private boolean isInputValid(String username, String password) {
        return username != null && !username.isEmpty() && password != null && !password.isEmpty();
    }

    private void handleSuccessfulLogin(String username, String password){
        mainMenuUIController.changeLoadTournamentButton(false);
        mainMenuUIController.changeStartTournamentButton(false);
        cancelButton.setDisable(true);
        confirmButton.setDisable(true);
        noAccountAvailable.setDisable(true);
        errorLabel.setStyle("-fx-text-fill: green");
        errorLabel.setText("Sign In successful");
        errorLabel.setVisible(true);

        isLoginSuccessful = true;
        NewAccountController.isNewAccountLoginSuccesful = false;

        currentAdminName = username;
        currentAdmin = new Administrator(username);
        currentAdmin.setPassword(password);

        DataModel.getInstance().setCreatorId(username);
    }

    private void closeStageAfterDelay(ActionEvent event) {
        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(e -> {
            ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
            mainMenuUIController.enableSignInButton();
        });
        pause.play();
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}

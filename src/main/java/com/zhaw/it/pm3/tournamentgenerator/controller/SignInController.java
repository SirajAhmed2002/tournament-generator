package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Optional;


public class SignInController extends BaseMainController {

    @FXML
    private Label titleLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private Label errorLabel;

    private MainMenuUIController mainMenuUIController;


    public void initialize() {
        titleLabel.setText("Sign In");
    }

    public void setSignInController(MainMenuUIController controller) {
        this.mainMenuUIController = controller;
    }

    private boolean showConfirmationDialog() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to sign in?");

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    @FXML
    private void confirmUser(ActionEvent event) throws InterruptedException{
        String username = usernameTextField.getText();
        String password = userPasswordField.getText();

        if ((username == null || username.isEmpty()) || (password == null || password.isEmpty())) {
            errorLabel.setText("Please enter a valid username and password");
            errorLabel.setVisible(true);
        } else {
            if (showConfirmationDialog()) {
                errorLabel.setStyle("-fx-text-fill: green");
                errorLabel.setText("Sign In successful");
                errorLabel.setVisible(true);

                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                pause.setOnFinished(e -> ((Stage) ((Node) event.getSource()).getScene().getWindow()).close());
                pause.play();
            }
        }
    }

    @FXML
    private void backToMainMenu(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}

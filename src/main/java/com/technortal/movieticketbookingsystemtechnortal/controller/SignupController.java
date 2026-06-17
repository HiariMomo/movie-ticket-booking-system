package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import com.technortal.movieticketbookingsystemtechnortal.dao.UserDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class SignupController {

    @FXML
    private Label emailIcon;

    @FXML
    private Label lockIcon;

    @FXML
    private Label lockIcon1;

    @FXML
    private TextField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label userIcon;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField emailField;

    private UserDao userDao = new UserDao();

    @FXML
    void signupBtnClicked(ActionEvent event) {
        String name = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        // Check if fields are empty
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Sign Up Error");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields.");
            alert.showAndWait();
            return;
        }

        // Check if passwords match
        if (!password.equals(confirmPassword)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Sign Up Error");
            alert.setHeaderText(null);
            alert.setContentText("Passwords do not match.");
            alert.showAndWait();
            return;
        }

        // Check if email already exists
        if (userDao.emailExists(email)) {
            showAlert("Sign Up Error", "This email is already registered.");
            return;
        }

        // Insert into database
        try {
            User newUser = new User();
            newUser.setUname(name);
            newUser.setEmail(email);
            newUser.setPassword(password);
            userDao.insert(newUser);

            // After inserting new user
            User savedUser = userDao.findByEmail(email);
            com.technortal.movieticketbookingsystemtechnortal.common.Session session =
                    com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance();
            session.setUid(savedUser.getUid());
            session.setName(savedUser.getUname());


            com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().setName(name);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Parent userHomeRoot = CommonUtil.loadFxmlLayout("user-home.fxml");
            stage.setScene(new Scene(userHomeRoot));
            stage.setTitle("User Home");
            stage.show();

        } catch (Exception e) {
            showAlert("Sign Up Error", "Error creating account: " + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void backToLoginClicked(ActionEvent event) {
        CommonUtil.getPrimaryStage().setScene(
                new Scene(CommonUtil.loadFxmlLayout("login.fxml"))
        );
    }

    @FXML
    public void initialize() {
        // Create a FontAwesome HOME icon
        FontIcon signinIcon = new FontIcon(FontAwesomeSolid.USER);
        signinIcon.setIconSize(15); // Set the size of the icon

        // Set the icon as the graphic of your label
        userIcon.setGraphic(signinIcon);
        userIcon.setText("");

        FontIcon passwordIcon = new FontIcon(FontAwesomeSolid.EYE);
        passwordIcon.setIconSize(15); // Set the size of the icon
        lockIcon.setGraphic(passwordIcon);
        lockIcon.setText("");

        FontIcon email = new FontIcon(FontAwesomeSolid.ENVELOPE);
        email.setIconSize(15);

        emailIcon.setGraphic(email);
        emailIcon.setText("");

        FontIcon confirmpassword = new FontIcon(FontAwesomeSolid.LOCK);
        confirmpassword.setIconSize(15); // Set the size of the icon
        lockIcon1.setGraphic(confirmpassword);
        lockIcon1.setText("");
    }

}

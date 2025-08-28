package com.technortal.movieticketbookingsystemtechnortal.controller;

import com.technortal.movieticketbookingsystemtechnortal.common.CommonUtil;
import com.technortal.movieticketbookingsystemtechnortal.dao.AdminDao;
import com.technortal.movieticketbookingsystemtechnortal.dao.UserDao;
import com.technortal.movieticketbookingsystemtechnortal.entity.Admin;
import com.technortal.movieticketbookingsystemtechnortal.entity.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class LoginController {

    @FXML
    private Label lockIcon;

    @FXML
    private Button loginBtn;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label userIcon;

    @FXML
    private TextField usernameField;

    @FXML
    private Hyperlink signupLink;

    private UserDao userDao = new UserDao();
    private AdminDao adminDao = new AdminDao();

    @FXML
    void loginBtnClicked(ActionEvent event) {
        String email = usernameField.getText();
        String password = passwordField.getText();

        Admin admin = adminDao.authenticate(email, password);
        if (admin != null) {
            com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().setName(admin.getName());
            // redirect to admin-home.fxml
            CommonUtil.getPrimaryStage().setScene(new Scene(CommonUtil.loadFxmlLayout("admin-home.fxml")));
            return;
        }

        User user = userDao.authenticate(email, password);
        if (user != null) {
            com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().setUid(user.getUid());
            com.technortal.movieticketbookingsystemtechnortal.common.Session.getInstance().setName(user.getUname());

            // redirect to user-home.fxml
            CommonUtil.getPrimaryStage().setScene(new Scene(CommonUtil.loadFxmlLayout("user-home.fxml")));
            return;
        }

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Failed");
        alert.setHeaderText(null);
        alert.setContentText("Incorrect email or password!");
        alert.showAndWait();
    }

    @FXML
    public void initialize() {
        // Create a FontAwesome HOME icon
        FontIcon signinIcon = new FontIcon(FontAwesomeSolid.USER);
        signinIcon.setIconSize(15); // Set the size of the icon

        // Set the icon as the graphic of your label
        userIcon.setGraphic(signinIcon);
        userIcon.setText(""); // remove default text

        FontIcon passwordIcon = new FontIcon(FontAwesomeSolid.LOCK);
        passwordIcon.setIconSize(15); // Set the size of the icon
        lockIcon.setGraphic(passwordIcon);
        lockIcon.setText("");
    }

    @FXML
    void handleSignup(){
        try {
            // Load the signup scene
            Parent root = FXMLLoader.load(getClass().getResource("/com/technortal/movieticketbookingsystemtechnortal/common/signup.fxml"));
            Stage stage = (Stage) signupLink.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Sign Up");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}




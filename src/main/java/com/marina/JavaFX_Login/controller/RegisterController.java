/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.marina.JavaFX_Login.controller;

import com.marina.JavaFX_Login.App;
import com.marina.JavaFX_Login.model.UserDataValidations;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * FXML Controller class
 *
 * @author marinabenvil
 */
public class RegisterController implements Initializable {

    @FXML
    private TextField usuariotext;
    @FXML
    private TextField idtext;
    @FXML
    private TextField birthdaytext;
    @FXML
    private TextField postalcodetext;
    @FXML
    private PasswordField passwordtext;
    @FXML
    private Label realage;
    @FXML
    private Button registerbutton;
    @FXML
    private Button cleanbutton;
    @FXML
    private Label messageslabel;
    @FXML
    private PasswordField passwordtext2;
    @FXML
    private TextField emailtext;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       cleanbutton.setVisible(false);
       configuracionBottones();
    }

    @FXML
    public void validateFields(ActionEvent event) {

        String username = usuariotext.getText();
        String idtexto = idtext.getText();
        String birthday = birthdaytext.getText();
        String postaltext = postalcodetext.getText();
        String pass1 = passwordtext.getText();
        String pass2 = passwordtext2.getText();
        String emailtexto = emailtext.getText();
        messageslabel.setStyle("-fx-text-fill:red;");
        realage.setText(Integer.toString(UserDataValidations.calculateAge(birthday)));
        if (UserDataValidations.checkName(username) == false) {
            messageslabel.setText("Incorrect Username");
        } else if (UserDataValidations.checkld(1, idtexto) == false) {
            messageslabel.setText("Incorrect Id");
        } else if (UserDataValidations.checkFormatDate(birthday) == false) {
            messageslabel.setText("Incorrect Date");
        }else if (UserDataValidations.checkEmail(emailtexto)==false) {
            messageslabel.setText("Incorrect Email");
        } else if (UserDataValidations.checkPostalCode(postaltext) == false) {
            messageslabel.setText("Incorrect Postal Code");
        } else if (pass1.isEmpty()) {
            messageslabel.setText("The Password must not be null");
        }  else if (!pass1.equals(pass2)) {
            messageslabel.setText("The Password must be the same");
        } else {
            messageslabel.setStyle("-fx-text-fill:green;");
            messageslabel.setText("Registered Correctly");
            cleanbutton.setVisible(true);
            registerbutton.setDisable(true);
            saveToCSV(username, idtexto, birthday, postaltext, emailtexto);

        }

    }
    @FXML
    private void saveToCSV(String user, String id, String bday, String cp, String email) {
    try (FileWriter fw = new FileWriter("users.csv", true);
        BufferedWriter bw = new BufferedWriter(fw);
        PrintWriter out = new PrintWriter(bw)) {
        out.println(user + "," + id + "," + bday + "," + cp + "," + email);
        
    } catch (IOException e) {
        messageslabel.setText("Error saving to CSV");
        e.printStackTrace();
    }
}

    @FXML
    public void cleanFields(ActionEvent event) {
        usuariotext.setText("");
        idtext.setText("");
        birthdaytext.setText("");
        emailtext.setText("");
        postalcodetext.setText("");
        passwordtext.setText("");
        passwordtext2.setText("");
        realage.setText("");
        messageslabel.setText(""); 
        registerbutton.setDisable(false);
        cleanbutton.setVisible(false);
    }
    
    private void configuracionBottones() {
        TextField[] campos = {
            usuariotext, idtext, birthdaytext, 
            postalcodetext, passwordtext, passwordtext2, emailtext
        };

        for (TextField campo : campos) {
            campo.textProperty().addListener((observable, oldValue, newValue) -> {
                if (registerbutton.isDisable()) {
                    registerbutton.setDisable(false);
                }
            });
        }
    }
    
    @FXML
    private void switchToLogin() throws IOException {
        App.setRoot("FXML/login");
    }
    

}



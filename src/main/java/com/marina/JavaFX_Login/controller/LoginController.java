/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.marina.JavaFX_Login.controller;

import com.marina.JavaFX_Login.App;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


/**
 * FXML Controller class
 *
 * @author marinabenvil
 */
public class LoginController implements Initializable {

    @FXML
    private TextField usuariotext;
    @FXML
    private PasswordField passwordtext;
    @FXML
    private Button loginbutton;
    @FXML
    private Button registerbutton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    @FXML
    private void switchToRegister() throws IOException {
        App.setRoot("FXML/register");
    }
    
}

package com.fatma.proyecto.controller;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.fatma.proyecto.config.StageManager;
import com.fatma.proyecto.services.EmpleadoService;
import com.fatma.proyecto.view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


@Controller
public class LoginController implements Initializable{

	@FXML
    private Button btnLogin;

    @FXML
    private PasswordField password;

    @FXML
    private TextField username;

    @FXML
    private Label lblLogin;
    
    @Autowired
    private EmpleadoService userService;
    
    @Lazy
    @Autowired
    private StageManager stageManager;
    
        
	@FXML
    private void login(ActionEvent event) throws IOException{
	 
	 // Admin (credenciales admin/admin)
	 if ("admin".equals(getUsername()) && "admin".equals(getPassword())) {
	        stageManager.switchScene(FxmlView.ADMIN);
	        return;
	  }
	 
	//Empleados	
    	if(userService.authenticate(getUsername(), getPassword())){
    		    		
    		  String rol = userService.getEmpleadoLogueado().getRol();

    	        if ("SECRETARIADO".equals(rol)) {
    	            stageManager.switchScene(FxmlView.SECRETARIADO);
    	        } else if ("ENFERMERIA".equals(rol)) {
    	            stageManager.switchScene(FxmlView.ENFERMERIA);
    	        } else if ("CIRUJANO".equals(rol)) {
    	            stageManager.switchScene(FxmlView.CIRUJANO);}
    		
    	}else{
    		lblLogin.setText("Usuario o contraseña incorrectos.");
    	}
    }
	
	public String getPassword() {
		return password.getText();
	}

	public String getUsername() {
		return username.getText();
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}

}

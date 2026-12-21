package com.fatma.proyecto.controller;

import javafx.event.ActionEvent;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.fatma.proyecto.config.StageManager;
import com.fatma.proyecto.services.EmpleadoService;
import com.fatma.proyecto.view.FxmlView;

import javafx.fxml.FXML;


@Controller
public class MenuController {
  
	@Lazy @Autowired private StageManager stageManager;
    @Autowired private EmpleadoService userService;

    @FXML
    private void logout(ActionEvent event) throws IOException {
        userService.logout();
        stageManager.switchScene(FxmlView.LOGIN);
    }

    @FXML
    private void goUsers(ActionEvent event) throws IOException {
        stageManager.switchScene(FxmlView.USER);
    }
}

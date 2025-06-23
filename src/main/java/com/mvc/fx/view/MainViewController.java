package com.mvc.fx.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainViewController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void clickCustomer(){
        welcomeText.setText("Hi Customer");
    }
}
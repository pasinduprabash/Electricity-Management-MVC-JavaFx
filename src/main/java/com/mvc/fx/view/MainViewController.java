package com.mvc.fx.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Button;

import java.io.IOException;
import java.net.URL;

public class MainViewController {

    @FXML
    private AnchorPane contentPane;

    @FXML
    private Button btnCustomer, btnMeter, btnMeterReading, btnStaff,
            btnTariff, btnBill, btnPayment, btnLogout;

    @FXML
    public void initialize() {
        btnCustomer.setOnAction(e -> loadUI("CustomerView"));
        btnMeter.setOnAction(e -> loadUI("MeterView"));
        btnMeterReading.setOnAction(e -> loadUI("MeterReadingView"));
        btnStaff.setOnAction(e -> loadUI("StaffView"));
        btnTariff.setOnAction(e -> loadUI("TariffView"));
        btnBill.setOnAction(e -> loadUI("BillView"));
        btnPayment.setOnAction(e -> loadUI("PaymentView"));
        btnLogout.setOnAction(e -> System.out.println("Logout clicked"));
    }

    private void loadUI(String fxmlName) {
        try {
            String fxmlPath = "/com/mvc/fx/" + fxmlName + ".fxml";
            URL fxmlLocation = getClass().getResource(fxmlPath);
            Parent root = FXMLLoader.load(fxmlLocation);
            contentPane.getChildren().setAll(root);

        } catch (IOException e) {
            System.err.println("Error loading FXML: " + fxmlName);
            e.printStackTrace();
        }
    }
}

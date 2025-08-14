module com.mvc.fx.electricitymanagementmvcjavafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.desktop;
    requires static lombok;

    opens com.mvc.fx to javafx.fxml;
    exports com.mvc.fx;
    exports com.mvc.fx.view;
    opens com.mvc.fx.view to javafx.fxml;
    exports com.mvc.fx.controller;
    opens com.mvc.fx.controller to javafx.fxml;
}
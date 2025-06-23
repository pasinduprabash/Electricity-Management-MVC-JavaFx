module com.mvc.fx.electricitymanagementmvcjavafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.mvc.fx to javafx.fxml;
    exports com.mvc.fx;
    exports com.mvc.fx.view;
    opens com.mvc.fx.view to javafx.fxml;
}
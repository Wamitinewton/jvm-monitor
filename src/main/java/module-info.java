module com.newton.jdkmonitor {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.management;

    opens com.newton.jdkmonitor to javafx.fxml;
    opens com.newton.jdkmonitor.ui to javafx.fxml;
    opens com.newton.jdkmonitor.ui.controller to javafx.fxml;

    exports com.newton.jdkmonitor;
    exports com.newton.jdkmonitor.ui;
    exports com.newton.jdkmonitor.ui.controller;
    exports com.newton.jdkmonitor.model;
    exports com.newton.jdkmonitor.service;
}
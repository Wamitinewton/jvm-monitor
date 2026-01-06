package com.newton.jdkmonitor.ui;

import com.newton.jdkmonitor.ui.controller.MainController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public class MainView {

    private final Scene scene;
    private final MainController controller;

    public MainView() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/newton/jdkmonitor/ui/main.fxml")
        );

        Parent root = loader.load();
        this.controller = loader.getController();
        this.scene = new Scene(root, 1200, 800);
    }

    public Scene getScene() {
        return scene;
    }

    public MainController getController() {
        return controller;
    }
}

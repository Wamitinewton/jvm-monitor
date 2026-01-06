package com.newton.jdkmonitor;

import com.newton.jdkmonitor.ui.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class JvmMonitorApplication extends Application {

    private MainView mainView;

    @Override
    public void start(Stage primaryStage) throws Exception {
        mainView = new MainView();

        primaryStage.setTitle("JVM Monitor - Professional Java Monitoring Tool");
        primaryStage.setScene(mainView.getScene());
        primaryStage.setMinWidth(1000);
        primaryStage.setMinHeight(700);

        primaryStage.setOnCloseRequest(e -> shutdown());

        primaryStage.show();
    }

    private void shutdown() {
        if (mainView != null && mainView.getController() != null) {
            mainView.getController().shutdown();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

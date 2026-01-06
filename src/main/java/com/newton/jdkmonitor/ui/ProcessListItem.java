package com.newton.jdkmonitor.ui;

import com.newton.jdkmonitor.model.ProcessInfo;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ProcessListItem extends HBox {

    private final ProcessInfo processInfo;
    private final Label nameLabel;
    private final Label pidLabel;
    private final Label mainClassLabel;

    public ProcessListItem(ProcessInfo processInfo) {
        this.processInfo = processInfo;
        this.nameLabel = new Label(processInfo.getName());
        this.pidLabel = new Label("PID: " + processInfo.getPid());
        this.mainClassLabel = new Label(processInfo.getMainClass());

        setupStyles();
        setupLayout();
    }

    private void setupStyles() {
        nameLabel.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-text-fill: #1f2937; " +
                        "-fx-font-weight: 600;"
        );

        pidLabel.setStyle(
                "-fx-font-size: 11px; " +
                        "-fx-text-fill: #6b7280; " +
                        "-fx-font-weight: 500;"
        );

        mainClassLabel.setStyle(
                "-fx-font-size: 11px; " +
                        "-fx-text-fill: #9ca3af; " +
                        "-fx-font-style: italic;"
        );

        setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 6px; " +
                        "-fx-border-color: #e5e7eb; " +
                        "-fx-border-radius: 6px; " +
                        "-fx-border-width: 1px; " +
                        "-fx-padding: 12px; " +
                        "-fx-cursor: hand;"
        );

        setOnMouseEntered(e -> setStyle(getStyle() + "-fx-background-color: #f9fafb;"));
        setOnMouseExited(e -> setStyle(getStyle().replace("-fx-background-color: #f9fafb;", "")));
    }

    private void setupLayout() {
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(12);
        setPadding(new Insets(12));

        VBox textBox = new VBox(4);
        textBox.getChildren().addAll(nameLabel, mainClassLabel);
        HBox.setHgrow(textBox, Priority.ALWAYS);

        getChildren().addAll(textBox, pidLabel);
    }

    public ProcessInfo getProcessInfo() {
        return processInfo;
    }
}
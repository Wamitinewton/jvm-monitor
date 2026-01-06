package com.newton.jdkmonitor.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ProgressCard extends VBox {

    private final Label titleLabel;
    private final Label usedLabel;
    private final Label maxLabel;
    private final ProgressBar progressBar;

    public ProgressCard(String title) {
        this.titleLabel = new Label(title);
        this.usedLabel = new Label("-");
        this.maxLabel = new Label("-");
        this.progressBar = new ProgressBar(0);

        setupStyles();
        setupLayout();
    }

    private void setupStyles() {
        titleLabel.setStyle(
                "-fx-font-size: 13px; " +
                        "-fx-text-fill: #374151; " +
                        "-fx-font-weight: 600;"
        );

        usedLabel.setStyle(
                "-fx-font-size: 18px; " +
                        "-fx-text-fill: #1f2937; " +
                        "-fx-font-weight: 700;"
        );

        maxLabel.setStyle(
                "-fx-font-size: 12px; " +
                        "-fx-text-fill: #6b7280;"
        );

        progressBar.setPrefWidth(Double.MAX_VALUE);
        progressBar.setPrefHeight(8);
        progressBar.setStyle(
                "-fx-accent: #3b82f6; " +
                        "-fx-background-radius: 4px;"
        );

        setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2); " +
                        "-fx-padding: 20px;"
        );
    }

    private void setupLayout() {
        setSpacing(12);
        setPadding(new Insets(20));

        HBox labelBox = new HBox(8);
        labelBox.setAlignment(Pos.BASELINE_LEFT);
        labelBox.getChildren().addAll(usedLabel, maxLabel);

        getChildren().addAll(titleLabel, labelBox, progressBar);
    }

    public void updateProgress(String used, String max, double percentage) {
        usedLabel.setText(used);
        maxLabel.setText("/ " + max);
        progressBar.setProgress(percentage / 100.0);

        updateProgressColor(percentage);
    }

    private void updateProgressColor(double percentage) {
        String color;
        if (percentage >= 90) {
            color = "#ef4444";
        } else if (percentage >= 70) {
            color = "#f59e0b";
        } else {
            color = "#3b82f6";
        }

        progressBar.setStyle(progressBar.getStyle() + "-fx-accent: " + color + ";");
    }
}

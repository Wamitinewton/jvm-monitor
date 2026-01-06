package com.newton.jdkmonitor.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class StatsCard  extends VBox {

    private final Label titleLabel;
    private final Label valueLabel;


    public StatsCard(String title) {
        this.titleLabel = new Label(title);
        this.valueLabel = new Label("-");

        setupStyles();
        setupLayout();
    }


    private void setupStyles() {
        titleLabel.setStyle(
                "-fx-font-size: 12px; " +
                        "-fx-text-fill: #6b7280; " +
                        "-fx-font-weight: 500;"
        );

        valueLabel.setStyle(
                "-fx-font-size: 24px; " +
                        "-fx-text-fill: #1f2937; " +
                        "-fx-font-weight: 700;"
        );

        setStyle(
                "-fx-background-color: white; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2); " +
                        "-fx-padding: 20px;"
        );
    }

    private void setupLayout() {
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(8);
        setPadding(new Insets(20));
        getChildren().addAll(titleLabel, valueLabel);
    }

    public void setValue(String value) {
        valueLabel.setText(value);
    }

    public void setValueStyle(String style) {
        valueLabel.setStyle(valueLabel.getStyle() + style);
    }
}

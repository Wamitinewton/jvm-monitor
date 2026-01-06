package com.newton.jdkmonitor.ui.controller;

import com.newton.jdkmonitor.model.*;
import com.newton.jdkmonitor.service.JvmMonitorService;
import com.newton.jdkmonitor.service.ProcessDiscoveryService;
import com.newton.jdkmonitor.ui.ProcessListItem;
import com.newton.jdkmonitor.ui.ProgressCard;
import com.newton.jdkmonitor.ui.StatsCard;
import com.newton.jdkmonitor.util.FormatUtils;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.List;

public class MainController {

    @FXML
    private GridPane statsGrid;

    @FXML
    private VBox memoryBox;

    @FXML
    private VBox processListBox;

    @FXML
    private ScrollPane processScrollPane;

    @FXML
    private Button refreshButton;

    private StatsCard threadCountCard;
    private StatsCard loadedClassesCard;
    private StatsCard uptimeCard;
    private StatsCard processCountCard;

    private ProgressCard heapMemoryCard;
    private ProgressCard nonHeapMemoryCard;

    private final JvmMonitorService monitorService;
    private final ProcessDiscoveryService discoveryService;
    private Timeline refreshTimeline;

    public MainController() {
        this.monitorService = new JvmMonitorService();
        this.discoveryService = new ProcessDiscoveryService();
    }

    @FXML
    public void initialize() {
        setupStatsCards();
        setupMemoryCards();
        setupProcessList();
        setupRefreshButton();
        startAutoRefresh();

        refreshAllData();
    }

    private void setupStatsCards() {
        threadCountCard = new StatsCard("Active Threads");
        loadedClassesCard = new StatsCard("Loaded Classes");
        uptimeCard = new StatsCard("Uptime");
        processCountCard = new StatsCard("JVM Processes");

        statsGrid.add(threadCountCard, 0, 0);
        statsGrid.add(loadedClassesCard, 1, 0);
        statsGrid.add(uptimeCard, 0, 1);
        statsGrid.add(processCountCard, 1, 1);
    }

    private void setupMemoryCards() {
        heapMemoryCard = new ProgressCard("Heap Memory");
        nonHeapMemoryCard = new ProgressCard("Non-Heap Memory");

        memoryBox.getChildren().addAll(heapMemoryCard, nonHeapMemoryCard);
    }

    private void setupProcessList() {
        processScrollPane.setFitToWidth(true);
        processScrollPane.setStyle("-fx-background-color: transparent;");
    }

    private void setupRefreshButton() {
        refreshButton.setOnAction(e -> refreshAllData());
    }

    private void startAutoRefresh() {
        refreshTimeline = new Timeline(
                new KeyFrame(Duration.seconds(2), e -> refreshCurrentJvmStats())
        );
        refreshTimeline.setCycleCount(Timeline.INDEFINITE);
        refreshTimeline.play();
    }

    private void refreshAllData() {
        refreshCurrentJvmStats();
        refreshProcessList();
    }

    private void refreshCurrentJvmStats() {
        Platform.runLater(() -> {
            JvmStats stats = monitorService.collectStats();
            updateStatsCards(stats);
            updateMemoryCards(stats.getMemoryStats());
        });
    }

    private void refreshProcessList() {
        Platform.runLater(() -> {
            List<ProcessInfo> processes = discoveryService.discoverJvmProcesses();
            updateProcessList(processes);
            processCountCard.setValue(String.valueOf(processes.size()));
        });
    }

    private void updateStatsCards(JvmStats stats) {
        ThreadStats threadStats = stats.getThreadStats();
        ClassLoadingStats classStats = stats.getClassLoadingStats();

        threadCountCard.setValue(String.valueOf(threadStats.getThreadCount()));
        loadedClassesCard.setValue(String.valueOf(classStats.getLoadedClassCount()));
        uptimeCard.setValue(FormatUtils.formatUptime(stats.getUptime()));
    }

    private void updateMemoryCards(MemoryStats memoryStats) {
        heapMemoryCard.updateProgress(
                FormatUtils.formatBytes(memoryStats.getHeapUsed()),
                FormatUtils.formatBytes(memoryStats.getHeapMax()),
                memoryStats.getHeapUsagePercentage()
        );

        nonHeapMemoryCard.updateProgress(
                FormatUtils.formatBytes(memoryStats.getNonHeapUsed()),
                FormatUtils.formatBytes(memoryStats.getNonHeapMax()),
                memoryStats.getNonHeapUsagePercentage()
        );
    }

    private void updateProcessList(List<ProcessInfo> processes) {
        processListBox.getChildren().clear();

        processes.forEach(process -> {
            ProcessListItem item = new ProcessListItem(process);
            processListBox.getChildren().add(item);
        });
    }

    public void shutdown() {
        if (refreshTimeline != null) {
            refreshTimeline.stop();
        }
    }
}
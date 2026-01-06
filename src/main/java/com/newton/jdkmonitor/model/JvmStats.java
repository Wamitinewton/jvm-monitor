package com.newton.jdkmonitor.model;

public class JvmStats {
    private final ProcessInfo processInfo;
    private final MemoryStats memoryStats;
    private final ThreadStats threadStats;
    private final ClassLoadingStats classLoadingStats;
    private final long uptime;

    public JvmStats(ProcessInfo processInfo, MemoryStats memoryStats,
                    ThreadStats threadStats, ClassLoadingStats classLoadingStats,
                    long uptime) {
        this.processInfo = processInfo;
        this.memoryStats = memoryStats;
        this.threadStats = threadStats;
        this.classLoadingStats = classLoadingStats;
        this.uptime = uptime;
    }

    public ProcessInfo getProcessInfo() {
        return processInfo;
    }

    public MemoryStats getMemoryStats() {
        return memoryStats;
    }

    public ThreadStats getThreadStats() {
        return threadStats;
    }

    public ClassLoadingStats getClassLoadingStats() {
        return classLoadingStats;
    }

    public long getUptime() {
        return uptime;
    }
}
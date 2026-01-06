package com.newton.jdkmonitor.model;

public class ThreadStats {
    private final int threadCount;
    private final int peakThreadCount;
    private final int daemonThreadCount;
    private final long totalStartedThreadCount;

    public ThreadStats(int threadCount, int peakThreadCount, int daemonThreadCount, long totalStartedThreadCount) {
        this.threadCount = threadCount;
        this.peakThreadCount = peakThreadCount;
        this.daemonThreadCount = daemonThreadCount;
        this.totalStartedThreadCount = totalStartedThreadCount;
    }

    public int getThreadCount() {
        return threadCount;
    }

    public int getPeakThreadCount() {
        return peakThreadCount;
    }

    public int getDaemonThreadCount() {
        return daemonThreadCount;
    }

    public long getTotalStartedThreadCount() {
        return totalStartedThreadCount;
    }
}

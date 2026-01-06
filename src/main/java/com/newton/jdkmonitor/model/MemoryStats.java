package com.newton.jdkmonitor.model;

public class MemoryStats {
    private final long heapUsed;
    private final long heapMax;
    private final long heapCommitted;
    private final long nonHeapUsed;
    private final long nonHeapMax;
    private final long nonHeapCommitted;


    public MemoryStats(long heapUsed, long heapMax, long heapCommitted,
                       long nonHeapUsed, long nonHeapMax, long nonHeapCommitted) {
        this.heapUsed = heapUsed;
        this.heapMax = heapMax;
        this.heapCommitted = heapCommitted;
        this.nonHeapUsed = nonHeapUsed;
        this.nonHeapMax = nonHeapMax;
        this.nonHeapCommitted = nonHeapCommitted;
    }

    public long getHeapUsed() {
        return heapUsed;
    }

    public long getHeapMax() {
        return heapMax;
    }

    public long getHeapCommitted() {
        return heapCommitted;
    }

    public long getNonHeapUsed() {
        return nonHeapUsed;
    }

    public long getNonHeapMax() {
        return nonHeapMax;
    }

    public long getNonHeapCommitted() {
        return nonHeapCommitted;
    }

    public double getHeapUsagePercentage() {
        return heapMax > 0 ? (heapUsed * 100.0) / heapMax : 0.0;
    }

    public double getNonHeapUsagePercentage() {
        return nonHeapMax > 0 ? (nonHeapUsed * 100.0) / nonHeapMax : 0.0;
    }
}

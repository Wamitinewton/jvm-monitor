package com.newton.jdkmonitor.model;

public class ClassLoadingStats {
    private final long loadedClassCount;
    private final long totalLoadedClassCount;
    private final long unloadedClassCount;

    public ClassLoadingStats(long loadedClassCount, long totalLoadedClassCount,
                             long unloadedClassCount) {
        this.loadedClassCount = loadedClassCount;
        this.totalLoadedClassCount = totalLoadedClassCount;
        this.unloadedClassCount = unloadedClassCount;
    }

    public long getLoadedClassCount() {
        return loadedClassCount;
    }

    public long getTotalLoadedClassCount() {
        return totalLoadedClassCount;
    }

    public long getUnloadedClassCount() {
        return unloadedClassCount;
    }
}

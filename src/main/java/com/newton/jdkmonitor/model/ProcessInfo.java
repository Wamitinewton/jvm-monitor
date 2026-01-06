package com.newton.jdkmonitor.model;

public class ProcessInfo {
    private final long pid;
    private final String name;
    private final String mainClass;
    private final String jvmVersion;
    private final long startTime;

    public ProcessInfo(long pid, String name, String mainClass, String jvmVersion, long startTime) {
        this.pid = pid;
        this.name = name;
        this.mainClass = mainClass;
        this.jvmVersion = jvmVersion;
        this.startTime = startTime;
    }


    public long getPid() {
        return pid;
    }

    public String getName() {
        return name;
    }

    public String getMainClass() {
        return mainClass;
    }

    public String getJvmVersion() {
        return jvmVersion;
    }

    public long getStartTime() {
        return startTime;
    }

    @Override
    public String toString() {
        return String.format("PID: %d | %s", pid, name);
    }
}

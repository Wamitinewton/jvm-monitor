package com.newton.jdkmonitor.service;

import com.newton.jdkmonitor.model.*;

import java.lang.management.*;

public class JvmMonitorService {

    private final MemoryMXBean memoryMXBean;
    private final ThreadMXBean threadMXBean;
    private final ClassLoadingMXBean classLoadingMXBean;
    private final RuntimeMXBean runtimeMXBean;

    public JvmMonitorService() {
        this.memoryMXBean = ManagementFactory.getMemoryMXBean();
        this.threadMXBean = ManagementFactory.getThreadMXBean();
        this.classLoadingMXBean = ManagementFactory.getClassLoadingMXBean();
        this.runtimeMXBean = ManagementFactory.getRuntimeMXBean();
    }


    public JvmStats collectStats() {
        ProcessInfo processInfo = getCurrentProcessInfo();
        MemoryStats memoryStats = collectMemoryStats();
        ThreadStats threadStats = collectThreadStats();
        ClassLoadingStats classLoadingStats = collectClassLoadingStats();
        long uptime = runtimeMXBean.getUptime();

        return new JvmStats(processInfo, memoryStats, threadStats, classLoadingStats, uptime);
    }



    private ProcessInfo getCurrentProcessInfo() {
        long pid = ProcessHandle.current().pid();
        String name = runtimeMXBean.getName();
        String mainClass = System.getProperty("sun.java.command", "Unknown");
        String jvmVersion = System.getProperty("java.version");
        long startTime = runtimeMXBean.getStartTime();

        return new ProcessInfo(pid, name, mainClass, jvmVersion, startTime);
    }

    private MemoryStats collectMemoryStats() {
        MemoryUsage heapUsage = memoryMXBean.getHeapMemoryUsage();
        MemoryUsage nonHeapUsage = memoryMXBean.getNonHeapMemoryUsage();

        return new MemoryStats(
                heapUsage.getUsed(),
                heapUsage.getMax(),
                heapUsage.getCommitted(),
                nonHeapUsage.getUsed(),
                nonHeapUsage.getMax(),
                nonHeapUsage.getCommitted()
        );
    }

    private ThreadStats collectThreadStats() {
        return new ThreadStats(
                threadMXBean.getThreadCount(),
                threadMXBean.getPeakThreadCount(),
                threadMXBean.getDaemonThreadCount(),
                threadMXBean.getTotalStartedThreadCount()
        );
    }

    private ClassLoadingStats collectClassLoadingStats() {
        return new ClassLoadingStats(
                classLoadingMXBean.getLoadedClassCount(),
                classLoadingMXBean.getTotalLoadedClassCount(),
                classLoadingMXBean.getUnloadedClassCount()
        );
    }
}

package com.newton.jdkmonitor.service;

import com.newton.jdkmonitor.model.ProcessInfo;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ProcessDiscoveryService {

    public List<ProcessInfo> discoverJvmProcesses() {
        List<ProcessInfo> processes = new ArrayList<>();

        ProcessHandle.allProcesses()
                .filter(this::isJavaProcess)
                .forEach(handle -> {
                    ProcessInfo info = createProcessInfo(handle);
                    processes.add(info);
                });

        return processes;
    }


    private boolean isJavaProcess(ProcessHandle handle) {
        return handle.info().command()
                .map(cmd -> cmd.contains("java") || cmd.contains("java.exe"))
                .orElse(false);
    }


    private ProcessInfo createProcessInfo(ProcessHandle handle) {
        long pid = handle.pid();
        String name = extractProcessName(handle);
        String mainClass = extractMainClass(handle);
        String jvmVersion = System.getProperty("java.version");
        long startTime = handle.info().startInstant()
                .map(Instant::toEpochMilli)
                .orElse(-1L);

        return new ProcessInfo(pid, name, mainClass, jvmVersion, startTime);
    }


    private String extractProcessName(ProcessHandle handle) {
        return handle.info().command()
                .map(cmd -> {
                    int lastSlash = Math.max(cmd.lastIndexOf('/'), cmd.lastIndexOf('\\'));
                    return lastSlash >= 0 ? cmd.substring(lastSlash + 1) : cmd;
                })
                .orElse("Unknown");
    }

    private String extractMainClass(ProcessHandle handle) {
        return handle.info().arguments()
                .map(args -> {
                    for (String arg: args) {
                        if (!arg.startsWith("-") && arg.contains(".")) {
                            return arg;
                        }
                    }
                    return "Unknown";
                })
                .orElse("Unknown");

    }
}

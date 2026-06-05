package org.yakovenko.config;

public record ScanConfig(
    String host,
    int startPort,
    int endPort,
    int timeout,
    Boolean openOnly){
}

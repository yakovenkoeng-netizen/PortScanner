package org.yakovenko.model;

public class ScanResult {
    private int port;
    private boolean open;
    private String service;


    public ScanResult(int port, boolean status, String service) {
        this.port = port;
        this.open = status;
        this.service = service;
    }

    public int getPort() {
        return port;
    }

    public boolean isStatus() {
        return open;
    }

    public String getService() {
        return service;
    }

    public void setStatus(boolean status) {
        this.open = open;
    }

    public void setService(String service) {
        this.service = service;
    }

    public void setPort(int port) {
        this.port = port;
    }

    @Override
    public String toString() {
        return port + ": " + (open ? "OPEN" : "closed") + (service != null ? " (" + service + ")" : "");
    }
}

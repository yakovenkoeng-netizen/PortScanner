package org.yakovenko;

import org.yakovenko.config.ArgumentParser;
import org.yakovenko.config.ScanConfig;
import org.yakovenko.model.ScanResult;
import org.yakovenko.service.PortChecker;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            ScanConfig config = ArgumentParser.parse(args);
            PortChecker portChecker = new PortChecker();
            List<ScanResult> scanResults = new ArrayList<>();

            System.out.println("PortScanner starting:");


            for (int port = config.startPort(); port <= config.endPort(); port++) {
                ScanResult result = portChecker.checkPort(config.host(), port, config.timeout());
                scanResults.add(result);
            }
            if (config.openOnly()) {
                System.out.println("Open ports:");
                for (ScanResult res : scanResults) {
                    if (res.isStatus()) {
                        System.out.println(res.getPort() + " - " + (res.getService() != null ? res.getService() : "unknown"));
                    }
                }
            } else {
                for (ScanResult res : scanResults) {
                    String statusStr = res.isStatus() ? "OPEN" : "closed";
                    System.out.println("Port " + res.getPort() + ": " + statusStr + (res.getService() != null ? " (" + res.getService() + ")" : ""));
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Usage: java org.yakovenko.Main <host> <startPort> <endPort> [timeout] [--open-only]");
            System.exit(1);

        }
    }

}
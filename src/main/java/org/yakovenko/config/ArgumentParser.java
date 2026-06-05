package org.yakovenko.config;


public class ArgumentParser {
    public static ScanConfig parse(String[] args) throws IllegalArgumentException {
        if (args.length < 3) {
            throw new IllegalArgumentException("Invalid number of arguments");
        }
        String host = args[0];
        int startPort = Integer.parseInt(args[1]);
        int endPort = Integer.parseInt(args[2]);
        int timeout = 1000;
        boolean openOnly = false;
        for (int i = 3; i < args.length; i++) {
            String arg = args[i];
            if (arg.equals("--open-only")) {
                openOnly = true;
            } else {
                try {
                    timeout = Integer.parseInt(arg);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid timeout value");
                }
            }
        }return new ScanConfig(host,startPort,endPort,timeout,openOnly);
    }
}

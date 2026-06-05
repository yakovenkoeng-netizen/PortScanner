package org.yakovenko.service;

import org.yakovenko.model.ScanResult;

import java.io.IOException;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

public class PortChecker {
    private static final Map<Integer, String> PORT_SERVICE_MAP = new HashMap<>();
    static {
        PORT_SERVICE_MAP.put(22, "SSH");
        PORT_SERVICE_MAP.put(23, "Telnet");
        PORT_SERVICE_MAP.put(25, "SMTP");
        PORT_SERVICE_MAP.put(80, "HTTP");
        PORT_SERVICE_MAP.put(443, "HTTPS");
        PORT_SERVICE_MAP.put(8000,"HTTP-alt");
    }


    public ScanResult checkPort(String host, int port, int timeout) {
        SocketAddress socketAddress = new InetSocketAddress(host, port);

        try(Socket socket = new Socket()){
            socket.connect(socketAddress, timeout);
            return new ScanResult(port, true, getService(port));
        }catch (ConnectException e){
            return new ScanResult(port, false, null);
        }catch (SocketTimeoutException e){
            return new ScanResult(port, false, null);
        }catch (IOException e){
            return new ScanResult(port, false, null);
        }
    }
    public String getService(int port) {
        return PORT_SERVICE_MAP.get(port);
    }

}




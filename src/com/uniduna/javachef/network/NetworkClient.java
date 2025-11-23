package com.uniduna.javachef.network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class NetworkClient {

    public String getDailySpecial() {
        try (Socket socket = new Socket("localhost", 8080)) {
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            return input.readLine();
        } catch (Exception e) {
            return "Could not connect to server.";
        }
    }
}
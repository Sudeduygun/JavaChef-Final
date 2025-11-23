package com.uniduna.javachef.network;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class SimpleServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Server is running...");

            while (true) {
                try (Socket socket = serverSocket.accept()) {
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                    out.println("Daily Menu: Meatballs & Piyaz (Date: " + new Date() + ")");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
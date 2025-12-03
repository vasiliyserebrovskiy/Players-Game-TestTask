package com.sitool.server;

import com.sitool.dto.Message;
import com.sitool.transfer.MessageCodec;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Class MessageRouterServer
 * A simple server that routes messages between connected players.
 */
public class MessageRouterServer {
    private final Map<String, PrintWriter> clients = new ConcurrentHashMap<>();

    public void start(int port) throws Exception {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server started on port " + port);

        while (true) {
            Socket socket = serverSocket.accept();
            new Thread(() -> handleClient(socket)).start();
        }
    }

    private void handleClient(Socket socket) {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // First message — playerId
            String playerId = in.readLine();
            clients.put(playerId, out);

            System.out.println("Player connected: " + playerId);

            String line;
            while ((line = in.readLine()) != null) {
                Message msg = MessageCodec.decode(line);

                PrintWriter targetOut = clients.get(msg.getTo());
                if (targetOut != null) {
                    targetOut.println(line);
                } else {
                    System.out.println("Target not found: " + msg.getTo());
                }
            }

        } catch (Exception e) {
            System.out.println("Client disconnected: " + e.getMessage());
        }
    }
}

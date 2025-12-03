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
import java.util.concurrent.CountDownLatch;


/**
 * Class MessageRouterServer.
 * A lightweight socket-based message routing server used to relay messages
 * between connected player applications.
 *
 * Fields:
 * - clients: a thread-safe map storing connected players and their output streams
 * - maxPlayers: maximum number of players the server expects to connect
 *
 * Functionality:
 * - start: opens a server socket, accepts incoming player connections,
 *          and waits until all players finish communication
 * - handleClient: processes incoming messages from a single connected player,
 *                 decodes them, and forwards them to the target recipient
 */
public class MessageRouterServer {
    private final Map<String, PrintWriter> clients = new ConcurrentHashMap<>();
    private final int maxPlayers;

    public MessageRouterServer(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public void start(int port) throws Exception {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server started on port " + port);

        CountDownLatch disconnectLatch = new CountDownLatch(maxPlayers);

        for (int i = 0; i < maxPlayers; i++) {
            Socket socket = serverSocket.accept();
            new Thread(() -> handleClient(socket, disconnectLatch)).start();
        }

        System.out.println("All players connected sockets established.");

        disconnectLatch.await();

        serverSocket.close();
        System.out.println("Server shutting down, all players finished");
    }

    private void handleClient(Socket socket, CountDownLatch latch) {
        String playerId = null;
        try {
            socket.setSoTimeout(500);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            playerId = in.readLine();
            if (playerId != null) {
                clients.put(playerId, out);
                System.out.println("Player connected: " + playerId);

                while (true) {
                    try {
                        String line = in.readLine();
                        if (line == null) break;

                        if (!line.trim().isEmpty()) {
                            try {
                                Message msg = MessageCodec.decode(line);
                                PrintWriter targetOut = clients.get(msg.getTo());
                                if (targetOut != null) {
                                    targetOut.println(line);
                                }
                            } catch (Exception e) {
                                System.out.println("Error decoding msg: " + e.getMessage());
                            }
                        }
                    } catch (java.net.SocketTimeoutException e) {
                        if (socket.isClosed()) break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Client disconnected with error: " + e.getMessage());
        } finally {
            if (playerId != null) {
                clients.remove(playerId);
                System.out.println("Player " + playerId + " removed.");
            }
            try {
                socket.close();
            } catch (Exception ignored) {}

            latch.countDown();
        }
    }
}

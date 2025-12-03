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
 * Class MessageRouterServer
 * A simple server that routes messages between connected players.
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

        // Используем Latch, чтобы дождаться отключения всех игроков
        CountDownLatch disconnectLatch = new CountDownLatch(maxPlayers);

        // 1️⃣ Цикл строго по количеству подключений
        // Мы точно знаем, сколько раз нужно вызвать accept()
        for (int i = 0; i < maxPlayers; i++) {
            Socket socket = serverSocket.accept();
            // Передаем latch в метод обработки
            new Thread(() -> handleClient(socket, disconnectLatch)).start();
        }

        System.out.println("All players connected sockets established.");

        // 2️⃣ Ждём, пока счетчик не станет равен 0 (все игроки выйдут)
        // Это заменяет ваш цикл while(!clients.isEmpty()) и sleep
        disconnectLatch.await();

        // 3️⃣ Закрываем сервер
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

                        // Простая проверка, чтобы не падать на кривых данных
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

            // ВАЖНО: Уменьшаем счетчик активных игроков
            latch.countDown();
        }
    }
}

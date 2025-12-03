package com.sitool.transfer;

import com.sitool.dto.Message;
import com.sitool.player.Player;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Class MessageListener
 * Listens for incoming messages from a socket and delivers them to a player.
 */
public class MessageListener implements Runnable {
    private final Player player;
    private final Socket socket;

    public MessageListener(Player player, Socket socket) {
        this.player = player;
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            String line;
            while ((line = in.readLine()) != null) {
                Message msg = MessageCodec.decode(line);
                player.receiveMessage(msg);
            }

        } catch (Exception e) {
            System.out.println("Listener stopped: " + e.getMessage());
        }
    }
}

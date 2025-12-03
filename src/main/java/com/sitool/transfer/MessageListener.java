package com.sitool.transfer;

import com.sitool.dto.Message;
import com.sitool.player.Player;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Class MessageListener.
 * Listens for incoming messages on a socket and delivers them to a specific Player.
 *
 * Fields:
 * - player: the player who will receive the incoming messages
 * - socket: the socket from which messages are read
 *
 * Functionality:
 * - run: continuously reads lines from the socket, decodes them into Message objects,
 *        and passes them to the player's receiveMessage method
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

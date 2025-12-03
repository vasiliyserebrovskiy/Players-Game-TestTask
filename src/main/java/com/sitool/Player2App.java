package com.sitool;

import com.sitool.player.Player;
import com.sitool.transfer.MessageListener;
import com.sitool.transfer.SocketTransfer;

import java.io.PrintWriter;

/**
 * Player2App class.
 * Entry point for the second player application.
 *
 * This application:
 * - connects to the message router server on localhost:9000,
 * - registers the player with ID "player2",
 * - starts a listener thread for incoming messages,
 * - starts the main player thread for sending messages.
 */
public class Player2App {
    public static void main(String[] args) throws Exception {
        SocketTransfer transfer = new SocketTransfer("localhost", 9000);
        Player player2 = new Player("player2", transfer, false);

        new PrintWriter(transfer.getSocket().getOutputStream(), true).println("player2");

        new Thread(new MessageListener(player2, transfer.getSocket())).start();
        new Thread(player2).start();
    }
}

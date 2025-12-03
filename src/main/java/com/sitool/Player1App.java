package com.sitool;

import com.sitool.player.Player;
import com.sitool.transfer.MessageListener;
import com.sitool.transfer.SocketTransfer;

import java.io.PrintWriter;

/**
 * Class Player1App
 * Entry point for the first player application.
 * Connects to the message router server on localhost:9000,
 * registers the player with ID "player1", and starts threads for
 * listening to incoming messages and handling player actions.
 */
public class Player1App {
    public static void main(String[] args) throws Exception {
        SocketTransfer transfer = new SocketTransfer("localhost", 9000);
        Player player1 = new Player("player1", transfer, true);

        new PrintWriter(transfer.getSocket().getOutputStream(), true).println("player1");

        new Thread(new MessageListener(player1, transfer.getSocket())).start();
        new Thread(player1).start();
    }
}

package com.sitool;

import com.sitool.player.Player;
import com.sitool.transfer.InMemoryTransfer;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        System.out.flush();
        InMemoryTransfer transfer = new InMemoryTransfer();

        Player playerOne = new Player("player1", transfer, true);
        Player playerTwo = new Player("player2", transfer, false);

        transfer.register(playerOne);
        transfer.register(playerTwo);

        Thread threadOne = new Thread(playerOne);
        Thread threadTwo = new Thread(playerTwo);
        System.out.println("Before starting players processes!");
        System.out.flush();
        threadOne.start();
        threadTwo.start();

        try {
            threadOne.join();
            threadTwo.join();
        } catch (InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.flush();
        }

        System.out.println("All players send 10 messages and receive 10 messages. Program ends.");
        System.out.flush();
    }
}

package com.sitool.player;

import com.sitool.dto.Message;
import com.sitool.transfer.MessageTransfer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Class Player.
 * Defines a player who can send and receive messages.
 */
public class Player implements Runnable {
    private final String id;
    private final MessageTransfer transfer; // define transfer mechanism using interface!
    private final BlockingQueue<Message> inbox = new LinkedBlockingQueue<>();
    private int ingoingCounter = 0;
    private int outgoingCounter = 0;
    private final boolean initiator;

    public Player(String id, MessageTransfer transfer, boolean initiator) {
        this.id = id;
        this.transfer = transfer;
        this.initiator = initiator;
    }

    public String getId() {
        return id;
    }

    public void receiveMessage(Message message) {
        ingoingCounter++;
        inbox.add(message);
    }

    public void sendMessage(String targetId, String body) {
        outgoingCounter++;
        Message message = new Message(targetId, body);
        transfer.send(targetId, message);
    }

    @Override
    public void run() {
        try {
            if (initiator) {
                sendMessage("player2", "my message " + outgoingCounter);
            }

            while (ingoingCounter < 10 && outgoingCounter < 10) {
                Message msg = inbox.take();
                System.out.println(id + " received: " + msg.getBody());
                String reply = msg.getBody() + "-" + outgoingCounter;
                sendMessage(msg.getFrom(), reply);
//                if (ingoingCounter >= 10 && outgoingCounter >= 10) {
//                    break;
//                }
            }
        } catch (InterruptedException e) {
            System.out.printf("Player %s thread interrupted %s\n", id, e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

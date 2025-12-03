package com.sitool.player;

import com.sitool.dto.Message;
import com.sitool.transfer.MessageTransfer;
import com.sitool.transfer.SocketTransfer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Class Player.
 * Defines a player who can send and receive messages.
 */
public class Player implements Runnable {
    private final String id;
    private final MessageTransfer transfer;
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
        System.out.println("Receive " + message);
        ingoingCounter++;
        inbox.add(message);
    }

    public void sendMessage(String targetId, String body) {
        System.out.println("Sending to " + targetId + " body: " + body);
        outgoingCounter++;
        Message message = new Message(this.id, targetId, body);
        transfer.send(targetId, message);
    }

    @Override
    public void run() {
        try {

            Thread.sleep(500);

            if (initiator) {
                sendMessage("player2", "my message " + outgoingCounter);
            }

            while (ingoingCounter < 10 && outgoingCounter < 10) {
                Message msg = inbox.take(); // блокируемся пока не придёт сообщение
                String reply = msg.getBody() + "-" + outgoingCounter;
                sendMessage(msg.getFrom(), reply);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(id + " finished, closing socket");
            try {
                if (transfer instanceof SocketTransfer) {
                    SocketTransfer st = (SocketTransfer) transfer;
                    st.getSocket().close();
                }
            } catch (Exception ignored) {}
        }
    }
}

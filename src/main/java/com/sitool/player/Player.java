package com.sitool.player;

import com.sitool.dto.Message;
import com.sitool.transfer.MessageTransfer;
import com.sitool.transfer.SocketTransfer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Class Player.
 * Represents a player who can send and receive messages.
 *
 * Fields:
 * - id: unique identifier of the player
 * - transfer: message transfer mechanism (in-memory or socket-based)
 * - inbox: thread-safe queue storing incoming messages
 * - ingoingCounter: number of messages the player has received
 * - outgoingCounter: number of messages the player has sent
 * - initiator: defines whether the player sends the first message
 *
 * Methods:
 * - receiveMessage: receives a message from another player
 * - sendMessage: sends a message to another player
 * - run: executes player logic in a separate thread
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
                Message msg = inbox.take();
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

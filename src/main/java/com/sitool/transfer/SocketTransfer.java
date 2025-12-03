package com.sitool.transfer;

import com.sitool.dto.Message;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Class SocketTransfer.
 * Sends Message objects to a message router server over a TCP socket connection.
 *
 * Fields:
 * - socket: the underlying TCP socket connected to the server
 * - out: the PrintWriter used to send serialized messages over the socket
 *
 * Functionality:
 * - send: encodes a Message and sends it to the server
 * - getSocket: returns the underlying Socket instance
 */
public class SocketTransfer implements MessageTransfer {
    private final Socket socket;
    private final PrintWriter out;

    public SocketTransfer(String host, int port) {
        try {
            this.socket = new Socket(host, port);
            this.out = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            throw new RuntimeException("Cannot connect to server", e);
        }
    }

    @Override
    public void send(String targetId, Message message) {
        String encoded = MessageCodec.encode(message);
        out.println(encoded);
    }

    public Socket getSocket() {
        return socket;
    }
}

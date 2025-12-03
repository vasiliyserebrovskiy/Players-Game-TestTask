package com.sitool.dto;

/**
 * Class Message
 * Defines the structure of a message used for communication between players.
 * Contain two fields:
 * - from: the player who send the message
 * - body: the content of the message
 */
public class Message {
    private final String from;
    private final String body;

    public Message( String from, String body ) {
        this.from = from;
        this.body = body;
    }

    public String getFrom() {
        return from;
    }

    public String getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "Message {" +
                "from='" + from + '\'' +
                ", body='" + body + '\'' +
                '}';
    }
}

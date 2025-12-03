package com.sitool.transfer;

import com.sitool.dto.Message;

/**
 * Class MessageCodec
 * Serializes and deserializes Message objects for transfer between players.
 * - encode: method converts a message into a delimited string,
 * - decode: method reconstructs a Message instance from a string.
 */
public class MessageCodec {
    public static String encode(Message msg) {
        return msg.getFrom() + "|" + msg.getTo() + "|" + msg.getBody();
    }

    public static Message decode(String line) {
        String[] p = line.split("\\|", 3);
        return new Message(p[0], p[1], p[2]);
    }
}

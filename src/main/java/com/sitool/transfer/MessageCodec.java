package com.sitool.transfer;

import com.sitool.dto.Message;

/**
 * Class MessageCodec.
 * Provides utility methods for serializing and deserializing Message objects
 * specifically for socket-based communication.
 *
 * Functions:
 * - encode: converts a Message into a delimited string representation
 * - decode: reconstructs a Message instance from its serialized string form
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

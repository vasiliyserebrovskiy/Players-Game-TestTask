package com.sitool.transfer;

import com.sitool.dto.Message;

/**
 * Interface MessageTransfer
 * Defines a method for delivering messages.
 */
public interface MessageTransfer {
    void send(String targetId, Message message);
}

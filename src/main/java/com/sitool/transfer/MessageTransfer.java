package com.sitool.transfer;

import com.sitool.dto.Message;

/**
 * Interface MessageTransfer
 * Define method for message delivery.
 */
public interface MessageTransfer {
    void send(String targetId, Message message) throws Exception;
}

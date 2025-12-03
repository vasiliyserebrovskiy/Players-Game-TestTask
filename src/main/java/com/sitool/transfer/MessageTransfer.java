package com.sitool.transfer;

import com.sitool.dto.Message;

/**
 * Interface MessageTransfer.
 * Defines a contract for delivering Message objects between players.
 *
 * Functionality:
 * - send: delivers a message to the player identified by targetId
 */
public interface MessageTransfer {
    void send(String targetId, Message message);
}

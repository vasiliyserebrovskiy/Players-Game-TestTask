package com.sitool.transfer;

import com.sitool.dto.Message;
import com.sitool.player.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/**
 * InMemoryTransfer class.
 * An in-memory implementation of MessageTransfer
 * that routes messages directly between Player instances in the same JVM.
 *
 * Fields:
 * - players: a thread-safe map of player IDs to Player instances
 *
 * Functionality:
 * - register: registers a player so it can receive messages
 * - send: delivers a message synchronously to a registered player (if present)
 */
public class InMemoryTransfer implements MessageTransfer {
    private final Map<String, Player> players = new ConcurrentHashMap<>();

    public void register(Player player) {
        players.put(player.getId(), player);
    }

    @Override
    public void send(String toPlayerId, Message message) {
        Player target = players.get(toPlayerId);
        if (target != null) {
            target.receiveMessage(message);
        } else {
            System.out.println("Player " + toPlayerId + " not found!");
        }
    }

}

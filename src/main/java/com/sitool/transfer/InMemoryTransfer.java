package com.sitool.transfer;

import com.sitool.dto.Message;
import com.sitool.player.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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

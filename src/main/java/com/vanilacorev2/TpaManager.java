package com.vanilacorev2;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TpaManager {

    // target -> pengirim request
    private final Map<UUID, UUID> requests = new HashMap<>();

    public void sendRequest(Player from, Player target) {
        requests.put(target.getUniqueId(), from.getUniqueId());
    }

    public UUID getRequester(Player target) {
        return requests.get(target.getUniqueId());
    }

    public void removeRequest(Player target) {
        requests.remove(target.getUniqueId());
    }

    public boolean hasRequest(Player target) {
        return requests.containsKey(target.getUniqueId());
    }
}

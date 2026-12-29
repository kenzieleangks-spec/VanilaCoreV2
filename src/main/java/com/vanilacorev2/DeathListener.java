package com.vanilacorev2;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private final VanilaCoreV2 plugin;

    public DeathListener(VanilaCoreV2 plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        plugin.getBackManager().setLastDeath(e.getEntity(), e.getEntity().getLocation());
    }
}

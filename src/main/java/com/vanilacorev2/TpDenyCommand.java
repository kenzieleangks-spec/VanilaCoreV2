package com.vanilacorev2;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TpDenyCommand implements CommandExecutor {

    private final VanilaCoreV2 plugin;

    public TpDenyCommand(VanilaCoreV2 plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("§cOnly players can use /tpdeny.");
            return true;
        }

        if (!plugin.getTpaManager().hasRequest(p)) {
            p.sendMessage("§cKamu tidak punya permintaan TPA!");
            return true;
        }

        UUID requesterId = plugin.getTpaManager().getRequester(p);
        Player requester = Bukkit.getPlayer(requesterId);

        if (requester != null && requester.isOnline()) {
            requester.sendMessage("§c[Vanila] §fPermintaan TPA kamu ditolak oleh §e" + p.getName());
        }

        p.sendMessage("§c[Vanila] §fKamu menolak permintaan TPA.");
        plugin.getTpaManager().removeRequest(p);
        return true;
    }
}

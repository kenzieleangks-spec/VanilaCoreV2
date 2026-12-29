package com.vanilacorev2;

import org.bukkit.plugin.java.JavaPlugin;

public class VanilaCoreV2 extends JavaPlugin {

    private BackManager backManager;
    private TpaManager tpaManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        backManager = new BackManager();
        tpaManager = new TpaManager();

        if (getCommand("back") != null) getCommand("back").setExecutor(new BackCommand(this));
        if (getCommand("tpa") != null) getCommand("tpa").setExecutor(new TpaCommand(this));
        if (getCommand("tpaccept") != null) getCommand("tpaccept").setExecutor(new TpAcceptCommand(this));
        if (getCommand("tpdeny") != null) getCommand("tpdeny").setExecutor(new TpDenyCommand(this));

        getServer().getPluginManager().registerEvents(new DeathListener(this), this);

        if (getConfig().getBoolean("auto_restart.enabled", true)) {
            new AutoRestartTask(this).runTaskTimer(this, 20L, 20L);
        }

        getLogger().info("VanilaCoreV2 enabled!");
    }

    public BackManager getBackManager() { return backManager; }
    public TpaManager getTpaManager() { return tpaManager; }
}

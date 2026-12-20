
package me.asdr.core;

import org.bukkit.plugin.java.JavaPlugin;

public class ASDRCore extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("ASDRCore Enabled!");
        getLogger().info("Welcome to ASDR SMP");

        getCommand("asdr").setExecutor((sender, command, label, args) -> {
            sender.sendMessage("§c§lASDR §8| §fASDRCore is working!");
            return true;
        });
    }

    @Override
    public void onDisable() {
        getLogger().info("ASDRCore Disabled!");
    }
}

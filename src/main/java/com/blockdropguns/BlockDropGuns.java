
package com.blockdropguns;

import org.bukkit.plugin.java.JavaPlugin;

public class BlockDropGuns extends JavaPlugin {
    private static BlockDropGuns instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new listeners.BlockListener(this), this);
        getServer().getPluginManager().registerEvents(new listeners.GunListener(this), this);
        getCommand("blockdropguns").setExecutor(new commands.MainCommand(this));
    }

    public static BlockDropGuns getInstance() {
        return instance;
    }
}

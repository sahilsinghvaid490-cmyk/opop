
package com.blockdropguns.listeners;

import com.blockdropguns.BlockDropGuns;
import com.blockdropguns.guns.GunManager;
import org.bukkit.event.*;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockListener implements Listener {
    private final BlockDropGuns plugin;
    public BlockListener(BlockDropGuns plugin){this.plugin=plugin;}

    @EventHandler
    public void onBreak(BlockBreakEvent e){
        if(!plugin.getConfig().getBoolean("settings.enabled")) return;
        if(Math.random()*100 <= plugin.getConfig().getDouble("settings.drop-chance")
                && e.getPlayer().hasPermission("blockdropguns.use")){
            e.getPlayer().getInventory().addItem(GunManager.createPistol(plugin));
        }
    }
}

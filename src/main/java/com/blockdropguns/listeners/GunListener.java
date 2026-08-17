
package com.blockdropguns.listeners;

import org.bukkit.event.*;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import com.blockdropguns.BlockDropGuns;

public class GunListener implements Listener {
    private final BlockDropGuns plugin;
    public GunListener(BlockDropGuns plugin){this.plugin=plugin;}

    @EventHandler
    public void onUse(PlayerInteractEvent e){
        if(!e.getAction().isRightClick()) return;
        if(e.getItem()==null) return;
        ItemMeta meta=e.getItem().getItemMeta();
        if(meta==null) return;
        String gun=meta.getPersistentDataContainer().get(
            new NamespacedKey(plugin,"gun"), PersistentDataType.STRING);
        if(gun!=null){
            e.getPlayer().sendMessage("§cBang! Pistol fired.");
        }
    }
}

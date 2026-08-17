
package com.blockdropguns.guns;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import java.util.List;

public class GunManager {
    public static ItemStack createPistol(Plugin plugin) {
        ItemStack item = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§cPistol");
        meta.setLore(List.of("§7Right click to fire"));
        meta.getPersistentDataContainer().set(
            new NamespacedKey(plugin, "gun"),
            PersistentDataType.STRING,
            "pistol"
        );
        item.setItemMeta(meta);
        return item;
    }
}

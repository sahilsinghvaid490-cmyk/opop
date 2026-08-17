
package com.blockdropguns.commands;

import com.blockdropguns.BlockDropGuns;
import org.bukkit.command.*;

public class MainCommand implements CommandExecutor {
    private final BlockDropGuns plugin;
    public MainCommand(BlockDropGuns plugin){this.plugin=plugin;}

    public boolean onCommand(CommandSender s, Command c, String l, String[] a){
        if(a.length>0 && a[0].equalsIgnoreCase("reload")){
            plugin.reloadConfig();
            s.sendMessage("§aConfig reloaded.");
            return true;
        }
        s.sendMessage("§eBlockDropGuns /bdg reload");
        return true;
    }
}

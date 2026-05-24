package com.joel.plug.teleportBow.commands;

import com.joel.plug.teleportBow.TeleportBow;
import com.joel.plug.teleportBow.utility.BowUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GiveCommand implements CommandExecutor {
    private final TeleportBow plugin;
    private final BowUtils bowUtils;

    public GiveCommand(TeleportBow plugin, BowUtils bowUtils) {
        this.bowUtils = bowUtils;
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        plugin.reloadConfig();
        if (sender instanceof Player p) {
            if (p.hasPermission("tpbow.givebow")) {
                if (args.length == 0) {
                    ItemStack bow = bowUtils.createTeleportBow();
                    p.getInventory().addItem(bow);
                    p.getInventory().addItem(new ItemStack(Material.ARROW));
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("give-message")));
                } else {
                    Player target = Bukkit.getPlayerExact(args[0]);
                    if (target == null) {
                        p.sendMessage(ChatColor.RED + "The player does not exist!");
                        return true;
                    }

                    ItemStack bow = bowUtils.createTeleportBow();
                    target.getInventory().addItem(bow);
                    target.getInventory().addItem(new ItemStack(Material.ARROW));
                    target.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("give-message")));
                }
            } else {
                p.sendMessage(ChatColor.RED + "You don't have permission to run this command");
            }
        }
        return true;
    }
}

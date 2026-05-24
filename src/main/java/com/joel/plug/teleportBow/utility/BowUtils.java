package com.joel.plug.teleportBow.utility;

import com.joel.plug.teleportBow.TeleportBow;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.stream.Collectors;

public class BowUtils {
    private final TeleportBow plugin;

    public BowUtils(TeleportBow plugin) {
        this.plugin = plugin;
    }

    public ItemStack createTeleportBow() {
        ItemStack teleportBow = new ItemStack(Material.BOW);
        ItemMeta teleportBowMeta = teleportBow.getItemMeta();
        teleportBowMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("bow-name")));
        List<String> lore = plugin.getConfig().getStringList("bow-description");
        List<String> coloredLore = lore.stream()
                .map(line -> ChatColor.translateAlternateColorCodes('&', line))
                .collect(Collectors.toList());
        teleportBowMeta.setLore(coloredLore);
        teleportBowMeta.addEnchant(Enchantment.INFINITY, 1, false);
        teleportBowMeta.getPersistentDataContainer().set(plugin.TPBOWKEY, PersistentDataType.STRING, "bow");
        teleportBow.setItemMeta(teleportBowMeta);

        return teleportBow;
    }
}

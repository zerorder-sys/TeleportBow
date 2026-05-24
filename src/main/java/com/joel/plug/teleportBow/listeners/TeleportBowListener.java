package com.joel.plug.teleportBow.listeners;

import com.joel.plug.teleportBow.TeleportBow;
import com.joel.plug.teleportBow.utility.BowUtils;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class TeleportBowListener implements Listener {
    private final TeleportBow plugin;
    private final BowUtils bowUtils;

    public TeleportBowListener(TeleportBow plugin, BowUtils bowUtils) {
        this.plugin = plugin;
        this.bowUtils = bowUtils;
    }

    @EventHandler
    public void onBowShot(EntityShootBowEvent e) {
        if (e.getEntity() instanceof Player p && e.getProjectile() instanceof Arrow a && e.getBow() != null) {
            if (e.getBow().getItemMeta().getPersistentDataContainer().has(plugin.TPBOWKEY, PersistentDataType.STRING)) {
                if ("bow".equals(e.getBow().getItemMeta().getPersistentDataContainer().get(plugin.TPBOWKEY, PersistentDataType.STRING))) {
                    a.getPersistentDataContainer().set(plugin.TPBOWKEY, PersistentDataType.STRING, "arrow");
                }
            }
        }
    }

    @EventHandler
    public void onArrowLand(ProjectileHitEvent e) {
        if (e.getEntity().getShooter() instanceof Player p && e.getEntity() instanceof Arrow a) {
            if (a.getPersistentDataContainer().has(plugin.TPBOWKEY, PersistentDataType.STRING)) {
                if ("arrow".equals(a.getPersistentDataContainer().get(plugin.TPBOWKEY, PersistentDataType.STRING))) {
                    Location location = a.getLocation();
                    p.teleport(location);
                    e.getEntity().remove();
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("teleported-message")));
                    p.playSound(p, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8f, 1.0f);
                }
            }
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        handleInventory(event.getPlayer());
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        handleInventory(event.getPlayer());
    }

    private void handleInventory(Player player) {
        String currentWorld = player.getWorld().getName();
        String lobbyWorld = plugin.getConfig().getString("lobby-world");
        ItemStack bow = bowUtils.createTeleportBow();

        if (currentWorld.equals(lobbyWorld)) {
            if (!player.getInventory().contains(bow)) {
                player.getInventory().addItem(bow);
                player.getInventory().addItem(new ItemStack(Material.ARROW));
            }
        } else {
            player.getInventory().removeItem(bow);
            player.getInventory().remove(Material.ARROW);
        }
    }
}
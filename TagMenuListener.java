package com.vexora.tagmenu;

import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class TagMenuListener implements Listener {

    private final VexoraTagMenuPlugin plugin;

    public TagMenuListener(VexoraTagMenuPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player viewer)) return;

        String title = PlainTextComponentSerializer.plainText().serialize(event.getView().title());
        ItemStack current = event.getCurrentItem();
        if (current == null || current.getType() == Material.AIR) return;

        if (title.equals("Tag Menusu - Oyuncu Sec")) {
            event.setCancelled(true);
            if (current.getType() == Material.PLAYER_HEAD && current.getItemMeta() instanceof SkullMeta meta) {
                if (meta.getOwningPlayer() != null) {
                    Player target = Bukkit.getPlayer(meta.getOwningPlayer().getUniqueId());
                    if (target != null) {
                        new TagMenuCommand(plugin).openTagMenu(viewer, target);
                    }
                }
            }
            return;
        }

        if (title.startsWith("Tag Sec: ")) {
            event.setCancelled(true);
            String targetName = title.substring("Tag Sec: ".length()).trim();
            Player target = Bukkit.getPlayerExact(targetName);

            if (current.getType() == Material.ARROW) {
                new TagMenuCommand(plugin).openPlayerMenu(viewer);
                return;
            }

            if (current.getType() == Material.NAME_TAG && current.hasItemMeta() && current.getItemMeta().hasDisplayName()) {
                String tag = PlainTextComponentSerializer.plainText().serialize(current.getItemMeta().displayName());
                if (target != null) {
                    // LuckPerms prefix örneği; istersen kendi grup/tag komutunla değiştir
                    Bukkit.dispatchCommand(
                            Bukkit.getConsoleSender(),
                            "lp user " + target.getName() + " meta setprefix 100 \"&7[" + tag + "&7] \""
                    );
                    viewer.sendMessage("§a" + target.getName() + " oyuncusuna §e" + tag + " §atagi verildi.");
                    viewer.closeInventory();
                }
            }
        }
    }
}

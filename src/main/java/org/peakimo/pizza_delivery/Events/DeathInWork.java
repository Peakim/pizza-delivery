package org.peakimo.pizza_delivery.Events;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class DeathInWork implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event){

        Player player = event.getEntity();
        PlayerInventory inventory = player.getInventory();
        if (player.hasPermission("Pizzadelivery.runtime")) {

            // حذف آیتم‌های درون اسلات آرمور
            for (ItemStack armorItem : inventory.getArmorContents()) {
                if (armorItem != null && armorItem.getType() != Material.AIR) {
                    armorItem.setAmount(0);
                }
            }

        } //Bastan Permission

    }
}

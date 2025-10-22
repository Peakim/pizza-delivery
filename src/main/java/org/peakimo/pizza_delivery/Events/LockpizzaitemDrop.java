package org.peakimo.pizza_delivery.Events;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.peakimo.pizza_delivery.Pizza_delivery;

import java.util.ArrayList;

public class LockpizzaitemDrop implements Listener {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    @EventHandler
    public void onItemSpawn(PlayerDropItemEvent event){

        // Config
        String pizzaname = color(instance.getConfig().getString("Pizza-name"));
        // Config

        ArrayList<String> lorePizza = new ArrayList();
        lorePizza.add(ChatColor.GRAY + "Pizza");
        ItemStack pizza = new ItemStack(Material.COOKED_BEEF,1);
        ItemMeta pizzaMeta = (ItemMeta) pizza.getItemMeta();
        pizzaMeta.setDisplayName(ChatColor.YELLOW + "" + ChatColor.BOLD + "پیتزا مشتری");
        pizza.setItemMeta(pizzaMeta);
        pizzaMeta.setLore(lorePizza);

        Player bazikon = (Player) event.getPlayer();

        if (event.getItemDrop().getItemStack().getType().toString().equalsIgnoreCase("COOKED_BEEF") && bazikon.hasPermission("Pizzadelivery.runtime")) {
            event.setCancelled(true);

        }

    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }
}

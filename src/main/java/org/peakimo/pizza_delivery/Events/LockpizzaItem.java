package org.peakimo.pizza_delivery.Events;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.peakimo.pizza_delivery.Pizza_delivery;

import java.util.ArrayList;

public class LockpizzaItem implements Listener {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event){

        Player bazikon = (Player) event.getWhoClicked();


        //Define Item
        ArrayList<String> lorePizza = new ArrayList();
        lorePizza.add(ChatColor.GRAY + "Pizza");
        ItemStack pizza = new ItemStack(Material.COOKED_BEEF,1);
        ItemMeta pizzaMeta = (ItemMeta) pizza.getItemMeta();
        pizzaMeta.setDisplayName(ChatColor.YELLOW + "" + ChatColor.BOLD + "پیتزا مشتری");
        pizza.setItemMeta(pizzaMeta);
        pizzaMeta.setLore(lorePizza);

        if (event.getCurrentItem() == null) {

            return;
        }

        //Define Item
        if (bazikon.hasPermission("Pizzadelivery.runtime")) {
            if (event.getSlot() == 0 && event.getCurrentItem().getType().equals(Material.COOKED_BEEF)) {
                if (event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatColor.YELLOW + "" + ChatColor.BOLD + "PizzaDelivery to D1")
                    || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatColor.YELLOW + "" + ChatColor.BOLD + "PizzaDelivery to D2")) {

                    event.setCancelled(true); // تکان دادن از آیتم Steak اسلات 0 را ممنوع می‌کنیم
                    bazikon.sendMessage(ChatColor.RED + "شما نمیتوانید آیتم را هنگام تحویل پیتزا تکان دهید");
                }
            }
        }
    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }
}

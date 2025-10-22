package org.peakimo.pizza_delivery.Events.deliveries;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.peakimo.pizza_delivery.Pizza_delivery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class delivery2 implements Listener {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    public Map<String, Integer> clickCounts = new HashMap<>();

    @EventHandler

    public void Stopclickjob(PlayerInteractEntityEvent event){

        Player player = event.getPlayer();

        //Config File
        String delivery2_text = color(instance.getConfig().getString("Delivery2-name"));
        String title_stopjob = color(instance.getConfig().getString("title-stopjob"));
        String title_stopjob_line2 = color(instance.getConfig().getString("title-stopjob-line2"));
        String ItemRewardDisplayname = color(instance.getConfig().getString("ItemRewardDisplayname"));
        int ItemRewardAmount = instance.getConfig().getInt("ItemRewardAmount");

        int x_stop2 = instance.getConfig().getInt("x-stop2");
        int y_stop2 = instance.getConfig().getInt("y-stop2");
        int z_stop2 = instance.getConfig().getInt("z-stop2");

        //Config File


        //Define Item Delivery 1
        ArrayList<String> lorePizza = new ArrayList();
        lorePizza.add(ChatColor.GRAY + "Pizza");
        ItemStack pizza1 = new ItemStack(Material.COOKED_BEEF,1);
        ItemMeta pizzaMeta = (ItemMeta) pizza1.getItemMeta();
        pizzaMeta.setDisplayName(ChatColor.YELLOW + "" + ChatColor.BOLD + "PizzaDelivery to D1");
        pizza1.setItemMeta(pizzaMeta);
        pizzaMeta.setLore(lorePizza);
        // Define Item Delivery 2
        ItemStack pizza2 = new ItemStack(Material.COOKED_BEEF,1);
        ItemMeta pizzaMeta2 = (ItemMeta) pizza2.getItemMeta();
        pizzaMeta2.setDisplayName(ChatColor.YELLOW + "" + ChatColor.BOLD + "PizzaDelivery to D2");
        pizza2.setItemMeta(pizzaMeta2);
        pizzaMeta2.setLore(lorePizza);
        // End

        // Item Reward
        ItemStack ItemReward = new ItemStack(Material.EMERALD_BLOCK,ItemRewardAmount);
        ItemMeta ItemRewardMeta = (ItemMeta) ItemReward.getItemMeta();
        ItemRewardMeta.setDisplayName(ItemRewardDisplayname);

        ItemReward.setItemMeta(ItemRewardMeta);

        if (event.getRightClicked() instanceof ItemFrame && player.hasPermission("Pizzadelivery.use")) {

            ItemFrame itemFrame = (ItemFrame) event.getRightClicked(); // Hatman bayad ghabl az define kardanash yek if Entity be an dadeh shavad.


            if (itemFrame.getItem().getType() == Material.IRON_BARS  && itemFrame.getItem().getItemMeta() != null && itemFrame.getItem().getItemMeta().getDisplayName().equalsIgnoreCase(delivery2_text)) {

                String playerName = player.getName();

                int clickcount = clickCounts.getOrDefault(playerName, 0);
                clickcount++;
                clickCounts.put(playerName, clickcount);
                if (player.hasPermission("Pizzadelivery.runtime") && player.getInventory().getItemInMainHand().getItemMeta().getDisplayName().equalsIgnoreCase(ChatColor.YELLOW + "" + ChatColor.BOLD + "PizzaDelivery to D2") ) {

                    Location loc = new Location(Bukkit.getWorld("world"), x_stop2, y_stop2, z_stop2);
                    player.teleport(loc);

                    clickCounts.put(playerName, 0);
                    player.sendMessage(ChatColor.GREEN + "Pizza delivery stopped!");
                    player.getInventory().addItem(ItemReward);
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + playerName + " permission unsettemp Pizzadelivery.runtime");

                    // Send Title
                    player.sendTitle(title_stopjob, title_stopjob_line2, 4, 90, 4);

                    // حذف آیتم پیتزا
                    player.getInventory().remove(pizza1);
                    player.getInventory().remove(pizza2);


                    // حذف آیتم‌های درون اسلات آرمور
                    PlayerInventory inventory = player.getInventory();
                    for (ItemStack armorItem : inventory.getArmorContents()) {
                        if (armorItem != null && armorItem.getType() != Material.AIR) {
                            armorItem.setAmount(0);
                        }
                    }

                } else if (!player.hasPermission("Pizzadelivery.runtime")) {

                    player.sendMessage(ChatColor.RED + "Pizza delivery is not running!");

                }

            } // Item Start PizzaDelivery
            else {

                return;
            }
        }

    }


    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }

}

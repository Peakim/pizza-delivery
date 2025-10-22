package org.peakimo.pizza_delivery.Events;

import org.bukkit.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.peakimo.pizza_delivery.Pizza_delivery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class startjob implements Listener {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    public static Map<String, Integer> clickCounts = new HashMap<>();
    @EventHandler

    public void Startclickjob(PlayerInteractEntityEvent event){

        //Config Files
        String Itemname_startjob_Ironbars = color(instance.getConfig().getString("Itemdisplayname-Startjob-Ironbars"));
        String title_startjob = color(instance.getConfig().getString("title-startjob"));
        String title_startjob_line2 = color(instance.getConfig().getString("title-startjob-line2"));
        String pizzaname = color(instance.getConfig().getString("Pizza-name"));
        int x = instance.getConfig().getInt("x");
        int y = instance.getConfig().getInt("y");
        int z = instance.getConfig().getInt("z");
        //Config File


        //Sakht Chestplate SuperMan
        ItemStack lchestpizza = new ItemStack(Material.LEATHER_CHESTPLATE, 1);
        LeatherArmorMeta lchestpizzameta = (LeatherArmorMeta)lchestpizza.getItemMeta();
        lchestpizzameta.setColor(Color.fromRGB(255, 41, 41));
        lchestpizzameta.addEnchant(Enchantment.BINDING_CURSE,1,true);
        lchestpizzameta.addEnchant(Enchantment.VANISHING_CURSE,1,true);
        lchestpizzameta.setDisplayName(ChatColor.RED + "Pizza ChestPlate");

        lchestpizza.setItemMeta(lchestpizzameta);

        // Sakht Leggings
        ItemStack llegingpizza = new ItemStack(Material.LEATHER_LEGGINGS,1);
        LeatherArmorMeta llegingpizzameta = (LeatherArmorMeta) llegingpizza.getItemMeta();
        llegingpizzameta.setColor(Color.fromRGB(255,41,41));
        llegingpizzameta.addEnchant(Enchantment.BINDING_CURSE,1,true);
        llegingpizzameta.addEnchant(Enchantment.VANISHING_CURSE,1,true);
        llegingpizzameta.setDisplayName(ChatColor.RED + "Pizza Leggings");

        llegingpizza.setItemMeta(llegingpizzameta);

        // Sakht Boots
        ItemStack lbootpizza = new ItemStack(Material.LEATHER_BOOTS,1);
        LeatherArmorMeta lbootpizzameta = (LeatherArmorMeta)  lbootpizza.getItemMeta();
        lbootpizzameta.setColor(Color.fromRGB(255,41,41));
        lbootpizzameta.addEnchant(Enchantment.BINDING_CURSE,1,true);
        lbootpizzameta.addEnchant(Enchantment.VANISHING_CURSE,1,true);
        lbootpizzameta.setDisplayName(ChatColor.RED + "Pizza Boots");
        lbootpizza.setItemMeta(lbootpizzameta);

        //Define Item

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
        //Make Random
        ItemStack[] itemStack = {pizza1,pizza2};
        Random RandomDelivery = new Random();
        ItemStack RandomGiveDelivery = itemStack[RandomDelivery.nextInt(itemStack.length)];
        // End

        Player player = event.getPlayer();
        PlayerInventory inventory = player.getInventory();

        if (event.getRightClicked() instanceof ItemFrame && player.hasPermission("Pizzadelivery.use")) {

            ItemFrame itemFrame = (ItemFrame) event.getRightClicked(); // Hatman bayad ghabl az define kardanash yek if Entity be an dadeh shavad.

            if (itemFrame.getItem().getType() == Material.IRON_BARS && itemFrame.getItem().getItemMeta().getDisplayName().equalsIgnoreCase(Itemname_startjob_Ironbars)) {

                String playerName = player.getName();

                int clickCount = clickCounts.getOrDefault(playerName, 0);
                clickCount++;
                clickCounts.put(playerName, clickCount);

                if (clickCount == 1) {

                    player.sendMessage(ChatColor.GREEN + "Pizza delivery started! | Location Delivery 1: RobShop | Location Delivery 2: Camp Tark Etiyad "); // Peygham shoru

                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(),"lp user " + playerName + " permission settemp Pizzadelivery.runtime true 10m"); // set kardan baraye daryaft tavasot stop

                    player.getEquipment().setChestplate(lchestpizza);
                    player.getEquipment().setLeggings(llegingpizza);
                    player.getEquipment().setBoots(lbootpizza);

                    // Send Title
                    player.sendTitle(title_startjob, title_startjob_line2, 4, 90, 4);

                    // Get Item Pizza hand
                    inventory.setItem(0,RandomGiveDelivery);

                    //Teleport player
                    Location loc = new Location(Bukkit.getWorld("world"), x, y, z);
                    player.teleport(loc);
                }

                else if (clickCount == 2){
                    clickCounts.put(playerName, 0); // Reset the click count
                    player.sendMessage(ChatColor.RED + "Pizza delivery stopped!");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(),"lp user " + playerName + " permission unsettemp TrashcanPremium.runtime");

                }


            } // Item Start PizzaDelivery
        }

    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }

}

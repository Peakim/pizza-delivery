package org.peakimo.pizza_delivery.Events.commands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.peakimo.pizza_delivery.Pizza_delivery;

public class give_delivery2 implements CommandExecutor {

    private Pizza_delivery instance = Pizza_delivery.getInstance();
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){

        Player bazikon = (Player) sender;
        String delivery2_text = color(instance.getConfig().getString("Delivery2-name"));

        if (bazikon.hasPermission("PizzaDelivery.givedelivery2")){

            ItemStack IRONBARS_delivery2 = new ItemStack(Material.IRON_BARS, 1);
            ItemMeta IRONBARS_delivery2Meta = (ItemMeta) IRONBARS_delivery2.getItemMeta();
            IRONBARS_delivery2Meta.setDisplayName(delivery2_text);
            IRONBARS_delivery2.setItemMeta(IRONBARS_delivery2Meta);

            bazikon.getInventory().addItem(IRONBARS_delivery2);


        }

        return true;
    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }
}

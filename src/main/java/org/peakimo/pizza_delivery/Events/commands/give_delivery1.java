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

public class give_delivery1 implements CommandExecutor {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){

        Player bazikon = (Player) sender;
        String delivery1_text = color(instance.getConfig().getString("Delivery1-name"));

        if (bazikon.hasPermission("PizzaDelivery.givedelivery1")){

            ItemStack IRONBARS_delivery1 = new ItemStack(Material.IRON_BARS, 1);
            ItemMeta IRONBARS_delivery1Meta = (ItemMeta) IRONBARS_delivery1.getItemMeta();
            IRONBARS_delivery1Meta.setDisplayName(delivery1_text);
            IRONBARS_delivery1.setItemMeta(IRONBARS_delivery1Meta);

            bazikon.getInventory().addItem(IRONBARS_delivery1);


        }

        return true;
    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }
}

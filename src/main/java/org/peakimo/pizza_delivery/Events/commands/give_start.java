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

public class give_start implements CommandExecutor {

    private Pizza_delivery instance = Pizza_delivery.getInstance();
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){

        Player bazikon = (Player) sender;
        String Itemname_startjob_Ironbars = color(instance.getConfig().getString("Itemdisplayname-Startjob-Ironbars"));

        if (bazikon.hasPermission("PizzaDelivery.givestart")){

            ItemStack IRONBARS_start = new ItemStack(Material.IRON_BARS, 1);
            ItemMeta IRONBARS_startMeta = (ItemMeta) IRONBARS_start.getItemMeta();
            IRONBARS_startMeta.setDisplayName(Itemname_startjob_Ironbars);
            IRONBARS_start.setItemMeta(IRONBARS_startMeta);

            bazikon.getInventory().addItem(IRONBARS_start);


        }

        return true;
    }

    private String color(String str) {


        //CodeColor
        return ChatColor.translateAlternateColorCodes('&', str);
        //CodeColor

    }
}
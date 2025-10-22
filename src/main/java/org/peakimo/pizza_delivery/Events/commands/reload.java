package org.peakimo.pizza_delivery.Events.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.peakimo.pizza_delivery.Pizza_delivery;

public class reload implements CommandExecutor {

    private Pizza_delivery instance = Pizza_delivery.getInstance();

    @Override

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){

        Player bazikon = (Player) sender; // بازیکن

        if (sender instanceof Player){

            if (sender.hasPermission("PizzaDelivery.reload")) {
                instance.reloadConfig();
                sender.sendMessage("Pizza Delivery (Premium) has been reloaded!");

            }
        }



        return true;
    }


}

package org.peakimo.pizza_delivery;

import org.bukkit.plugin.java.JavaPlugin;
import org.peakimo.pizza_delivery.Events.*;
import org.peakimo.pizza_delivery.Events.commands.give_delivery1;
import org.peakimo.pizza_delivery.Events.commands.give_delivery2;
import org.peakimo.pizza_delivery.Events.commands.give_start;
import org.peakimo.pizza_delivery.Events.commands.reload;
import org.peakimo.pizza_delivery.Events.deliveries.delivery1;
import org.peakimo.pizza_delivery.Events.deliveries.delivery2;

public final class Pizza_delivery extends JavaPlugin {

    public static Pizza_delivery instance;
    public static Pizza_delivery getInstance(){

        return instance;

    }

    @Override
    public void onEnable() {
        // Plugin startup logic

        //Config
        saveDefaultConfig();
        instance = this;
        //Config

        getCommand("PizzaDelivery-reload").setExecutor(new reload());
        getCommand("PizzaDelivery-givestart").setExecutor(new give_start());
        getCommand("PizzaDelivery-givedelivery1").setExecutor(new give_delivery1());
        getCommand("PizzaDelivery-givedelivery2").setExecutor(new give_delivery2());

        getServer().getPluginManager().registerEvents(new startjob(),this);
        getServer().getPluginManager().registerEvents(new delivery1(),this);
        getServer().getPluginManager().registerEvents(new delivery2(),this);
        getServer().getPluginManager().registerEvents(new DeathInWork(),this);
        getServer().getPluginManager().registerEvents(new LeaveInWork(),this);
        getServer().getPluginManager().registerEvents(new LockpizzaItem(),this);
        getServer().getPluginManager().registerEvents(new LockpizzaitemDrop(),this);


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

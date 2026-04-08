package com.devinarena;

import java.util.logging.Logger;

import org.bukkit.plugin.java.JavaPlugin;

public class TestAIPlugin extends JavaPlugin
{
    private Logger logger = Logger.getLogger(getClass().getSimpleName());

    @Override
    public void onEnable() {
        super.onEnable();

        new RestController();
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }
}

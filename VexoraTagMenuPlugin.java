package com.vexora.tagmenu;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class VexoraTagMenuPlugin extends JavaPlugin {

    public static final List<String> TAGS = List.of(
            "Kurucu",
            "Yönetici",
            "manager",
            "developer",
            "Baş.asistan",
            "asistan",
            "sr.aac",
            "aac",
            "sr.rehber",
            "rehber",
            "medya+",
            "medya",
            "Mvip",
            "Cvip",
            "vip"
    );

    @Override
    public void onEnable() {
        TagMenuCommand cmd = new TagMenuCommand(this);
        if (getCommand("tagmenu") != null) {
            getCommand("tagmenu").setExecutor(cmd);
        }
        getServer().getPluginManager().registerEvents(new TagMenuListener(this), this);
    }
}

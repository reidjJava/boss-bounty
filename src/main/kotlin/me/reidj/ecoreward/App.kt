package me.reidj.ecoreward

import me.reidj.ecoreward.listener.EntityDeathHandler
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.plugin
import org.bukkit.plugin.java.JavaPlugin

class App : JavaPlugin() {

    override fun onEnable() {
        plugin = this

        PluginHelperAPI.events(EntityDeathHandler())
    }
}
package me.reidj.ecoreward

import me.reidj.ecoreward.listener.ConnectionHandler
import me.reidj.ecoreward.listener.EntityDeathHandler
import me.reidj.ecoreward.user.User
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.plugin
import org.bukkit.plugin.java.JavaPlugin
import java.util.UUID

lateinit var app: App

class App : JavaPlugin() {

    val userMap: HashMap<UUID, User> = hashMapOf()

    override fun onEnable() {
        app = this
        plugin = this

        PluginHelperAPI.events(
            EntityDeathHandler(),
            ConnectionHandler()
        )
    }
}
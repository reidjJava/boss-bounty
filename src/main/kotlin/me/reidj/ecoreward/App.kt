package me.reidj.ecoreward

import me.reidj.ecoreward.listener.ConnectionHandler
import me.reidj.ecoreward.listener.EntityDeathHandler
import me.reidj.ecoreward.user.User
import me.reidj.npcspawner.manager.FileManager
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager
import me.reidj.pluginhelper.config.MessageConfigurationManager
import me.reidj.pluginhelper.plugin
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.*

lateinit var app: App

class App : JavaPlugin() {

    val userMap: HashMap<UUID, User> = hashMapOf()

    lateinit var fileManager: FileManager

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        fileManager = FileManager()

        fileManager.createFileByPath("${dataFolder}/storage.yml")

        PluginHelperAPI.events(
            EntityDeathHandler(),
            ConnectionHandler()
        )

        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, args: Array<out String>): String {
                userMap[player.uniqueId]!!.econ += 1
                return ""
            }
        }, "ecogive", "eg")
    }

    override fun onDisable() {

    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }

    fun getUser(playerId: UUID) = userMap[playerId]

    fun getUser(player: Player) = getUser(player.uniqueId)
}

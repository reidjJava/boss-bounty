package me.reidj.ecoreward

import me.reidj.ecoreward.command.GiveEconCommand
import me.reidj.ecoreward.inventory.ShopInventoryManager
import me.reidj.ecoreward.listener.ConnectionHandler
import me.reidj.ecoreward.listener.EntityDeathHandler
import me.reidj.ecoreward.listener.InteractHandler
import me.reidj.ecoreward.listener.InventoryHandler
import me.reidj.ecoreward.user.User
import me.reidj.npcspawner.manager.FileManager
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.config.MessageConfigurationManager
import me.reidj.pluginhelper.plugin
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.*

lateinit var app: App

class App : JavaPlugin() {

    val userMap: HashMap<UUID, User> = hashMapOf()

    lateinit var fileManager: FileManager
    lateinit var shopInventoryManager: ShopInventoryManager

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        fileManager = FileManager()
        shopInventoryManager = ShopInventoryManager()

        GiveEconCommand()

        fileManager.createFileByPath("${dataFolder}/storage.yml")

        PluginHelperAPI.events(
            EntityDeathHandler(),
            ConnectionHandler(),
            InventoryHandler(),
            InteractHandler()
        )
    }

    override fun onDisable() {
        Bukkit.getOnlinePlayers().forEach {
            fileManager.onWrite(getUser(it).toString().toByteArray())
        }
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }

    fun getUser(playerId: UUID) = userMap[playerId]

    fun getUser(player: Player) = getUser(player.uniqueId)
}

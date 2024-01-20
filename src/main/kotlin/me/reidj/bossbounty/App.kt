package me.reidj.bossbounty

import me.reidj.bossbounty.command.impl.ConfigReloadCommand
import me.reidj.bossbounty.command.impl.GiveRewardCommand
import me.reidj.bossbounty.inventory.ShopInventoryManager
import me.reidj.bossbounty.listener.ConnectionHandler
import me.reidj.bossbounty.listener.EntityDeathHandler
import me.reidj.bossbounty.listener.InteractHandler
import me.reidj.bossbounty.listener.InventoryHandler
import me.reidj.bossbounty.user.User
import me.reidj.bossbounty.manager.FileManager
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
        shopInventoryManager = ShopInventoryManager().apply { createInventory() }

        fileManager.createFileByPath("${dataFolder}/storage.yml")

        PluginHelperAPI.events(
            EntityDeathHandler(),
            ConnectionHandler(),
            InventoryHandler(),
            InteractHandler()
        )

        listOf(
            GiveRewardCommand(),
            ConfigReloadCommand()
        ).forEach { it.registerAttributeCommand() }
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

package me.reidj.ecoreward.listener

import me.reidj.ecoreward.app
import me.reidj.ecoreward.user.User
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

class ConnectionHandler : Listener {

    @EventHandler
    fun PlayerJoinEvent.handle() {
        val playerId = player.uniqueId
        val user = app.fileManager.onRead().inputStream().use { inputStream ->
            inputStream.bufferedReader().use { reader ->
                reader.readLines()
                    .map { it.split(":") }
                    .firstOrNull { it.isNotEmpty() && it[0] == playerId.toString() }
                    ?.let { User(playerId, it.getOrNull(1)?.toInt() ?: 0) }
                    ?: User(playerId, 0)
            }
        }
        app.userMap[playerId] = user
    }

    @EventHandler
    fun PlayerInteractEvent.handle() {
        player.openInventory(app.customInventoryManager.inventory)
    }

    @EventHandler
    fun PlayerQuitEvent.handle() {
        val playerId = player.uniqueId
        val userMap = app.userMap

        app.fileManager.onWrite(app.getUser(player).toString().toByteArray())
        userMap.remove(playerId)
    }
}
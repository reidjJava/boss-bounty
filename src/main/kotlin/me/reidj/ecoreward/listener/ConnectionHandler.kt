package me.reidj.ecoreward.listener

import me.reidj.ecoreward.app
import me.reidj.ecoreward.user.User
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

class ConnectionHandler : Listener {

    @EventHandler
    fun PlayerJoinEvent.handle() {
        val playerId = player.uniqueId

        app.userMap[playerId] = User(playerId, 0)
    }

    @EventHandler
    fun PlayerQuitEvent.handle() {
        app.userMap.remove(player.uniqueId)
    }
}
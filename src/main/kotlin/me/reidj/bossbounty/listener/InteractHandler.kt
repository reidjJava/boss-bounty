package me.reidj.bossbounty.listener

import me.reidj.bossbounty.app
import me.reidj.hikari.HikariAPI
import org.bukkit.GameMode
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerInteractEntityEvent

class InteractHandler : Listener {

    private val targetNpcName = app.config.getString("targetNpcName")

    @EventHandler
    fun PlayerInteractEntityEvent.handle() {
        val npc = HikariAPI.getNPCFromEntity(rightClicked) ?: return

        if (player.gameMode == GameMode.SURVIVAL && npc.display.name == targetNpcName) {
            player.openInventory(app.shopInventoryManager.shopInventory)
        }
    }
}
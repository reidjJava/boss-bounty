package me.reidj.ecoreward.listener

import me.reidj.ecoreward.app
import org.bukkit.Bukkit
import org.bukkit.craftbukkit.v1_6_R3.command.CraftConsoleCommandSender
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryAction
import org.bukkit.event.inventory.InventoryClickEvent

class InventoryHandler : Listener {

    @EventHandler
    fun InventoryClickEvent.handle() {
        val player = whoClicked as Player

        if (app.customInventoryManager.inventory.name != inventory.name) return

        isCancelled = action == InventoryAction.COLLECT_TO_CURSOR || action == InventoryAction.MOVE_TO_OTHER_INVENTORY

        if (inventory != player.openInventory.topInventory) return

        isCancelled = true

        val row = slot / 9
        val column = slot % 9

        if (row < 0 || column < 0) return


    }
}
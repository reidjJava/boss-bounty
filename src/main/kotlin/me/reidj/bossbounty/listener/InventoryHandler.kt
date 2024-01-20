package me.reidj.bossbounty.listener

import me.reidj.bossbounty.app
import me.reidj.pluginhelper.config.MessageConfigurationManager
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryAction
import org.bukkit.event.inventory.InventoryClickEvent

class InventoryHandler : Listener {

    @EventHandler
    fun InventoryClickEvent.handle() {
        val player = whoClicked as Player
        val customInventoryManager = app.shopInventoryManager

        if (customInventoryManager.shopInventory.name != inventory.name) return

        isCancelled = action == InventoryAction.COLLECT_TO_CURSOR || action == InventoryAction.MOVE_TO_OTHER_INVENTORY

        if (inventory != player.openInventory.topInventory) return

        isCancelled = true

        val row = slot / 9
        val column = slot % 9

        if (row < 0 || column < 0) return

        val user = app.getUser(player) ?: return

        customInventoryManager.inventoryMap.forEach { (slot, pair) ->
            val command = pair.first
            val price = pair.second

            if (this.slot != slot) return@forEach

            if (command.isEmpty()) {
                player.closeInventory()
                return@forEach
            }

            if (user.reward >= price) {
                user.reward -= price
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), String.format(command, player.name))
                player.sendMessage(
                    MessageConfigurationManager.modify(
                        "purchaseCompleted",
                        currentItem.itemMeta.displayName
                    )
                )
            } else {
                player.closeInventory()
                player.sendMessage(MessageConfigurationManager.find("enoughMoney"))
            }
        }
    }
}
package me.reidj.bossbounty.inventory

import me.reidj.bossbounty.app
import org.bukkit.Bukkit
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack

class ShopInventoryManager {

    lateinit var shopInventory: Inventory
    val inventoryMap = hashMapOf<Int, Pair<String, Int>>()

    private val menuSize = app.config.getInt("menuSize")
    private val menuTitle = app.config.getString("menuTitle")

    fun createInventory() {
        shopInventory = Bukkit.createInventory(null, menuSize, menuTitle)

        val configurationSection = app.config.getConfigurationSection("fillingItems")
        configurationSection.getKeys(false).forEach {
            val id = configurationSection.getInt("$it.id")
            val amount = configurationSection.getInt("$it.amount")
            val price = configurationSection.getInt("$it.price")
            val position = configurationSection.getInt("$it.position")
            val title = configurationSection.getString("$it.title")
            val command = configurationSection.getString("$it.command")
            val lore = configurationSection.getStringList("$it.lore")
            val itemStack = ItemStack(id, amount)

            itemStack.itemMeta = itemStack.itemMeta.also { meta ->
                meta.displayName = title
                if (lore.isNotEmpty())
                    meta.lore = lore
            }

            inventoryMap.putIfAbsent(position, command to price)

            shopInventory.setItem(position, itemStack)
        }
    }
}
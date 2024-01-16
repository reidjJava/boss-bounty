package me.reidj.ecoreward.inventory

import me.reidj.ecoreward.app
import org.bukkit.Bukkit
import org.bukkit.inventory.Inventory
import org.bukkit.inventory.ItemStack

class CustomInventoryManager {

    lateinit var inventory: Inventory

    private val menuSize = app.config.getInt("menuSize")
    private val menuTitle = app.config.getString("menuTitle")

    init {
        inventory = Bukkit.createInventory(null, menuSize, menuTitle)

        val configurationSection = app.config.getConfigurationSection("fillingItems")
        configurationSection.getKeys(false).forEach {
            val id = configurationSection.getInt("$it.id")
            val amount = configurationSection.getInt("$it.amount")
            val price = configurationSection.getInt("$it.price")
            val position = configurationSection.getInt("$it.position")
            val title = configurationSection.getString("$it.title")
            val lore = configurationSection.getStringList("$it.lore")
            val itemStack = ItemStack(id, amount)

            itemStack.itemMeta = itemStack.itemMeta.also { meta ->
                meta.displayName = title
                meta.lore = lore
            }

            inventory.setItem(position, itemStack)
        }
    }
}
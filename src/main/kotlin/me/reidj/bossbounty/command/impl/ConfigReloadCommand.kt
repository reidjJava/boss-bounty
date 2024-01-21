package me.reidj.bossbounty.command.impl

import me.reidj.bossbounty.app
import me.reidj.bossbounty.command.CommandInterface
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager.regCommand
import org.bukkit.entity.Player

class ConfigReloadCommand : CommandInterface {

    override fun registerAttributeCommand() {
        regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return HikariAPI.error("Недостаточно прав!")

                app.reloadConfig()
                app.shopInventoryManager.createInventory()

                return HikariAPI.fine("Успешно!")
            }
        }, "bountyreload", "br")
    }
}
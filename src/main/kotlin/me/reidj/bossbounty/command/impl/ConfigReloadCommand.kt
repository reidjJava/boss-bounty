package me.reidj.bossbounty.command.impl

import me.reidj.bossbounty.app
import me.reidj.bossbounty.command.CommandInterface
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager
import org.bukkit.entity.Player

class ConfigReloadCommand : CommandInterface {

    override fun registerAttributeCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return PluginHelperAPI.error("Недостаточно прав!")

                app.reloadConfig()
                app.shopInventoryManager.createInventory()

                return PluginHelperAPI.fine("Успешно!")
            }
        }, "bountyreload", "br")
    }
}
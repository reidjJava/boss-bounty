package me.reidj.ecoreward.command

import me.reidj.ecoreward.app
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager
import org.apache.commons.lang.math.NumberUtils
import org.bukkit.Bukkit
import org.bukkit.entity.Player

class GiveEconCommand {

    init {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (!player.isOp) return PluginHelperAPI.error("Недостаточно прав!")

                if (args.isEmpty()) PluginHelperAPI.error("Укажите аргументы!")

                val targetPlayer = Bukkit.getPlayer(args[0]) ?: return ""
                val user = app.getUser(targetPlayer) ?: return ""

                val arg = args[1]

                if (!NumberUtils.isNumber(arg)) PluginHelperAPI.error("Вы использовали недопустимый символ!")

                user.econ += arg.toInt()

                return PluginHelperAPI.fine("Успешно!")
            }
        }, "econgive", "eg")
    }
}
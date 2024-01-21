package me.reidj.bossbounty.command.impl

import me.reidj.bossbounty.app
import me.reidj.bossbounty.command.CommandInterface
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager.regCommand
import org.apache.commons.lang.math.NumberUtils
import org.bukkit.Bukkit
import org.bukkit.entity.Player

class GiveRewardCommand : CommandInterface {

    override fun registerAttributeCommand() {
        regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return HikariAPI.error("Недостаточно прав!")

                if (args.isEmpty()) HikariAPI.error("Укажите аргументы!")

                val targetPlayer = Bukkit.getPlayer(args[0]) ?: return ""
                val user = app.getUser(targetPlayer) ?: return ""

                val arg = args[1]

                if (!NumberUtils.isNumber(arg)) HikariAPI.error("Вы использовали недопустимый символ!")

                user.reward += arg.toInt()

                return HikariAPI.fine("Успешно!")
            }
        }, "bountygive", "bg")
    }
}
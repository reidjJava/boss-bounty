package me.reidj.bossbounty.command

import org.bukkit.entity.Player

interface CommandInterface {

    fun registerAttributeCommand()

    fun checkOp(player: Player) = !player.isOp
}
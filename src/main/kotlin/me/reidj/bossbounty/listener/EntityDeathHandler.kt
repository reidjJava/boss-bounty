package me.reidj.bossbounty.listener

import me.reidj.bossbounty.app
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.config.MessageConfigurationManager
import net.minecraft.nbt.NBTTagCompound
import noppes.npcs.info.WikiController
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent

class EntityDeathHandler : Listener {

    private val econ = app.config.getInt("econAmount")

    @EventHandler
    fun EntityDeathEvent.handle() {
        val npc = PluginHelperAPI.getNPCFromEntity(entity) ?: return
        val killer = entity.killer
        val wikiClones = WikiController.getWikiClones() as List<NBTTagCompound>

        if (wikiClones.any { it.func_74779_i("Name") == npc.display.name }) {
            app.getUser(killer)?.let {
                it.reward += econ
                killer.sendMessage(MessageConfigurationManager.modify("playerNotification", econ, it.reward))
            }
        }
    }
}
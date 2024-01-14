package me.reidj.ecoreward.listener

import me.reidj.ecoreward.app
import me.reidj.pluginhelper.config.MessageConfigurationManager
import net.minecraft.nbt.NBTTagCompound
import noppes.npcs.EntityNPCInterface
import noppes.npcs.NewFunction.cnpcs.event.npc.NPCDeathEvent
import noppes.npcs.info.WikiController
import org.bukkit.craftbukkit.v1_6_R3.entity.CraftLivingEntity
import org.bukkit.entity.LivingEntity
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent

class EntityDeathHandler : Listener {

    private val econ = app.config.getInt("econAmount")
    private val playerNotification = MessageConfigurationManager.find("playerNotification")

    @EventHandler
    fun EntityDeathEvent.handle() {
        if (entity is LivingEntity) {
            val npc = getNPCFromEntity(entity) ?: return
            val killer = entity.killer
            val wikiClones = WikiController.getWikiClones() as List<NBTTagCompound>

            if (wikiClones.any { it.func_74779_i("Name") == npc.display.name }) {
                app.getUser(killer)?.let {
                    it.econ += econ
                    killer.sendMessage(playerNotification)
                }
            }
        }
    }

    private fun getNPCFromEntity(entity: LivingEntity): EntityNPCInterface? {
        val nmsEntity = CraftLivingEntity::class.java.getMethod("getHandle").invoke(entity)
        if (nmsEntity is EntityNPCInterface) {
            return nmsEntity
        }
        return null
    }
}
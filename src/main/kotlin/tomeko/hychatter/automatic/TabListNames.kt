package tomeko.hychatter.automatic

import net.minecraft.client.Minecraft
import java.util.UUID

object TabListNames {
    fun names(): List<String> {
        //? if 1.8.9 {
        val mc = Minecraft.getMinecraft()
        val self = mc.thePlayer?.uniqueID
        val players = mc.netHandler?.playerInfoMap?.map { it.gameProfile.id to it.gameProfile.name } ?: return emptyList()
        //?} else {
        /*val mc = Minecraft.getInstance()
        val self = mc.player?.uuid
        val players = mc.connection?.listedOnlinePlayers?.map { it.profile.id() to it.profile.name() } ?: return emptyList()
        *///?}
        return players.mapNotNull { (id, name) -> name.takeIf { isPlayer(id, it, self) } }
    }

    private fun isPlayer(id: UUID?, name: String?, self: UUID?): Boolean =
        id != null && id != self && id.version() != 2 && name != null && AutocompleteCore.isValidUsername(name)
}

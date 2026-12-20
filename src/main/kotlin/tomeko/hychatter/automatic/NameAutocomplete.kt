package tomeko.hychatter.automatic

import net.minecraft.client.Minecraft
//? if 1.8.9 {
import net.minecraft.client.gui.GuiChat
import tomeko.hychatter.event.ClientSendMessageEvents
import tomeko.hychatter.event.ClientTickEvents
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents
*///?}
import net.hypixel.modapi.HypixelModAPI
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket
import tomeko.hychatter.config.HyChatterConfig
import tomeko.hychatter.utils.HypixelPackets
import java.util.UUID

object NameAutocomplete {
    val active: Boolean
        get() = HyChatterConfig.autocompletePlayerNames && HypixelPackets.onHypixel

    fun register() {
        NameHistory.register()
        HypixelCommands.register()

        ClientSendMessageEvents.COMMAND.register(::onCommandSend)
        HypixelModAPI.getInstance().createHandler(ClientboundHelloPacket::class.java) {
            if (HyChatterConfig.enabled && HyChatterConfig.autocompletePlayerNames) GuildMembers.refresh()
            //? if fabric
            //HypixelCommands.refresh()
        }
        //? if 1.8.9
        ClientTickEvents.END_CLIENT_TICK.register(::onClientTick)
    }

    private fun onCommandSend(command: String) {
        if (!active) return

        NameHistory.capture(command)
    }

    fun names(): Collection<String> {
        if (!active) return emptyList()

        val names = LinkedHashMap<String, String>()
        for (name in lobbyPlayers() + GuildMembers.members() + NameHistory.names()) names.putIfAbsent(name.lowercase(), name)
        return names.values
    }

    private fun lobbyPlayers(): List<String> {
        //? if 1.8.9 {
        val profiles = Minecraft.getMinecraft().netHandler?.playerInfoMap?.map { it.gameProfile } ?: return emptyList()
        return profiles.filter { !isNpc(it.id) }.map { it.name }.filter(AutocompleteCore::isValidUsername)
        //?} else {
        /*val profiles = Minecraft.getInstance().connection?.listedOnlinePlayers?.map { it.profile } ?: return emptyList()
        return profiles.filter { !isNpc(it.id()) }.map { it.name() }.filter(AutocompleteCore::isValidUsername)
        *///?}
    }

    // Hypixel NPCs use UUID v2
    private fun isNpc(id: UUID?): Boolean = id?.version() == 2

    //? if 1.8.9 {
    private var pendingScreen: GuiChat? = null
    private var pendingOptions: Array<String>? = null

    fun completeTab(screen: GuiChat, textBeforeCursor: String, word: String): Boolean {
        val options = HypixelCommands.complete(textBeforeCursor)
        if (options.isNullOrEmpty()) return false

        pendingScreen = screen
        pendingOptions = options.toTypedArray()
        return true
    }

    private fun onClientTick(mc: Minecraft) {
        val screen = pendingScreen ?: return
        val options = pendingOptions ?: return
        pendingScreen = null
        pendingOptions = null

        if (mc.currentScreen === screen) screen.onAutocompleteResponse(options)
    }
    //?}
}

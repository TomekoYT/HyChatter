package tomeko.hychatter.hiders

//? if 1.8.9 {
import net.minecraft.util.IChatComponent as Component
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.network.chat.Component
*///?}
//? if 1.8.9 {
import tomeko.hychatter.event.ClientReceiveMessageEvents
//?}
import tomeko.hychatter.config.HyChatterConfig
import tomeko.hychatter.config.LanguageData
import tomeko.hychatter.utils.HypixelPackets

object SoulWellAnnouncerRemover {
    fun register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register(::onGameReceive)
    }

    private fun onGameReceive(component: Component, fromActionBar: Boolean): Boolean {
        if (fromActionBar || !HyChatterConfig.removeSoulWellAnnouncements || !HypixelPackets.inSkywars || !HypixelPackets.inLobby) return true

        val message =
            //? if 1.8.9 {
            component.unformattedText
            //?} else {
            /*component.string
            *///?}

        return message.contains(": ") || !message.matches(LanguageData.SOUL_WELL_FIND)
    }
}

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

object EarnedCoinsAndExpRemover {
    fun register() {
        ClientReceiveMessageEvents.ALLOW_GAME.register(::onGameReceive)
    }

    private fun onGameReceive(component: Component, fromActionBar: Boolean): Boolean {
        if (fromActionBar || !HyChatterConfig.removeEarnedCoinsAndExp || !HypixelPackets.onHypixel) return true

        val message =
            //? if 1.8.9 {
            component.unformattedText
            //?} else {
            /*component.string
            *///?}

        if (!message.startsWith("+") && message.contains(": ")) return true
        return !message.matches(LanguageData.EARNED_COINS_AND_EXP)
    }
}

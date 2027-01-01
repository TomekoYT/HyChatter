package tomeko.hychatter.notifiers

//? if 1.8.9 {
import net.minecraft.util.IChatComponent as Component
import tomeko.hychatter.event.ClientReceiveMessageEvents
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.network.chat.TextColor
import net.minecraft.sounds.SoundEvents
import java.util.Optional
*///?}
import net.minecraft.client.Minecraft
import tomeko.hychatter.config.HyChatterConfig
import tomeko.hychatter.location.HypixelPackets

object LimboPmDing {
    fun register() {
        ClientReceiveMessageEvents.GAME.register(::onGameReceive)
    }

    private fun onGameReceive(message: Component, fromActionBar: Boolean) {
        if (fromActionBar || !HyChatterConfig.limboDing || !HypixelPackets.onHypixel || !HypixelPackets.inLimbo) return

        //? if 1.8.9 {
        if (message.formattedText.startsWith("§dFrom §r")) {
            Minecraft.getMinecraft().thePlayer?.playSound("random.orb", 1f, 1f)
        }
        //?} else {
        /*val firstSegmentMatches = { style: Style, text: String ->
            if (text.isEmpty()) Optional.empty<Boolean>()
            else Optional.of(text.startsWith("From ") && style.color == TextColor.fromLegacyFormat(ChatFormatting.LIGHT_PURPLE))
        }

        //? if >=26.4 {
        /*val isPrivateMessage = message.visitUnbounded(firstSegmentMatches, Style.EMPTY).orElse(false) ?: false
        *///?} else {
        val isPrivateMessage = message.visit(firstSegmentMatches, Style.EMPTY).orElse(false) ?: false
        //?}

        if (isPrivateMessage) {
            Minecraft.getInstance().player?.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1f, 1f)
        }
        *///?}
    }
}
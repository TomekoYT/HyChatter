package tomeko.hychatter.restylers

//? if 1.8.9 {
import net.minecraft.util.ChatComponentText
import net.minecraft.util.EnumChatFormatting
import net.minecraft.util.IChatComponent as Component
//?} else {
/*import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.FormattedText
import net.minecraft.network.chat.Style
import java.util.Optional
*///?}

import tomeko.hychatter.config.HyChatterConfig
//? if 1.8.9 {
import tomeko.hychatter.event.ClientReceiveMessageEvents
//?}
import tomeko.hychatter.utils.HypixelPackets
import tomeko.hychatter.utils.removeFormatting

object WhiteChatMessages {
    fun register() {
        ClientReceiveMessageEvents.MODIFY_GAME.register(::onChatReceive)
    }

    //? if !1.8.9 {
    /*private fun whitenPrivateMessage(message: Component): Component? {
        val result = Component.empty()
        var colonPassed = false

        fun whiten(style: Style): Style =
            if (style.color?.value == 0xAAAAAA) style.withColor(ChatFormatting.WHITE) else style

        message.visit(FormattedText.StyledContentConsumer<Unit> { style, text ->
            if (text.isEmpty()) return@StyledContentConsumer Optional.empty()

            if (colonPassed) {
                result.append(Component.literal(text).setStyle(whiten(style)))
                return@StyledContentConsumer Optional.empty()
            }

            val colonIndex = text.indexOf(':')
            if (colonIndex < 0) {
                result.append(Component.literal(text).setStyle(style))
                return@StyledContentConsumer Optional.empty()
            }

            val colonEnd = if (text.getOrNull(colonIndex + 1) == ' ') colonIndex + 2 else colonIndex + 1
            if (colonIndex > 0)
                result.append(Component.literal(text.substring(0, colonIndex)).setStyle(style))
            result.append(Component.literal(text.substring(colonIndex, colonEnd)).withStyle(ChatFormatting.WHITE))
            if (colonEnd < text.length)
                result.append(Component.literal(text.substring(colonEnd)).setStyle(whiten(style)))

            colonPassed = true
            Optional.empty()
        }, message.style)

        return if (colonPassed) result else null
    }
    *///?}

    private fun onChatReceive(message: Component, fromActionBar: Boolean): Component {
        if (fromActionBar || !HypixelPackets.onHypixel) return message

        val unformattedMessage =
        //? if 1.8.9
        message.unformattedText.removeFormatting()
            //? else
            //message.string.removeFormatting()

        if (HyChatterConfig.whitePrivateMessagesEnabled
            && HypixelPackets.onHypixel
            && (unformattedMessage.startsWith("From ")
                    || unformattedMessage.startsWith("To ")
                    || unformattedMessage.startsWith("Voicemail ")
                    || unformattedMessage.startsWith("PM"))
        ) {
            //? if 1.8.9 {
            val n = message.siblings.size
            if (n < 1) return message

            val newMessage =
                ChatComponentText(if (unformattedMessage.startsWith("From ")) "From " else if (unformattedMessage.startsWith("To ")) "To " else if (unformattedMessage.startsWith("Voicemail ")) "Voicemail " else "PM > ")
            newMessage.chatStyle.color = EnumChatFormatting.LIGHT_PURPLE

            var colonPassed = false
            for (i in 0 until n - 1) {
                val siblingComponent = message.siblings[i]
                val sibling = siblingComponent.unformattedText

                if (!colonPassed && sibling.contains(":")) {
                    val colonIndex = sibling.indexOf(":")
                    val colonEnd = if (sibling.getOrNull(colonIndex + 1) == ' ') colonIndex + 2 else colonIndex + 1

                    if (colonIndex > 0) {
                        val beforeColon =
                            ChatComponentText(sibling.substring(0, colonIndex))
                        beforeColon.chatStyle =
                            siblingComponent.chatStyle.createShallowCopy()
                        newMessage.appendSibling(beforeColon)
                    }

                    val colon = ChatComponentText(sibling.substring(colonIndex, colonEnd))
                    colon.chatStyle.color = EnumChatFormatting.WHITE
                    newMessage.appendSibling(colon)

                    if (colonEnd < sibling.length) {
                        val afterColon =
                            ChatComponentText(sibling.substring(colonEnd))
                        afterColon.chatStyle =
                            siblingComponent.chatStyle.createShallowCopy()
                        newMessage.appendSibling(afterColon)
                    }

                    colonPassed = true
                    continue
                }

                newMessage.appendSibling(siblingComponent.createCopy())
            }

            if (!colonPassed) return message

            val lastSibling = message.siblings[n - 1].createCopy()
            if (lastSibling.chatStyle.color == EnumChatFormatting.GRAY)
                lastSibling.chatStyle.color = EnumChatFormatting.WHITE
            newMessage.appendSibling(lastSibling)

            return newMessage
            //?} else {
            /*return whitenPrivateMessage(message) ?: message
            *///?}
        }

        //? if 1.8.9 {
        val formattedMessage = message.formattedText

        if (HyChatterConfig.whiteNoRankMessagesEnabled
            && HypixelPackets.onHypixel
            && formattedMessage.contains("§7: ")
        ) {
            return ChatComponentText(
                formattedMessage.replace("§7: ", "§f: ")
            )
        }
        //?} else {
        /*val formattedMessage = message.string

        if (HyChatterConfig.whiteNoRankMessagesEnabled
            && HypixelPackets.onHypixel
            && formattedMessage.contains("§7: ")
        ) return Component.nullToEmpty(formattedMessage.replace("§7: ", "§f: "))
        *///?}

        return message
    }
}
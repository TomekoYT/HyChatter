package tomeko.hychatter.restylers

//? if 1.8.9 {
import net.minecraft.client.gui.FontRenderer
import net.minecraft.util.EnumChatFormatting
import net.minecraft.util.IChatComponent
//?} else {
/*import net.minecraft.locale.Language
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.util.FormattedCharSequence
*///?}
import net.minecraft.client.Minecraft
import kotlin.math.ceil
import kotlin.math.roundToInt
import tomeko.hychatter.config.HyChatterConfig

object LineSeparators {
    private const val SEPARATOR_CHARS = "▬≡-"

    //? if 1.8.9 {
    @JvmStatic
    fun process(lines: List<IChatComponent>): List<IChatComponent> {
        if (!HyChatterConfig.enabled || !HyChatterConfig.lineBreakerTrim) return lines
        return trim(lines) { EnumChatFormatting.getTextWithoutFormattingCodes(it.unformattedText) }
    }

    private val cache = HashMap<String, String>()
    private var cachedChatWidth = -1

    @JvmStatic
    fun clean(formattedText: String): String {
        if (!HyChatterConfig.enabled || !HyChatterConfig.cleanLineSeparator) return formattedText
        val mc = Minecraft.getMinecraft()
        val chat = mc.ingameGUI.chatGUI
        val maxWidth = ceil(chat.chatWidth / chat.chatScale).toInt() + 3
        if (maxWidth != cachedChatWidth) {
            cache.clear()
            cachedChatWidth = maxWidth
        }
        cache[formattedText]?.let { return it }
        val processed = if (!isSeparator(EnumChatFormatting.getTextWithoutFormattingCodes(formattedText))) formattedText else {
            smooth(formattedText, mc.fontRendererObj, maxWidth)
        }
        if (cache.size >= 10000) cache.clear()
        cache[formattedText] = processed
        return processed
    }

    private fun smooth(text: String, font: FontRenderer, maxWidth: Int): String {
        val out = StringBuilder()
        var style = ""
        var i = 0
        while (i < text.length) {
            val c = text[i]
            if (c == '§' && i + 1 < text.length) {
                val code = text[i + 1].lowercaseChar()
                style = when (code) {
                    in "0123456789abcdef" -> "§$code"
                    'r' -> ""
                    else -> style + "§$code"
                }
                out.append(c).append(text[i + 1])
                i += 2
                continue
            }
            if (c !in SEPARATOR_CHARS) {
                out.append(c)
                i++
                continue
            }
            var end = i
            while (end < text.length && text[end] in SEPARATOR_CHARS) end++
            val runWidth = font.getStringWidth(style + text.substring(i, end))
            val spaceWidth = font.getStringWidth("$style ").coerceAtLeast(1)
            val spaces = (runWidth.toFloat() / spaceWidth).roundToInt().coerceAtLeast(1)
            out.append("§m").append(" ".repeat(spaces)).append("§r").append(style)
            i = end
        }
        return font.trimStringToWidth(out.toString(), maxWidth)
    }
    //?} else {
    /*@JvmStatic
    fun process(lines: List<FormattedCharSequence>, maxWidth: Int): List<FormattedCharSequence> {
        if (!HyChatterConfig.enabled) return lines
        val trimmed = if (HyChatterConfig.lineBreakerTrim) trim(lines, ::plain) else lines
        if (!HyChatterConfig.cleanLineSeparator) return trimmed
        return trimmed.map { if (isSeparator(plain(it))) clean(it, maxWidth) else it }
    }

    private fun clean(line: FormattedCharSequence, maxWidth: Int): FormattedCharSequence {
        val font = Minecraft.getInstance().font
        val text = Component.empty()
        var runStyle: Style? = null
        var runWidth = 0
        fun flush() {
            val style = runStyle ?: return
            val spaceWidth = font.width(Component.literal(" ").setStyle(style)).coerceAtLeast(1)
            val spaces = (runWidth.toFloat() / spaceWidth).roundToInt().coerceAtLeast(1)
            text.append(Component.literal(" ".repeat(spaces)).setStyle(style.withStrikethrough(true)))
            runStyle = null
            runWidth = 0
        }
        line.accept { _, style, codePoint ->
            if (Character.toString(codePoint) in SEPARATOR_CHARS) {
                if (runStyle != null && runStyle != style) flush()
                runStyle = style
                runWidth += font.width(Component.literal(Character.toString(codePoint)).setStyle(style))
            } else {
                flush()
                text.append(Component.literal(Character.toString(codePoint)).setStyle(style))
            }
            true
        }
        flush()
        return Language.getInstance().getVisualOrder(font.substrByWidth(text, maxWidth + 6))
    }

    private fun plain(line: FormattedCharSequence): String {
        val builder = StringBuilder()
        line.accept { _, _, codePoint ->
            builder.appendCodePoint(codePoint)
            true
        }
        return builder.toString()
    }
    *///?}

    private fun <T> trim(lines: List<T>, text: (T) -> String): List<T> {
        val result = lines.toMutableList()
        val iterator = result.listIterator()
        while (iterator.hasNext()) {
            val next = iterator.next()
            if (iterator.hasNext() && isSeparator(text(next))) {
                while (iterator.hasNext()) {
                    if (isSeparator(text(iterator.next()))) iterator.remove() else break
                }
            }
        }
        return result
    }

    private fun isSeparator(s: String): Boolean {
        val t = s.trim()
        return t.isNotEmpty() && (
                (t.startsWith("-") && t.endsWith("-")) ||
                        (t.startsWith("▬") && t.endsWith("▬")) ||
                        (t.startsWith("≡") && t.endsWith("≡"))
                )
    }
}

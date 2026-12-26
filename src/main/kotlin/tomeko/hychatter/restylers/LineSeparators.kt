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
        val mc = Minecraft.getMinecraft()
        val chat = mc.ingameGUI.chatGUI
        val width = ceil(chat.chatWidth / chat.chatScale).toInt() + 3
        val charsWidth = mc.fontRendererObj.getStringWidth("$SEPARATOR_CHARS ")
        if (width != maxWidth || charsWidth != cachedCharsWidth) {
            cache.clear()
            maxWidth = width
            cachedCharsWidth = charsWidth
        }
        if (!HyChatterConfig.enabled || !HyChatterConfig.lineBreakerTrim) return lines
        return trim(lines) { EnumChatFormatting.getTextWithoutFormattingCodes(it.unformattedText) }
    }

    private val cache = HashMap<String, String>()
    private var maxWidth = 0
    private var cachedCharsWidth = 0
    private val separatorRun = Regex("[$SEPARATOR_CHARS]+")

    @JvmStatic
    fun clean(formattedText: String): String {
        if (!HyChatterConfig.enabled || !HyChatterConfig.cleanLineSeparator) return formattedText
        cache[formattedText]?.let { return it }
        val processed = if (!isSeparator(EnumChatFormatting.getTextWithoutFormattingCodes(formattedText))) formattedText else {
            smooth(formattedText, Minecraft.getMinecraft().fontRendererObj)
        }
        if (cache.size >= 10000) cache.clear()
        cache[formattedText] = processed
        return processed
    }

    private fun smooth(text: String, font: FontRenderer): String {
        var missingWidth = 0
        val smoothed = separatorRun.replace(text) {
            val style = FontRenderer.getFormatFromString(text.substring(0, it.range.first))
            missingWidth += font.getStringWidth(style + it.value)
            val spaceWidth = font.getStringWidth("$style ").coerceAtLeast(1)
            val spaces = (missingWidth.toFloat() / spaceWidth).roundToInt().coerceAtLeast(0)
            missingWidth -= spaces * spaceWidth
            "§m" + " ".repeat(spaces) + "§r" + style
        }
        return font.trimStringToWidth(smoothed, maxWidth)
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
        val run = StringBuilder()
        var missingWidth = 0f
        fun flush() {
            val style = runStyle ?: return
            missingWidth += font.splitter.stringWidth(Component.literal(run.toString()).setStyle(style))
            val spaceWidth = font.splitter.stringWidth(Component.literal(" ").setStyle(style)).coerceAtLeast(1f)
            val spaces = (missingWidth / spaceWidth).roundToInt().coerceAtLeast(0)
            missingWidth -= spaces * spaceWidth
            text.append(Component.literal(" ".repeat(spaces)).setStyle(style.withStrikethrough(true)))
            runStyle = null
            run.clear()
        }
        line.accept { _, style, codePoint ->
            if (Character.toString(codePoint) in SEPARATOR_CHARS) {
                if (runStyle != null && runStyle != style) flush()
                runStyle = style
                run.appendCodePoint(codePoint)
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

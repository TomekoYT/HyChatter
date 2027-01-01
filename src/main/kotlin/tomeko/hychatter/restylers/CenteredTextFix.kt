package tomeko.hychatter.restylers

//? if 1.8.9 {
import net.minecraft.client.gui.FontRenderer
import net.minecraft.util.ChatComponentText
import net.minecraft.util.ChatStyle
import net.minecraft.util.EnumChatFormatting
import net.minecraft.util.IChatComponent
//?} else {
/*import net.minecraft.client.gui.components.ComponentRenderUtils
import net.minecraft.locale.Language
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.util.FormattedCharSequence
*///?}
import net.minecraft.client.Minecraft
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt
import tomeko.hychatter.config.HyChatterConfig
import tomeko.hychatter.location.HypixelPackets

object CenteredTextFix {
    private const val SEPARATOR_CHARS = "▬≡-"
    private const val DEFAULT_WIDTH = 320
    private const val TOLERANCE = 6

    //? if 1.8.9 {
    fun center(message: IChatComponent, maxWidth: Int): IChatComponent {
        if (!HypixelPackets.onHypixel || !HyChatterConfig.fixCenteredText) return message
        val cells = relayout(cells(message), maxWidth, metrics) ?: return message

        val result = ChatComponentText("")
        forEachRun(cells) { text, style -> result.appendSibling(ChatComponentText(text).setChatStyle(copy(style))) }
        return result
    }

    private val metrics = object : Metrics<ChatStyle> {
        override fun width(char: String, style: ChatStyle) =
            Minecraft.getMinecraft().fontRendererObj.getStringWidth(style.formattingCode + char).toFloat()

        override fun isBold(style: ChatStyle) = style.bold
        override fun isStrikethrough(style: ChatStyle) = style.strikethrough
        override fun bold(style: ChatStyle, bold: Boolean): ChatStyle = copy(style).setBold(bold)
    }

    private fun copy(style: ChatStyle): ChatStyle = ChatStyle()
        .setColor(style.color)
        .setBold(style.bold)
        .setItalic(style.italic)
        .setUnderlined(style.underlined)
        .setStrikethrough(style.strikethrough)
        .setObfuscated(style.obfuscated)
        .setChatClickEvent(style.chatClickEvent)
        .setChatHoverEvent(style.chatHoverEvent)
        .setInsertion(style.insertion)

    private fun cells(message: IChatComponent): List<Cell<ChatStyle>> {
        val cells = mutableListOf<Cell<ChatStyle>>()
        for (part in message) {
            val text = part.unformattedTextForChat
            val base = part.chatStyle
            var style = copy(base)
            var i = 0
            while (i < text.length) {
                if (text[i] == '§' && i + 1 < text.length) {
                    val code = text[i + 1].lowercaseChar()
                    val format = EnumChatFormatting.entries.firstOrNull { it.toString()[1] == code }
                    if (format != null) style = applyFormat(format, style, base)
                    i += 2
                    continue
                }
                val length = Character.charCount(text.codePointAt(i))
                cells += Cell(text.substring(i, i + length), style)
                i += length
            }
        }
        return cells
    }

    private fun applyFormat(format: EnumChatFormatting, current: ChatStyle, base: ChatStyle): ChatStyle {
        if (format.isColor || format == EnumChatFormatting.RESET) {
            return copy(base)
                .setColor(if (format.isColor) format else EnumChatFormatting.WHITE)
                .setBold(false)
                .setItalic(false)
                .setUnderlined(false)
                .setStrikethrough(false)
                .setObfuscated(false)
        }
        val style = copy(current)
        when (format) {
            EnumChatFormatting.BOLD -> style.bold = true
            EnumChatFormatting.ITALIC -> style.italic = true
            EnumChatFormatting.UNDERLINE -> style.underlined = true
            EnumChatFormatting.STRIKETHROUGH -> style.strikethrough = true
            EnumChatFormatting.OBFUSCATED -> style.obfuscated = true
            else -> {}
        }
        return style
    }

    fun process(lines: List<IChatComponent>): List<IChatComponent> {
        val mc = Minecraft.getMinecraft()
        val chat = mc.ingameGUI.chatGUI
        val width = ceil(chat.chatWidth / chat.chatScale).toInt() + 3
        val charsWidth = mc.fontRendererObj.getStringWidth("$SEPARATOR_CHARS ")
        if (width != cleanWidth || charsWidth != cachedCharsWidth) {
            cache.clear()
            cleanWidth = width
            cachedCharsWidth = charsWidth
        }
        if (!HyChatterConfig.enabled || !HyChatterConfig.fixCenteredText) return lines
        return trimSeparators(lines) { EnumChatFormatting.getTextWithoutFormattingCodes(it.unformattedText) }
    }

    private val cache = HashMap<String, String>()
    private var cleanWidth = 0
    private var cachedCharsWidth = 0
    private val separatorRun = Regex("[$SEPARATOR_CHARS]+")

    fun clean(formattedText: String): String {
        if (!HyChatterConfig.enabled || !HyChatterConfig.cleanLineSeparator) return formattedText
        cache[formattedText]?.let { return it }
        val processed =
            if (!isSeparator(EnumChatFormatting.getTextWithoutFormattingCodes(formattedText))) formattedText else {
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
        return font.trimStringToWidth(smoothed, cleanWidth)
    }
    //?} else {
    /*fun center(message: Component, maxWidth: Int): List<FormattedCharSequence>? {
        if (!HypixelPackets.onHypixel || !HyChatterConfig.fixCenteredText) return null
        val original = mutableListOf<Cell<Style>>()
        Language.getInstance().getVisualOrder(message).accept { _, style, codePoint ->
            original.add(Cell(String(Character.toChars(codePoint)), style))
            true
        }
        val cells = relayout(original, maxWidth, metrics) ?: return null

        val result = Component.empty()
        forEachRun(cells) { text, style -> result.append(Component.literal(text).setStyle(style)) }
        return ComponentRenderUtils.wrapComponents(result, maxWidth, Minecraft.getInstance().font)
    }

    private val metrics = object : Metrics<Style> {
        override fun width(char: String, style: Style) = Minecraft.getInstance().font.splitter.stringWidth(Component.literal(char).setStyle(style))

        override fun isBold(style: Style) = style.isBold
        override fun isStrikethrough(style: Style) = style.isStrikethrough
        override fun bold(style: Style, bold: Boolean): Style = style.withBold(bold)
    }

    fun process(lines: List<FormattedCharSequence>, maxWidth: Int): List<FormattedCharSequence> {
        if (!HyChatterConfig.enabled) return lines
        val trimmed = if (HyChatterConfig.fixCenteredText) trimSeparators(lines, ::plain) else lines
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

    private fun <S> relayout(cells: List<Cell<S>>, maxWidth: Int, metrics: Metrics<S>): List<Cell<S>>? {
        val result = mutableListOf<Cell<S>>()
        var changed = false
        var start = 0
        while (start <= cells.size) {
            var end = start
            while (end < cells.size && cells[end].char != "\n") end++
            val line = cells.subList(start, end)
            val lines = layout(line, maxWidth, metrics)
            if (lines == null) result.addAll(line) else {
                changed = true
                lines.forEachIndexed { index, replacement ->
                    if (index > 0) result.add(Cell("\n", replacement.first().style))
                    result.addAll(replacement)
                }
            }
            if (end < cells.size) result.add(cells[end])
            start = end + 1
        }
        return if (changed) result else null
    }

    private fun <S> forEachRun(cells: List<Cell<S>>, action: (String, S) -> Unit) {
        var start = 0
        while (start < cells.size) {
            val style = cells[start].style
            var end = start
            val text = StringBuilder()
            while (end < cells.size && cells[end].style == style) text.append(cells[end++].char)
            action(text.toString(), style)
            start = end
        }
    }

    private fun <T> trimSeparators(lines: List<T>, text: (T) -> String): List<T> {
        val result = lines.toMutableList()
        val iterator = result.listIterator()
        while (iterator.hasNext()) {
            val next = iterator.next()
            if (iterator.hasNext() && isSeparator(text(next))) {
                while (iterator.hasNext()) {
                    if (isOverflow(text(iterator.next()))) iterator.remove() else break
                }
            }
        }
        return result
    }

    private fun isOverflow(s: String): Boolean {
        val t = s.trim()
        return t.isNotEmpty() && t.all { it in SEPARATOR_CHARS }
    }

    private fun isSeparator(s: String): Boolean {
        val t = s.trim()
        return t.isNotEmpty() && ((t.startsWith("-") && t.endsWith("-")) || (t.startsWith("▬") && t.endsWith("▬")) || (t.startsWith(
            "≡"
        ) && t.endsWith("≡")))
    }

    private class Cell<S>(val char: String, val style: S)

    private interface Metrics<S> {
        fun width(char: String, style: S): Float
        fun isBold(style: S): Boolean
        fun isStrikethrough(style: S): Boolean
        fun bold(style: S, bold: Boolean): S
    }

    private fun <S> layout(line: List<Cell<S>>, maxWidth: Int, metrics: Metrics<S>): List<List<Cell<S>>>? {
        if (maxWidth >= DEFAULT_WIDTH) return null
        val start = line.indexOfFirst { !isBlank(it, metrics) }
        if (start < 0) return null
        val end = line.indexOfLast { !isBlank(it, metrics) } + 1
        val content = line.subList(start, end)
        if (start > 0 && content.all { it.char in SEPARATOR_CHARS }) {
            val fitting = fill(content.first(), minOf(width(content, metrics), maxWidth.toFloat()), metrics)
            return listOf(padToCenter(fitting, maxWidth, metrics))
        }
        return header(content, maxWidth, metrics) ?: if (start > 0) centered(
            line.subList(0, start),
            content,
            maxWidth,
            metrics
        ) else null
    }

    private fun <S> header(content: List<Cell<S>>, maxWidth: Int, metrics: Metrics<S>): List<List<Cell<S>>>? {
        val left = content.takeWhile { it.char in SEPARATOR_CHARS }
        val right = content.takeLastWhile { it.char in SEPARATOR_CHARS }
        if (left.size < 2 || right.size < 2 || left.size + right.size >= content.size) return null
        val title = trimBlank(content.subList(left.size, content.size - right.size), metrics)
        if (title.isEmpty() || title.all { it.char in SEPARATOR_CHARS }) return null
        if (width(content, metrics) <= maxWidth) return null

        val space = Cell(" ", left.last().style)
        val reserved = 3 * (metrics.width(left[0].char, left[0].style) + metrics.width(
            right[0].char,
            right[0].style
        )) + 2 * metrics.width(" ", space.style)
        val lines = wrap(title, maxWidth - reserved, metrics)
        val middle = (lines.size - 1) / 2

        return lines.mapIndexed { index, text ->
            if (index != middle) return@mapIndexed padToCenter(text, maxWidth, metrics)

            val inner = buildList {
                add(space)
                addAll(text)
                add(Cell(" ", right.first().style))
            }

            val side = (maxWidth - width(inner, metrics)) / 2

            buildList {
                addAll(fill(left.first(), side, metrics))
                addAll(inner)
                addAll(fill(right.first(), side, metrics))
            }
        }
    }

    private fun <S> centered(
        padding: List<Cell<S>>,
        content: List<Cell<S>>,
        maxWidth: Int,
        metrics: Metrics<S>
    ): List<List<Cell<S>>>? {
        var text = content
        var left = emptyList<Cell<S>>()
        var right = emptyList<Cell<S>>()

        val leading = text.takeWhile(::isChevron)
        if (leading.size >= 2 && text.getOrNull(leading.size)?.char == " ") {
            val rest = trimBlank(text.subList(leading.size, text.size), metrics)
            left = text.subList(0, text.size - rest.size)
            text = rest
        }
        val trailing = text.takeLastWhile(::isChevron)
        if (trailing.size >= 2 && text.getOrNull(text.size - trailing.size - 1)?.char == " ") {
            val rest = trimBlank(text.subList(0, text.size - trailing.size), metrics)
            right = text.subList(rest.size, text.size)
            text = rest
        }

        val paddingWidth = vanillaWidth(padding, metrics)
        val textWidth = vanillaWidth(text, metrics)
        if (!isCentered(paddingWidth, vanillaWidth(content, metrics)) && !isCentered(
                paddingWidth,
                textWidth
            ) && !isCentered(paddingWidth + vanillaWidth(left, metrics), textWidth)
        ) return null

        var available = maxWidth - width(left, metrics) - width(right, metrics)
        if (available < maxWidth / 3f) {
            left = emptyList()
            right = emptyList()
            available = maxWidth.toFloat()
        }

        val lines = wrap(text, available, metrics)
        val middle = (lines.size - 1) / 2
        return lines.mapIndexed { index, part ->
            if (index != middle) return@mapIndexed padToCenter(part, maxWidth, metrics)

            val combined = buildList {
                addAll(left)
                addAll(part)
                addAll(right)
            }

            padToCenter(
                combined,
                maxWidth,
                metrics,
                width(left, metrics),
                width(right, metrics)
            )
        }
    }

    private fun isChevron(cell: Cell<*>) = cell.char == "<" || cell.char == ">"

    private fun <S> isBlank(cell: Cell<S>, metrics: Metrics<S>) =
        cell.char == " " && !metrics.isStrikethrough(cell.style)

    private fun <S> trimBlank(cells: List<Cell<S>>, metrics: Metrics<S>): List<Cell<S>> {
        val start = cells.indexOfFirst { !isBlank(it, metrics) }
        if (start < 0) return emptyList()
        return cells.subList(start, cells.indexOfLast { !isBlank(it, metrics) } + 1)
    }

    private fun isCentered(paddingWidth: Float, textWidth: Float) =
        abs(DEFAULT_WIDTH / 2 - (paddingWidth + textWidth / 2)) <= TOLERANCE

    private fun <S> width(cells: List<Cell<S>>, metrics: Metrics<S>): Float =
        cells.fold(0f) { total, cell -> total + metrics.width(cell.char, cell.style) }

    private fun <S> vanillaWidth(cells: List<Cell<S>>, metrics: Metrics<S>): Float =
        cells.fold(0f) { total, cell ->
            val c = cell.char[0]
            total + if (c !in ' '..'~') metrics.width(cell.char, cell.style) else {
                val width = when (c) {
                    '!', '\'', ',', '.', ':', ';', 'i', '|' -> 2
                    '`', 'l' -> 3
                    ' ', '"', '(', ')', '*', 'I', '[', ']', 't', '{', '}' -> 4
                    '<', '>', 'f', 'k' -> 5
                    '@', '~' -> 7
                    else -> 6
                }
                (width + if (metrics.isBold(cell.style)) 1 else 0).toFloat()
            }
        }

    private fun <S> wrap(cells: List<Cell<S>>, maxWidth: Float, metrics: Metrics<S>): List<List<Cell<S>>> {
        val lines = mutableListOf<List<Cell<S>>>()
        var rest = cells
        while (rest.isNotEmpty()) {
            var used = 0f
            var count = 0
            while (count < rest.size && used + metrics.width(rest[count].char, rest[count].style) <= maxWidth) {
                used += metrics.width(rest[count].char, rest[count].style)
                count++
            }
            if (count < rest.size) {
                val space = (count downTo 1).firstOrNull { rest[it].char == " " }
                if (space != null) count = space
            }
            count = count.coerceAtLeast(1)
            lines += trimBlank(rest.subList(0, count), metrics)
            rest = trimBlank(rest.subList(count, rest.size), metrics)
        }
        return lines
    }

    private fun <S> padToCenter(
        cells: List<Cell<S>>,
        maxWidth: Int,
        metrics: Metrics<S>,
        leftWidth: Float = 0f,
        rightWidth: Float = 0f
    ): List<Cell<S>> {
        if (cells.isEmpty()) return cells
        val total = width(cells, metrics)
        val titleWidth = total - leftWidth - rightWidth
        val target = ((maxWidth - titleWidth) / 2 - leftWidth).coerceAtMost(maxWidth - total).coerceAtLeast(0f)
        val plain = metrics.bold(cells.first().style, false)
        val bold = metrics.bold(cells.first().style, true)
        val plainWidth = metrics.width(" ", plain).coerceAtLeast(1f)
        val boldWidth = metrics.width(" ", bold).coerceAtLeast(1f)

        val [plainCount, boldCount] = (0..4).map { boldCount ->
            ((target - boldCount * boldWidth) / plainWidth).roundToInt().coerceAtLeast(0) to boldCount
        }.minByOrNull { [p, b] -> abs(target - p * plainWidth - b * boldWidth) }!!

        return buildList {
            addAll(List(plainCount) { Cell(" ", plain) })
            addAll(List(boldCount) { Cell(" ", bold) })
            addAll(cells)
        }
    }

    private fun <S> fill(cell: Cell<S>, width: Float, metrics: Metrics<S>): List<Cell<S>> {
        val count = (width / metrics.width(cell.char, cell.style).coerceAtLeast(1f)).toInt().coerceAtLeast(0)
        return List(count) { cell }
    }
}
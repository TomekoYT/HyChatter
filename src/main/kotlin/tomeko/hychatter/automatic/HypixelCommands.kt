package tomeko.hychatter.automatic

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.StringArgumentType
import com.mojang.brigadier.builder.ArgumentBuilder
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.suggestion.SuggestionProvider
import com.mojang.brigadier.suggestion.Suggestions
import com.mojang.brigadier.suggestion.SuggestionsBuilder
import com.mojang.brigadier.tree.CommandNode
import com.mojang.brigadier.tree.RootCommandNode
//? if fabric {
/*import net.fabricmc.fabric.api.client.command.v2.ClientCommands
import net.minecraft.client.Minecraft
*///?}
import tomeko.hychatter.config.RemoteData
import java.util.concurrent.CompletableFuture

// Hypixel doesn't send completions for most of its commands
object HypixelCommands {
    private const val FORMAT = 1

    private enum class Arg(val greedy: Boolean) { PLAYER(false), PLAYERS(true), GAME(false), WORD(false), TEXT(true) }

    private class Spec(val args: List<Arg>, val sub: Map<String, Spec>, val remember: Boolean)

    @Volatile private var commands: Map<String, Spec> = emptyMap()
    @Volatile private var dispatcher: CommandDispatcher<Any>? = null
    private val SOURCE = Any()

    fun register() = RemoteData.load("commands.json", ::load)

    private fun load(root: JsonObject) {
        require(root.get("format").asInt == FORMAT) { "unknown format" }

        val parsed = LinkedHashMap<String, Spec>()
        for ((name, value) in root.getAsJsonObject("commands").entrySet()) {
            val command = value.asJsonObject
            val spec = parse(command)
            parsed[name] = spec
            command.getAsJsonArray("aliases")?.forEach { parsed[it.asString] = spec }
        }
        commands = parsed
        dispatcher = null
        //? if fabric
        //refresh()
    }

    private fun parse(json: JsonElement): Spec {
        if (json.isJsonArray) return Spec(args(json.asJsonArray), emptyMap(), false)
        val command = json.asJsonObject
        val sub = command.getAsJsonObject("sub")?.entrySet()?.associate { (name, value) -> name to parse(value) }
        return Spec(command.getAsJsonArray("takes")?.let(::args) ?: emptyList(), sub ?: emptyMap(), command.get("remember")?.asBoolean ?: false)
    }

    private fun args(array: JsonArray): List<Arg> =
        array.map { kind -> Arg.values().firstOrNull { it.name.equals(kind.asString, ignoreCase = true) } ?: Arg.TEXT }

    private fun <S> nodes(): List<CommandNode<S>> = commands.map { (name, spec) -> literal<S>(name, spec).build() }

    private fun <S> literal(name: String, spec: Spec): LiteralArgumentBuilder<S> {
        val node = LiteralArgumentBuilder.literal<S>(name).executes { 1 }
        for ((subName, subSpec) in spec.sub) node.then(literal<S>(subName, subSpec))
        arguments<S>(spec)?.let { node.then(it) }
        return node
    }

    private fun <S> arguments(spec: Spec): ArgumentBuilder<S, *>? {
        var next: ArgumentBuilder<S, *>? = null
        for (i in spec.args.indices.reversed()) {
            val arg = spec.args[i]
            val type = if (arg.greedy) StringArgumentType.greedyString() else StringArgumentType.word()
            val node = RequiredArgumentBuilder.argument<S, String>("${arg.name.lowercase()}$i", type).executes { 1 }
            suggestions<S>(arg)?.let { node.suggests(it) }
            next?.let { node.then(it) }
            next = node
        }
        return next
    }

    private fun <S> suggestions(arg: Arg): SuggestionProvider<S>? = when (arg) {
        Arg.PLAYER -> SuggestionProvider { _, builder -> suggest(builder, NameAutocomplete.names()) }
        Arg.PLAYERS -> SuggestionProvider { _, builder ->
            val start = builder.remaining.lastIndexOf(' ') + 1
            val typed = builder.remaining.substring(0, start).split(' ').filter { it.isNotEmpty() }.map { it.lowercase() }.toSet()
            suggest(builder.createOffset(builder.start + start), NameAutocomplete.names(), typed)
        }
        Arg.GAME -> SuggestionProvider { _, builder -> suggest(builder, PlayGames.games()) }
        else -> null
    }

    private fun suggest(builder: SuggestionsBuilder, options: Collection<String>, exclude: Set<String> = emptySet()): CompletableFuture<Suggestions> {
        for (option in options) {
            val key = option.lowercase()
            if (key.startsWith(builder.remainingLowerCase) && key !in exclude) builder.suggest(option)
        }
        return builder.buildFuture()
    }

    fun <S> patch(dispatcher: CommandDispatcher<S>): CommandDispatcher<S> {
        if (!NameAutocomplete.active || commands.isEmpty()) return dispatcher

        val root = RootCommandNode<S>()
        for (child in dispatcher.root.children) {
            if (child.name !in commands) root.addChild(child)
        }
        for (node in nodes<S>()) root.addChild(node)
        return CommandDispatcher(root)
    }

    //? if fabric {
    /*fun refresh() = Minecraft.getInstance().execute {
        try {
            ClientCommands.refreshCommandCompletions()
        } catch (_: IllegalStateException) {
            // Not connected yet
        }
    }
    *///?}

    fun complete(textBeforeCursor: String): List<String>? {
        if (!NameAutocomplete.active || !textBeforeCursor.startsWith("/")) return null
        val input = textBeforeCursor.substring(1).lowercase()
        val space = input.indexOf(' ')
        if (space < 0 || input.substring(0, space) !in commands) return null

        val dispatcher = dispatcher ?: CommandDispatcher(RootCommandNode<Any>().also { root -> nodes<Any>().forEach(root::addChild) })
            .also { dispatcher = it }
        val suggestions = dispatcher.getCompletionSuggestions(dispatcher.parse(input, SOURCE), input.length).getNow(null) ?: return null
        val wordStart = input.lastIndexOf(' ') + 1
        return suggestions.list.filter { it.range.start == wordStart }.map { it.text }
    }

    fun rememberedNames(command: String): List<String> {
        val words = command.trim().split(Regex(" +"))
        var spec = commands[words[0].lowercase()] ?: return emptyList()
        var i = 1
        while (i < words.size) {
            spec = spec.sub[words[i].lowercase()] ?: break
            i++
        }
        if (!spec.remember) return emptyList()

        val names = mutableListOf<String>()
        for (arg in spec.args) {
            if (arg == Arg.PLAYER) words.getOrNull(i)?.let(names::add)
            if (arg == Arg.PLAYERS) names += words.drop(i)
            if (arg.greedy) break
            i++
        }
        return names.filter(AutocompleteCore::isValidUsername)
    }
}

package tomeko.hychatter.config

import com.google.gson.JsonObject
import tomeko.hychatter.utils.Debug
import tomeko.hychatter.utils.RemoteData
import kotlin.properties.ReadOnlyProperty

object LanguageData {
    private data class Rules(
        val patterns: Map<String, Regex> = emptyMap(),
        val strings: Map<String, String> = emptyMap(),
    )

    @Volatile private var rules = Rules()

    // Missing entries match nothing
    private val NO_MATCH = Regex("(?!)")
    private val regex = ReadOnlyProperty<Any?, Regex> { _, property -> rules.patterns[property.name] ?: NO_MATCH }
    private val string = ReadOnlyProperty<Any?, String> { _, property -> rules.strings[property.name] ?: "\u0000" }

    fun register() = RemoteData.load("language.json", ::apply)

    private fun apply(response: JsonObject) {
        val patterns = mutableMapOf<String, Regex>()
        response.getAsJsonObject("regexes")?.entrySet()?.forEach { (name, value) ->
            val pattern = if (value.isJsonObject) {
                val prefix = value.asJsonObject.get("prefix")?.asString ?: ""
                val suffix = value.asJsonObject.get("suffix")?.asString ?: ""
                val array = value.asJsonObject.getAsJsonArray("patterns")
                prefix + array.joinToString("|") { "(?:${it.asString})" } + suffix
            } else {
                value.asString
            }
            patterns[name] = Regex(pattern)
        }

        val strings = mutableMapOf<String, String>()
        response.getAsJsonObject("strings")?.entrySet()?.forEach {
            strings[it.key] = it.value.asString
        }

        rules = Rules(patterns, strings)
        Debug.log("Successfully fetched ${patterns.size} regexes and ${strings.size} strings.")
    }

    val FRIEND_REQUEST by regex
    val POPUP_FRIEND_REQUEST by regex
    val POPUP_PARTY_INVITE by regex
    val POPUP_GUILD_INVITE by regex
    val POPUP_GUILD_PARTY_INVITE by regex
    val POPUP_DUEL_REQUEST by regex
    val POPUP_SKYBLOCK_TRADE by regex
    val GUILD_JOIN by regex

    val GAME_JOIN by regex
    val GAME_LEAVE by regex
    val GAME_STARTING by regex

    val GAME_END by regex
    val CASUAL_GAME_END by regex

    val PARTY_CHANNEL by regex
    val GUILD_CHANNEL by regex
    val FRIEND_CHANNEL by regex
    val OFFICER_CHANNEL by regex

    val PRIVATE_MESSAGE by regex

    val AUTO_AFK_REPLY by regex

    val AUTO_CHAT_SWAPPER_PARTY_LEAVE by regex
    val AUTO_CHAT_SWAPPER_PARTY_JOIN by regex
    val AUTO_CHAT_SWAPPER_CHANNEL_SWAP by regex

    val PLAYER_CONNECTION_STATUS by regex

    val ACHIEVEMENT_UNLOCKED by regex
    val LEVEL_UP by regex

    val GG_MESSAGES by regex
    val GL_MESSAGES by regex

    val ALREADY_IN_CHANNEL by string
    val PARTY_CONFIRM_WARP by string

    val WATCHDOG_ANNOUNCEMENT by string
    val WATCHDOG_BAN by string

    val CANNOT_SHOUT_BEFORE_SKYWARS by string
    val CANNOT_SHOUT_BEFORE_GAME by string
    val CANNOT_SHOUT_AFTER_GAME by string
    val NO_SPECTATOR_COMMANDS by string

    val GAME_START_CANCELLED by string
    val GAME_START_DELAYED by string
}

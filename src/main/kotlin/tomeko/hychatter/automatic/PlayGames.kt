package tomeko.hychatter.automatic

//? if 1.8.9 {
import tomeko.hychatter.event.ClientSendMessageEvents
//?} else
//import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents
import tomeko.hychatter.config.RemoteData
import java.util.Locale

object PlayGames {
    @Volatile private var games: Map<String, String> = emptyMap()
    @Volatile private var gameList: List<String> = emptyList()

    fun register() {
        RemoteData.load("game_aliases.json") { json ->
            games = json.entrySet().associate { it.key to it.value.asString }
            gameList = (games.keys + games.values).distinct()
        }

        ClientSendMessageEvents.MODIFY_COMMAND.register(::replaceAlias)
    }

    fun games(): List<String> = if (NameAutocomplete.active) gameList else emptyList()

    private fun replaceAlias(command: String): String {
        if (!NameAutocomplete.active) return command
        val words = command.split(' ')
        if (words.size < 2 || !words[0].equals("play", ignoreCase = true)) return command

        val mode = games[words[1].lowercase(Locale.ENGLISH)] ?: return command
        return (listOf(words[0], mode) + words.drop(2)).joinToString(" ")
    }
}

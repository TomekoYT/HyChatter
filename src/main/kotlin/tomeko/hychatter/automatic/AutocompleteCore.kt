package tomeko.hychatter.automatic

import com.google.gson.JsonParser

object AutocompleteCore {
    private val USERNAME = Regex("[A-Za-z0-9_]{1,16}")

    fun isValidUsername(name: String): Boolean = USERNAME.matches(name)

    fun parseMembers(body: String): Set<String> = try {
        val root = JsonParser().parse(body)
        if (!root.isJsonObject) emptySet() else {
            val array = root.asJsonObject.getAsJsonArray("members")
            array?.map { it.asString }?.filter(::isValidUsername)?.toSet() ?: emptySet()
        }
    } catch (_: Exception) {
        emptySet()
    }
}

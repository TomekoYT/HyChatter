package tomeko.hychatter.config

import org.polyfrost.compose.render.PolyColor
import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.*
import org.polyfrost.oneconfig.api.ui.v1.keybind.KeybindHelper
import tomeko.hychatter.commands.SendCoordsCommand
//? if fabric
//import tomeko.hychatter.automatic.HypixelCommands
import tomeko.hychatter.notifiers.RequestPopups
import tomeko.hychatter.utils.Constants

object HyChatterConfig : Config(
    "${Constants.MOD_ID}.json",
    Constants.MOD_ICON,
    Constants.MOD_NAME,
    Category.HYPIXEL
) {
    val DEPENDENCIES: List<Pair<String, List<String>>> = listOf(
        "chatSwapper" to listOf(
            "chatSwapperReturnChannel",
            "chattingIntegration",
            "hideAllChatMessage"
        ),
        "coordsWaypointsEnabled" to listOf(
            "coordsWaypointsBoxColor",
            "coordsWaypointsBeamColor",
            "coordsWaypointsRenderOwner",
            "coordsWaypointsOwnerColor",
            "coordsWaypointsRenderText",
            "coordsWaypointsTextColor",
            "coordsWaypointsRenderDistance",
            "coordsWaypointsDistanceTextColor",
            "coordsWaypointsTime"
        )
    )

    fun register() {
        preload()
        for ([condition, dependencies] in DEPENDENCIES) {
            for (dependency in dependencies) {
                addDependency(dependency, condition)
            }
        }
        //? if fabric
        //for (option in listOf("enabled", "autocompletePlayerNames")) addCallback(option) { HypixelCommands.refresh() }
    }

    @MasterToggle
    var enabled: Boolean = true

    private const val CATEGORY_AUTOMATIC = "Automatic"

    private const val SUBCATEGORY_AUTOGG = "Auto GG"

    @Switch(
        title =
            "Auto GG",
        description = "Send a \"gg\" message at the end of a game.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGG = true

    @Switch(
        title =
            "Auto GG Second Message",
        description = "Send a secondary message that will be sent after the first GG message.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGSendSecondMessage = false

    @Switch(
        title =
            "Random Auto GG Casing",
        description = "Randomize letter casing for auto GG messages.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGRandomCase = false

    @Switch(
        title =
            "Casual Auto GG",
        description = "Send a \"gg\" message at the end of minigames/events that don't give out Karma, such as SkyBlock and The Pit events.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var casualAutoGG = false

    @Text(
        title =
            "Auto GG First Message",
        description = "Choose what message is said on game completion.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGMessage = "gg"

    @Slider(
        title =
            "Auto GG First Message Delay (seconds)",
        description = "How long to wait after the game ends before saying the first message.",
        min = 0f, max = 5f,
        step = 1f,
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGFirstMsgDelay = 1f

    @Text(
        title =
            "Auto GG Second Message",
        description = "Choose the secondary message that will be sent.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGSecondMessage = "Have a good day!"

    @Slider(
        title =
            "Auto GG Second Message Delay (seconds)",
        description = "How long to wait after the game ends before saying the second message.",
        min = 0f, max = 5f,
        step = 1f,
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var autoGGSecondMsgDelay = 1f

    @Switch(
        title =
            "Anti GG",
        description = "Remove GG messages from chat.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGG
    )
    var antiGG = false


    private const val SUBCATEGORY_AUTOGL = "Auto GL"

    @Switch(
        title =
            "Auto GL",
        description = "Send a message 5 seconds before a Hypixel game starts.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGL
    )
    var autoGL = false

    @Text(
        title =
            "Auto GL Message",
        description = "Choose what message is said.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGL
    )
    var autoGLMessage = "glhf"

    @Switch(
        title =
            "Anti GL",
        description = "Remove all GL messages from chat.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOGL
    )
    var antiGL = false


    private const val SUBCATEGORY_AUTOWB = "Auto WB"

    @Switch(
        title =
            "Auto Welcome Back",
        description = "Says a configurable message to your friends/guild when they join.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWB = false

    @Checkbox(
        title =
            "Guild Auto Welcome Back",
        description = "Send messages in guild chat when a guild member joins.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var guildAutoWB = true

    @Checkbox(
        title =
            "Friend Auto Welcome Back",
        description = "Messages your friends when they join.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var friendsAutoWB = true

    @Slider(
        title =
            "Auto Welcome Back Delay (seconds)",
        description = "How long to wait after a friend/guild member joins before saying the message.",
        min = 2f, max = 10f,
        step = 1f,
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBCooldown = 2f

    @Text(
        title =
            "Auto Welcome Back Message",
        description = "Choose what message is said when a friend/guild member joins. \"%player%\" will be replaced with the player's name.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage1 = "Welcome Back!"

    @Dropdown(
        title =
            "Auto Welcome Back Reply Mode",
        description = "Choose how Auto Welcome Back responds when a friend or guild member joins.",
        options = [
            "Message",
            "Random Message",
            "/boop",
            "/boo"
        ],
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMode = 0

    @Text(
        title =
            "First Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage2 = "Welcome back... General %player%"

    @Text(
        title =
            "Second Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage3 = "WB!"

    @Text(
        title =
            "Third Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage4 = "Greetings! %player%"

    @Text(
        title =
            "Fourth Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage5 = "Thanks for coming back to hell >:)"

    @Text(
        title =
            "Fifth Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage6 = "Its nice having you here today %player%"

    @Text(
        title =
            "Sixth Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage7 = "Yooooooooo Mr. %player%"

    @Text(
        title =
            "Seventh Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage8 = "Welcome back Padawan %player%"

    @Text(
        title =
            "Eighth Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage9 = "Welcome Back! <3"

    @Text(
        title =
            "Ninth Random Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_AUTOWB
    )
    var autoWBMessage10 = "Thanks for coming to my TED talk."

    val wbMessages: List<String>
        get() = listOf(
            autoWBMessage1, autoWBMessage2, autoWBMessage3, autoWBMessage4, autoWBMessage5,
            autoWBMessage6, autoWBMessage7, autoWBMessage8, autoWBMessage9, autoWBMessage10
        )


    private const val SUBCATEGORY_SOCIAL = "Social"

    @Switch(
        title =
            "Auto Friend",
        description = "Automatically accept friend requests.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var autoFriend = false

    @Switch(
        title =
            "Auto Party Warp Confirm",
        description = "Automatically confirms party warps.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var autoPartyWarpConfirm = false

    @Switch(
        title =
            "Auto Reply When AFK",
        description = "Automatically sends a reply to anyone who PMs you when you are AFK in Limbo.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var autoReplyAfk = false

    @Switch(
        title =
            "Party Chat Swapper",
        description = "Automatically change to and out of a party channel when joining/leaving a party.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var chatSwapper = false

    @Dropdown(
        title =
            "Chat Swapper Channel",
        description = "The channel to return to when leaving a party.",
        options = [
            "ALL",
            "GUILD",
            "OFFICER"
        ],
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var chatSwapperReturnChannel = 0

    @Switch(
        title =
            "Swap Chatting Tab With Chat Swapper",
        description = "Automatically switch your Chatting chat tab when chat swapper swaps your chat channel.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var chattingIntegration = false

    @Checkbox(
        title =
            "Remove All Chat Message",
        description = "Hide the \"You are now in the ALL channel\" message when auto-switching.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var hideAllChatMessage = false

    @Switch(
        title =
            "Notify When Kicked From Game",
        description = "Notify in party chat when you are kicked from the game due to a connection issue.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var notifyWhenKick = false

    @Switch(
        title =
            "Put Notify Message In Capital Letters",
        description = "Put the message in capital letters instead of proper formatting.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var notifyWhenKickInCaps = false

    @Switch(
        title =
            "Broadcast Achievements",
        description = "Announce in Guild chat when you get an achievement.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var broadcastAchievements = false

    @Switch(
        title =
            "Broadcast Level Up",
        description = "Announce in Guild chat when you level up.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var broadcastLevelUp = false

    @Switch(
        title =
            "Guild Welcome Message",
        description = "Send a friendly welcome message when a player joins your guild.\nExample: Welcome to the guild Steve!",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage = false

    @Slider(
        title =
            "Guild Welcome Message Delay (seconds)",
        description = "How long to wait before sending the welcome message.",
        min = 2f, max = 10f,
        step = 1f,
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeCooldown = 2f

    @Text(
        title =
            "Guild Welcome Message Text",
        description = "Choose what message is sent when someone joins your guild. \"%player%\" will be replaced with the player's name.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessageText = "Welcome to the guild %player%!"

    @Switch(
        title =
            "Random Guild Welcome Messages",
        description = "Send a random message when someone joins your guild.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var randomGuildWelcomeMessage = false

    @Text(
        title =
            "First Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage1 = "Welcome to the guild %player%!"

    @Text(
        title =
            "Second Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage2 = "Welcome aboard %player%!"

    @Text(
        title =
            "Third Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage3 = "Greetings, %player%!"

    @Text(
        title =
            "Fourth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage4 = "Glad to have you here %player%!"

    @Text(
        title =
            "Fifth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage5 = "Welcome to the family %player%!"

    @Text(
        title =
            "Sixth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage6 = "Hey %player%, welcome!"

    @Text(
        title =
            "Seventh Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage7 = "Nice to have you with us %player%!"

    @Text(
        title =
            "Eighth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage8 = "Welcome, %player%!"

    @Text(
        title =
            "Ninth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage9 = "Enjoy your stay %player%!"

    @Text(
        title =
            "Tenth Random Guild Welcome Message",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var guildWelcomeMessage10 = "Welcome to the guild <3 %player%!"

    val guildWelcomeMessages: List<String>
        get() = listOf(
            guildWelcomeMessage1,
            guildWelcomeMessage2,
            guildWelcomeMessage3,
            guildWelcomeMessage4,
            guildWelcomeMessage5,
            guildWelcomeMessage6,
            guildWelcomeMessage7,
            guildWelcomeMessage8,
            guildWelcomeMessage9,
            guildWelcomeMessage10
        )

    @Switch(
        title =
            "Thank Watchdog",
        description = "Compliment Watchdog when someone is banned, or a Watchdog announcement is sent.\nExample: Thanks Watchdog!",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var thankWatchdog = false

    @Switch(
        title =
            "Auto-Complete Hypixel Commands",
        description = "Allows tab completion of Hypixel commands, including subcommands, player names and /play games.\nGuild members are fetched from api.sk1er.club using your UUID. Use /delname to forget a name.",
        category = CATEGORY_AUTOMATIC, subcategory = SUBCATEGORY_SOCIAL
    )
    var autocompletePlayerNames = true


    private const val CATEGORY_WAYPOINTS = "Waypoints"

    private const val SUBCATEGORY_FARM_HUNT = "Farm Hunt"

    @Switch(
        title =
            "Dangerous Taunt Waypoint",
        description = "Show waypoint on dangerous taunt message in Farm Hunt",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_FARM_HUNT
    )
    var dangerousTauntWaypointEnabled = true


    private const val SUBCATEGORY_SENDCOORDS_COMMAND = "/sendcoords Command"

    @Dropdown(
        title =
            "Default Mode",
        description = "Set default /sendcoords command mode",
        options = [
            "Current",
            "All",
            "Party",
            "Guild"
        ],
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_SENDCOORDS_COMMAND
    )
    var sendcoordsMode = 2

    @Keybind(title = "Accept Request", category = CATEGORY_WAYPOINTS, subcategory = SUBCATEGORY_SENDCOORDS_COMMAND)
    var sendcoordsKey = KeybindHelper.builder().key(0).action(Runnable { SendCoordsCommand.sendCoords("") }).register()


    private const val SUBCATEGORY_COORDS_WAYPOINTS = "Coords Waypoints"

    @Switch(
        title =
            "Coords Waypoints",
        description = "Show waypoint on coords from chat",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsEnabled = true
        get() = enabled && field

    @Color(
        title =
            "Box Color",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsBoxColor = PolyColor(0xFFFFFFFF.toInt())

    @Color(
        title =
            "Box Color",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsBeamColor = PolyColor(0xC0FFFFFF.toInt())

    @Switch(
        title =
            "Show Sender",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsRenderOwner = true

    @Color(
        title =
            "Owner Color",
        alpha = false,
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsOwnerColor = PolyColor(0xFFFFFFFF.toInt())

    @Switch(
        title =
            "Show Label",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsRenderText = true

    @Color(
        title =
            "Text Color",
        alpha = false,
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsTextColor = PolyColor(0xFFFFFFFF.toInt())

    @Switch(
        title =
            "Show Distance",
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsRenderDistance = true

    @Color(
        title =
            "Distance Text Color",
        alpha = false,
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsDistanceTextColor = PolyColor(0xFFFFFF00.toInt())

    @Slider(
        title =
            "Waypoint Time (seconds)",
        min = 0f,
        max = 120f,
        step = 1f,
        category = CATEGORY_WAYPOINTS,
        subcategory = SUBCATEGORY_COORDS_WAYPOINTS
    )
    var coordsWaypointsTime = 60


    private const val CATEGORY_COOLDOWN = "Cooldown"

    @Switch(
        title =
            "Chat Cooldown Timer",
        description = "If you have no rank, show how long until you can chat again.\nExample: Your freedom of speech is on cooldown. Please wait 3 more seconds.",
        category = CATEGORY_COOLDOWN
    )
    var preventNonCooldown = false

    @Switch(
        title =
            "Shout Cooldown",
        description = "Show the amount of time remaining until /shout can be reused.\nExample: Shout command is on cooldown. Please wait 30 more seconds.",
        category = CATEGORY_COOLDOWN
    )
    var preventShoutingOnCooldown = true


    private const val CATEGORY_RESTYLERS = "Restylers"

    @Switch(
        title =
            "White Private Messages",
        description = "Color private messages white instead of gray on Hypixel",
        category = CATEGORY_RESTYLERS
    )
    var whitePrivateMessagesEnabled = true

    @Switch(
        title =
            "White No Rank Messages",
        description = "Color messages from players with no rank white instead of gray on Hypixel",
        category = CATEGORY_RESTYLERS
    )
    var whiteNoRankMessagesEnabled = true

    @Switch(
        title =
            "MVP++ Emojis",
        description = "Replace emojis like <3 with ❤ on Hypixel",
        category = CATEGORY_RESTYLERS
    )
    var mvpEmojisEnabled = true

    @Switch(
        title =
            "Game Status Restyle",
        description = "Replace common game status messages with a new style.\nExamples:\n+ Steve (1/12)\n- Steve\n⁎ Game starts in 5 seconds.",
        category = CATEGORY_RESTYLERS
    )
    var gameStatusRestyle = true

    @Switch(
        title =
            "Player Count Before Player Name",
        description = "Put the player count before the player name in game join/leave messages.\nExample: + (1/12) Steve",
        category = CATEGORY_RESTYLERS
    )
    var playerCountBeforePlayerName = true

    @Switch(
        title =
            "Player Count on Player Leave",
        description = "Include the player count when players leave.\nExample: - Steve (1/12)",
        category = CATEGORY_RESTYLERS
    )
    var playerCountOnPlayerLeave = true

    @Switch(
        title =
            "Player Count Padding",
        description = "Place zeros at the beginning of the player count to align with the max player count.\nExample: + Steve (001/100)",
        category = CATEGORY_RESTYLERS
    )
    var padPlayerCount = false

    @Switch(
        title =
            "Trim Line Separators",
        description = "Prevent separators from overflowing onto the next chat line.",
        category = CATEGORY_RESTYLERS
    )
    var lineBreakerTrim = true

    @Switch(
        title =
            "Clean Line Separators",
        description = "Change all line separator to become smoother.",
        category = CATEGORY_RESTYLERS
    )
    var cleanLineSeparator = true

    @Switch(
        title =
            "Colored Friend/Guild Statuses",
        description = "Colors the join/leave status of friends and guild members.",
        category = CATEGORY_RESTYLERS
    )
    var coloredStatuses = true

    @Switch(
        title =
            "Compact Game Start Announcements",
        description = "Compacts game start/counting announcements.\nExample: The game starts in 20 seconds!",
        category = CATEGORY_RESTYLERS
    )
    var compactGameStartAnnouncements = true

    @Switch(
        title =
            "Short Channel Names",
        description = "Abbreviate chat channel names.\nExample: Guild -> G, Party -> P, Friend -> F",
        category = CATEGORY_RESTYLERS
    )
    var shortChannelNames = false

    @Switch(
        title =
            "Short Private Message Channel Names",
        description = "Abbreviate private message channel names.\nExample: To and From -> PM",
        category = CATEGORY_RESTYLERS
    )
    var shortPMChannelNames = false


    private const val CATEGORY_HIDERS = "Hiders"

    @Switch(
        title =
            "Remove Guild MOTD",
        description = "Remove guild message of the day from the chat.",
        category = CATEGORY_HIDERS
    )
    var hideGuildMOTDEnabled = false

    @Switch(
        title =
            "Remove Karma Messages",
        description = "Remove Karma messages from the chat.",
        category = CATEGORY_HIDERS
    )
    var hideKarmaMessages = false

    @Switch(
        title =
            "Remove Lobby Join Messages",
        description = "Remove lobby join messages from chat.\nExample: [MVP+] Steve joined the lobby!",
        category = CATEGORY_HIDERS
    )
    var removeLobbyJoin = false

    @Switch(
        title =
            "Remove Ticket Machine Rewards",
        description = "Remove ticket machine messages from chat and only show your own.\nExample: Steve has found a COMMON Figurine",
        category = CATEGORY_HIDERS
    )
    var removeTicketMachineAnnouncements = false

    @Switch(
        title =
            "Remove Soul Well Announcements",
        description = "Remove soul well announcements from chat.\nExample: [MVP+] Steve has found a Bulldozer Perk I (Insane) in the Soul Well!",
        category = CATEGORY_HIDERS
    )
    var removeSoulWellAnnouncements = false

    @Switch(
        title =
            "Remove Game Announcements",
        description = "Remove game announcements from chat.\nExample: A Mega Skywars game is available to join! CLICK HERE to join!",
        category = CATEGORY_HIDERS
    )
    var removeGameAnnouncements = false

    @Switch(
        title =
            "Remove Hype Limit Reminder",
        description = "Remove Hype limit reminders from chat.\nExample: You have reached your Hype limit...",
        category = CATEGORY_HIDERS
    )
    var removeHypeLimitReminder = false

    @Switch(
        title =
            "Player AdBlocker",
        description = "Remove spam messages from players, usually advertising something or begging for ranks.",
        category = CATEGORY_HIDERS
    )
    var removePlayerAds = false

    @Switch(
        title =
            "Remove BedWars Advertisements",
        description = "Remove player messages asking to join BedWars parties.\nExample: [MVP+] Steve: Join BedWars 2/4 party!",
        category = CATEGORY_HIDERS
    )
    var removePlayerBedwarsAds = false

    @Switch(
        title =
            "Remove Friend/Guild Statuses",
        description = "Remove join/quit messages from friend/guild members.\nExample: Friend > Steve joined.",
        category = CATEGORY_HIDERS
    )
    var removeConnectionStatus = false

    @Switch(
        title =
            "Remove Server Connected Messages",
        description = "Remove messages informing you of the lobby name you've just joined, or what lobby you're being sent to.\nExample: You are currently connected to server mini104H.",
        category = CATEGORY_HIDERS
    )
    var removedServerConnectedMsgs = false

    @Switch(
        title =
            "Remove Game Tips Messages",
        description = "Remove tips about the game you are playing.\nExample: Teaming is not allowed on Solo mode!",
        category = CATEGORY_HIDERS
    )
    var removeGameTips = false

    @Switch(
        title =
            "Remove Auto Activated Quest Messages",
        description = "Remove automatically activated quest messages.\nExample: Automatically activated: Daily Quest: Duels Winner",
        category = CATEGORY_HIDERS
    )
    var removeAutoQuests = false

    @Switch(
        title =
            "Remove Stats Messages",
        description = "Remove the \"view your stats\" messages.\nExample: Click to view the stats of your SkyWars game!",
        category = CATEGORY_HIDERS
    )
    var removeViewStats = false

    @Switch(
        title =
            "Remove Curse of Spam Messages",
        description = "Hides the constant spam of Kali's curse of spam.\nExample: KALI HAS STRIKEN YOU WITH THE CURSE OF SPAM",
        category = CATEGORY_HIDERS
    )
    var removeCurseOfSpam = false

    @Switch(
        title =
            "Remove Bridge Self Goal Death Messages",
        description = "Hides the death message when you jump into your own goal in Bridge.\nExample: You just jumped through your own goal, enjoy the void death! :)",
        category = CATEGORY_HIDERS
    )
    var removeBridgeOwnGoalDeathMsg = false

    @Switch(
        title =
            "Remove Duels No Stats Change Messages",
        description = "Hides the message explaining that your stats did not change for dueling through /duel or within in a party.\nExamples:\nYour stats did not change because you /duel'ed your opponent!\nYour stats did not change because you dueled someone in your party!\nNo stats will be affected in this round!",
        category = CATEGORY_HIDERS
    )
    var removeDuelsNoStatsChange = false

    @Switch(
        title =
            "Remove Block Trail Disabled Messages",
        description = "Hides the message explaining that your duel's block trail cosmetic was disabled in specific gamemodes.\nExample: Your block trail aura is disabled in this mode!",
        category = CATEGORY_HIDERS
    )
    var removeDuelsBlockTrailDisabled = false

    //? if fabric {
    /*@Switch(
        title = "Remove SkyBlock Welcome Messages",
        description = "Removes \"Welcome to Hypixel SkyBlock!\" messages from chat.",
        category = CATEGORY_HIDERS
    )
    var removeSkyblockWelcome = false
    *///?}

    @Switch(
        title =
            "Remove Gift Messages",
        description = "Removes \"They have gifted x ranks so far!\" messages from chat.",
        category = CATEGORY_HIDERS
    )
    var removeGiftedRanksAmount = false

    @Switch(
        title =
            "Remove Seasonal Simulator Collection Messages",
        description = "Removes personal and global collected messages from chat for the Easter, Christmas, and Halloween variants.\nExamples:\nYou found a gift! (5 total)\n[MVP+] Steve has reached 20 gifts!",
        category = CATEGORY_HIDERS
    )
    var removeSimulatorCollectedMsgs = false

    @Switch(
        title =
            "Remove Earned Coins and Experience Messages",
        description = "Removes the earned coins and experience messages from chat.\nExamples:\n+25 Bed Wars Experience\n+10 coins!\nYou earned 500 GEXP from playing SkyBlock!",
        category = CATEGORY_HIDERS
    )
    var removeEarnedCoinsAndExp = false

    @Switch(
        title =
            "Remove Replay Messages",
        description = "Removes replay messages from chat.\nExample: This game has been recorded. Click here to watch the Replay!",
        category = CATEGORY_HIDERS
    )
    var removeReplayMessage = false

    @Switch(
        title =
            "Remove Tip Messages",
        description = "Removes tip messages from chat.\nExample: You tipped 5 players in 10 different games!",
        category = CATEGORY_HIDERS
    )
    var removeTipMessages = false

    @Switch(
        title =
            "Remove Online Status Messages",
        description = "Removes the online status messages from chat.\nExample: REMINDER: Your Online Status is currently set to Appear Offline",
        category = CATEGORY_HIDERS
    )
    var removeOnlineStatus = false

    @Switch(
        title =
            "Remove Main Lobby Fishing Announcements",
        description = "Removes Main Lobby Fishing announcements from chat when a player catches a special fish.\nExample: [MVP+] Steve caught Nemo! Maybe he's lost again?",
        category = CATEGORY_HIDERS
    )
    var removeLobbyFishingMsgs = false

    @Switch(
        title =
            "Remove Hot Potato Messages",
        description = "Removes Hot Potato messages from chat.\nExample: Steve burnt to a crisp due to a hot potato!",
        category = CATEGORY_HIDERS
    )
    var removeHotPotato = false

    @Switch(
        title =
            "Remove Discord Safety Warning Messages",
        description = "Removes \"Please be mindful of Discord links in chat as they may pose a security risk\"",
        category = CATEGORY_HIDERS
    )
    var removeDiscordSafetyWarning = false


    private const val CATEGORY_NOTIFIERS = "Notifiers"

    private const val SUBCATEGORY_POPUP_KEYBINDS = "Popup Keybinds"

    private const val SUBCATEGORY_POPUP_TYPES = "Popup Request Types"

    @Keybind(title = "Accept Request", category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_KEYBINDS)
    var popupAcceptKey = KeybindHelper.builder().key(0).action(Runnable { RequestPopups.answer(true) }).register()

    @Keybind(title = "Deny Request", category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_KEYBINDS)
    var popupDenyKey = KeybindHelper.builder().key(0).action(Runnable { RequestPopups.answer(false) }).register()

    @Switch(
        title =
            "Ping On Request",
        description = "Play a ding when someone sends you a request.",
        category = CATEGORY_NOTIFIERS
    )
    var popupPing = true

    @Slider(
        title =
            "Popup Duration (seconds)",
        description = "How long a popup stays on screen before it expires.",
        min = 3f, max = 60f,
        step = 1f,
        category = CATEGORY_NOTIFIERS
    )
    var popupDuration = 10

    @Switch(
        title =
            "Friend Requests",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupFriendRequests = true

    @Switch(
        title =
            "Party Invites",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupPartyInvites = true

    @Switch(
        title =
            "Guild Invites",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupGuildInvites = true

    @Switch(
        title =
            "Guild Party Invites",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupGuildPartyInvites = true

    @Switch(
        title =
            "Duel Requests",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupDuelRequests = true

    @Switch(
        title =
            "SkyBlock Trade Requests",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_POPUP_TYPES
    )
    var popupSkyblockTrades = true

    private const val SUBCATEGORY_SOCIAL_PINGS = "Social Pings"

    @Switch(
        title = "Alert on 'inc' in Chat",
        description = "Play a sound when someone types 'inc' in chat.",
        category = CATEGORY_NOTIFIERS,
        subcategory = SUBCATEGORY_SOCIAL_PINGS
    )
    var incDing = false

    @Switch(
        title =
            "Limbo PM Ding",
        description = "While in Limbo, play the ding sound if you get a PM. Currently, Hypixel's option does not work in Limbo.",
        category = CATEGORY_NOTIFIERS, subcategory = SUBCATEGORY_SOCIAL_PINGS
    )
    var limboDing = true


    private const val CATEGORY_DEBUG = "Debug"

    @Info(
        title =
            "Probably should stay disabled",
        category = CATEGORY_DEBUG
    )
    var debugModeInfo: Nothing? = null

    @Switch(
        title =
            "Debug Mode",
        category = CATEGORY_DEBUG
    )
    var debugModeEnabled = false
        get() = enabled && field
}

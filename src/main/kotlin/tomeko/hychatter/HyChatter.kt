package tomeko.hychatter

//? if ornithe {
import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
/*import net.fabricmc.api.ClientModInitializer
*///?}
import tomeko.hychatter.automatic.*
import tomeko.hychatter.commands.*
import tomeko.hychatter.config.*
import tomeko.hychatter.cooldown.*
import tomeko.hychatter.location.HypixelPackets
import tomeko.hychatter.notifiers.*
import tomeko.hychatter.restylers.*
import tomeko.hychatter.utils.*
import tomeko.hychatter.waypoints.*

class HyChatter
//? if ornithe
    : ModInitializer
//? elif fabric
//: ClientModInitializer
{
    override
    fun
    //? if ornithe
            init(
        //? else
        //onInitializeClient(
    ) {
        Debug.forceLog("Initializing...")

        AutoGG.register()
        AutoFriend.register()
        AutoGL.register()
        AutoAfkReply.register()
        AutoChatSwapper.register()
        AutoPartyWarn.register()
        AutoPartyWarpConfirm.register()
        AutoTip.register()
        AutoWB.register()
        BroadcastAchievement.register()
        BroadcastLevelUp.register()
        GuildWelcomer.register()
        ThankWatchdog.register()

        HyChatterCommand.register()
        DelNameCommand.register()
        PlayGames.register()
        SendCoordsCommand.register()

        HyChatterConfig.register()
        LanguageData.register()

        NonCooldownBlocker.register()
        ShoutBlocker.register()

        IncPing.register()
        LimboPmDing.register()
        RequestPopups.register()

        ColoredPlayerConnectionStatus.register()
        GameStartCompactor.register()
        GameStatusRestyler.register()
        MVPEmoji.register()
        ShortChannelNames.register()
        ShortPMChannelNames.register()
        WhiteChatMessages.register()

        HypixelPackets.register()
        NameAutocomplete.register()

        CoordsWaypoints.register()
        DangerousTauntWaypoint.register()
        WaypointRenderer.register()

        Debug.forceLog("Initialized!")
    }
}
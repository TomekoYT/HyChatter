package tomeko.hychatter

//? if ornithe {
import net.ornithemc.osl.entrypoints.api.ModInitializer
//?} else {
/*import net.fabricmc.api.ClientModInitializer
*///?}
import tomeko.hychatter.automatic.*
import tomeko.hychatter.hiders.*
import tomeko.hychatter.commands.*
import tomeko.hychatter.config.*
import tomeko.hychatter.cooldown.*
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

        AntiGG.register()
        AntiGL.register()
        AutoGG.register()
        AutoFriend.register()
        AutoGL.register()
        AutoAfkReply.register()
        AutoChatSwapper.register()
        AutoPartyWarn.register()
        AutoPartyWarpConfirm.register()
        AutoWB.register()
        BroadcastAchievement.register()
        BroadcastLevelUp.register()
        GuildWelcomer.register()
        SilentRemoval.register()
        ThankWatchdog.register()

        HyChatterCommand.register()
        DelNameCommand.register()
        PlayGames.register()
        SendCoordsCommand.register()

        HyChatterConfig.register()
        LanguageData.register()

        NonCooldownBlocker.register()
        ShoutBlocker.register()

        AdBlocker.register()
        BedwarsAdvertisementsRemover.register()
        BridgeOwnGoalDeathRemover.register()
        ConnectionStatusRemover.register()
        CurseOfSpamRemover.register()
        DiscordSafetyWarningRemover.register()
        DuelsBlockTrail.register()
        DuelsNoStatsChange.register()
        EarnedCoinsAndExpRemover.register()
        GameAnnouncementsRemover.register()
        GameTipsRemover.register()
        GiftBlocker.register()
        HideGuildMOTD.register()
        HotPotatoRemover.register()
        HypeLimitReminderRemover.register()
        KarmaRemover.register()
        LobbyFishingAnnouncementRemover.register()
        LobbyJoinRemover.register()
        OnlineStatusRemover.register()
        QuestBlocker.register()
        ReplayRecordedRemover.register()
        SeasonalCollectedRemover.register()
        ServerConnectedMessage.register()
        //? if fabric
        //SkyblockWelcomeRemover.register()
        SoulWellAnnouncerRemover.register()
        StatsMessageRemover.register()
        TicketMachineRemover.register()
        TipMessageRemover.register()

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
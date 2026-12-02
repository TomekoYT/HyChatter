package tomeko.hychatter.utils

import net.hypixel.modapi.HypixelModAPI
import net.hypixel.modapi.packet.impl.clientbound.ClientboundHelloPacket
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket
//? if !forge
import tomeko.hychatter.config.HyChatterConfig
//? if 1.8.9 {
import tomeko.hychatter.event.ClientPlayConnectionEvents
//?} else {
/*import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
*///?}

object HypixelPackets {
    var onHypixel = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set

    var currentServerName: String? = null
        private set

    var inLobby = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inLimbo = false
        private set

    var inSkyblock = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inBedwars = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inSkywars = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inDuels = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inMurderMystery = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inArcade = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inUHC = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set

    var inTheBridge = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set
    var inFarmHunt = false
        //? if !forge
        get() = HyChatterConfig.enabled && field
        private set

    fun register() {
        HypixelModAPI.getInstance().createHandler(ClientboundHelloPacket::class.java, { onHypixel = true })
        ClientPlayConnectionEvents.DISCONNECT.register { _, _ -> disableHypixel() }
        HypixelModAPI.getInstance().createHandler(ClientboundLocationPacket::class.java, ::onLocationPacket)
        HypixelModAPI.getInstance().subscribeToEventPacket(ClientboundLocationPacket::class.java)
    }

    private fun disableHypixel() {
        onHypixel = false
        inLimbo = false
        disableAll()
    }

    private fun onLocationPacket(packet: ClientboundLocationPacket) {
        Debug.log("onHypixel: $onHypixel")

        inLimbo = packet.serverName == "limbo"

        if (!packet.serverType.isPresent) {
            disableAll()
            return
        }

        currentServerName = packet.serverName

        val serverTypeName = packet.serverType.get().name
        Debug.log("serverTypeName: $serverTypeName <")

        inLobby = packet.lobbyName.isPresent

        inSkyblock = serverTypeName == "SkyBlock"
        inBedwars = serverTypeName == "Bed Wars"
        inSkywars = serverTypeName == "SkyWars"
        inDuels = serverTypeName == "Duels"
        inArcade = serverTypeName == "Arcade"
        inMurderMystery = serverTypeName == "Murder Mystery"
        inUHC = serverTypeName == "UHC Champions"

        if (!packet.mode.isPresent) {
            disableModes()
            return
        }

        val modeName = packet.mode.get()
        Debug.log("modeName: $modeName <")

        inTheBridge = inDuels && modeName.startsWith("DUELS_BRIDGE_")
        inFarmHunt = inArcade && modeName == "FARM_HUNT"
    }

    private fun disableAll() {
        currentServerName = null
        inLobby = false
        disableServerTypes()
        disableModes()
    }

    private fun disableServerTypes() {
        inSkyblock = false
        inBedwars = false
        inSkywars = false
        inDuels = false
        inMurderMystery = false
        inArcade = false
        inUHC = false
    }

    private fun disableModes() {
        inTheBridge = false
        inFarmHunt = false
    }
}
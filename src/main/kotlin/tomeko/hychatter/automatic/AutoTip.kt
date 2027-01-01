package tomeko.hychatter.automatic

//? if fabric
//import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.minecraft.client.Minecraft
import tomeko.hychatter.config.HyChatterConfig
//? if 1.8.9
import tomeko.hychatter.event.ClientTickEvents
import tomeko.hychatter.location.HypixelPackets

object AutoTip {
    private val tickInterval
        get() = HyChatterConfig.autoTipInterval * 60 * 20

    private var tickCounter = 0

    fun register() {
        ClientTickEvents.END_CLIENT_TICK.register(::onTick)
    }

    private fun onTick(mc: Minecraft) {
        if (tickCounter > 0) {
            tickCounter--
            return
        }

        if (!HyChatterConfig.autoTip || !HypixelPackets.onHypixel) return

        //? if 1.8.9
        mc.thePlayer?.sendChatMessage("/tip all") ?: return
        //? else
        //mc.player?.connection?.sendCommand("tip all") ?: return

        tickCounter = tickInterval
    }
}
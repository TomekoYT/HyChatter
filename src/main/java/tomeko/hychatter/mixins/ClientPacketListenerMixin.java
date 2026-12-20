package tomeko.hychatter.mixins;

//? if fabric {
/*import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hychatter.automatic.HypixelCommands;

@Mixin(ClientPacketListener.class)
abstract class ClientPacketListenerMixin {
    @Shadow private CommandDispatcher<ClientSuggestionProvider> commands;

    @Inject(method = "handleCommands", at = @At("TAIL"))
    private void hychatter$replaceHypixelCommands(ClientboundCommandsPacket packet, CallbackInfo ci) {
        this.commands = HypixelCommands.INSTANCE.patch(this.commands);
    }
}
*///?}

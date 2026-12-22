package tomeko.hychatter.mixins;

//? if fabric {
/*import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientPacketListener;
//? if >=26.4
//import net.minecraft.commands.suggestions.SuggestionContext;
//? else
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
    //? if <=26.3
    @Shadow private CommandDispatcher<ClientSuggestionProvider> commands;

    @Inject(method = "handleCommands", at = @At("TAIL"))
    private void hychatter$replaceHypixelCommands(ClientboundCommandsPacket packet, CallbackInfo ci) {
        //? if >=26.4 {
        /^if ((Object) this instanceof ClientPacketListener listener) {
            CommandBoxAccessor<SuggestionContext> box = (CommandBoxAccessor<SuggestionContext>) (Object) listener.commandSuggestions();
            box.hychatter$setDispatcher(HypixelCommands.INSTANCE.patch(box.hychatter$getDispatcher()));
        }
        ^///?} else {
        this.commands = HypixelCommands.INSTANCE.patch(this.commands);
        //?}
    }
}
*///?}

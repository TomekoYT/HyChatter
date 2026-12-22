package tomeko.hychatter.mixins;

//? if 1.8.9 {
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiTextField;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tomeko.hychatter.automatic.HypixelCommands;

import java.util.List;

@Mixin(GuiChat.class)
abstract class GuiChatMixin {
    @Shadow private boolean waitingOnAutocomplete;
    @Shadow protected GuiTextField inputField;

    @Shadow public abstract void onAutocompleteResponse(String[] completions);

    @Inject(
            method = "autocompletePlayerNames",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiChat;sendAutocompleteRequest(Ljava/lang/String;Ljava/lang/String;)V"),
            cancellable = true
    )
    private void hychatter$completeNames(CallbackInfo ci) {
        String textBeforeCursor = this.inputField.getText().substring(0, this.inputField.getCursorPosition());
        List<String> options = HypixelCommands.INSTANCE.complete(textBeforeCursor);
        if (options == null || options.isEmpty()) {
            return;
        }

        this.waitingOnAutocomplete = true;
        this.onAutocompleteResponse(options.toArray(new String[0]));
        ci.cancel();
    }
}
//?}

package tomeko.hychatter.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? if 1.8.9 {
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;
//?} else {
/*import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.util.FormattedCharSequence;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import tomeko.hychatter.restylers.CenteredTextFix;

import java.util.List;

//? if 1.8.9 {
@Mixin(GuiNewChat.class)
abstract class ChatComponentMixin {
    @WrapOperation(method = "setChatLine", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiUtilRenderComponents;splitText(Lnet/minecraft/util/IChatComponent;ILnet/minecraft/client/gui/FontRenderer;ZZ)Ljava/util/List;"))
    private List<IChatComponent> hychatter$processLines(IChatComponent message, int maxWidth, FontRenderer font, boolean keepSpaces, boolean forceColor, Operation<List<IChatComponent>> original) {
        IChatComponent centered = CenteredTextFix.INSTANCE.center(message, maxWidth);
        return CenteredTextFix.INSTANCE.process(original.call(centered, maxWidth, font, keepSpaces, forceColor));
    }

    @ModifyArg(method = "drawChat", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/FontRenderer;drawStringWithShadow(Ljava/lang/String;FFI)I"))
    private String hychatter$cleanLineSeparator(String text) {
        return CenteredTextFix.INSTANCE.clean(text);
    }
}
//?} else {
/*@Mixin(ChatComponent.class)
abstract class ChatComponentMixin {
    @WrapOperation(method = "addMessageToDisplayQueue", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/chat/GuiMessage;splitLines(Lnet/minecraft/client/gui/Font;I)Ljava/util/List;"))
    private List<FormattedCharSequence> hychatter$processLines(GuiMessage message, Font font, int maxWidth, Operation<List<FormattedCharSequence>> original) {
        List<FormattedCharSequence> lines = CenteredTextFix.INSTANCE.center(message.content(), maxWidth);
        if (lines == null) lines = original.call(message, font, maxWidth);
        return CenteredTextFix.INSTANCE.process(lines, maxWidth);
    }
}
*///?}
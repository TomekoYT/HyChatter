package tomeko.hychatter.mixins;

//? if >=26.4 {
/*import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBox;
import net.minecraft.commands.ParseContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CommandBox.class)
public interface CommandBoxAccessor<C extends ParseContext> {
    @Accessor("dispatcher")
    CommandDispatcher<C> hychatter$getDispatcher();

    @Mutable
    @Accessor("dispatcher")
    void hychatter$setDispatcher(CommandDispatcher<C> dispatcher);
}
*///?}
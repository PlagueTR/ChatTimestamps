package space.plague.plagueschattimestamps.mixin;

import space.plague.plagueschattimestamps.Timestamps;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public abstract class MixinChatComponent {

    @Inject(method = "<init>", at = @At("RETURN"))
    private void plagueschattimestamps$register(CallbackInfo ci) {
        Timestamps.setChat((ChatComponent) (Object) this);
    }

    @ModifyArg(
            method = {
                    "addMessage(Lnet/minecraft/network/chat/Component;IIZ)V",
                    "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;ILnet/minecraft/client/GuiMessageTag;Z)V"
            },
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/ComponentRenderUtils;wrapComponents(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/client/gui/Font;)Ljava/util/List;"),
            index = 0
    )
    private FormattedText plagueschattimestamps$decorate(FormattedText message) {
        if (message instanceof Component) {
            return Timestamps.decorate(message, (Component) message);
        }
        return message;
    }

}

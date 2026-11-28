package space.plague.plagueschattimestamps.mixin;

import space.plague.plagueschattimestamps.Timestamps;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.Component;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatComponent.class)
public abstract class MixinChatComponent {

    @ModifyVariable(method = "addMessageToDisplayQueue(Lnet/minecraft/client/multiplayer/chat/GuiMessage;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private GuiMessage plagueschattimestamps$decorate(GuiMessage message) {
        Component content = Timestamps.decorate(message, message.content());
        if (content == message.content()) {
            return message;
        }
        return new GuiMessage(message.addedTime(), content, message.signature(), message.source(), message.tag());
    }

}

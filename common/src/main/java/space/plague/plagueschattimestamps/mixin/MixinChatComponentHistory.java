package space.plague.plagueschattimestamps.mixin;

import space.plague.plagueschattimestamps.ChatHistory;
import space.plague.plagueschattimestamps.Timestamps;

import net.minecraft.client.gui.components.ChatComponent;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ChatComponent.class)
public abstract class MixinChatComponentHistory implements ChatHistory {

    @Shadow
    @Final
    private List<?> allMessages;

    @Override
    public int plagueschattimestamps$historySize() {
        return allMessages.size();
    }

    @Inject(method = "clearMessages", at = @At("RETURN"))
    private void plagueschattimestamps$clear(CallbackInfo ci) {
        if (allMessages.isEmpty()) {
            Timestamps.clearArrivalTimes();
        }
    }

}

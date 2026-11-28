package space.plague.plagueschattimestamps;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

final class HoverCompat {

    private HoverCompat() {
    }

    static HoverEvent withTimestamp(HoverEvent existing, String timestamp) {
        if (existing == null) {
            return new HoverEvent.ShowText(Component.nullToEmpty(timestamp));
        }
        if (existing instanceof HoverEvent.ShowText showText) {
            return new HoverEvent.ShowText(Component.nullToEmpty(timestamp + "§r\n").copy().append(showText.value()));
        }
        return null;
    }

}

package space.plague.plagueschattimestamps;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

final class HoverCompat {

    private HoverCompat() {
    }

    static HoverEvent withTimestamp(HoverEvent existing, String timestamp) {
        if (existing == null) {
            return new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.nullToEmpty(timestamp));
        }
        if (existing.getAction() == HoverEvent.Action.SHOW_TEXT) {
            Component value = existing.getValue(HoverEvent.Action.SHOW_TEXT);
            return new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.nullToEmpty(timestamp + "§r\n").copy().append(value));
        }
        return null;
    }

}

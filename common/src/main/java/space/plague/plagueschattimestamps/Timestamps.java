package space.plague.plagueschattimestamps;

import space.plague.plagueschattimestamps.config.ModConfig;

import com.google.common.collect.MapMaker;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;

public final class Timestamps {

    private static final ConcurrentMap<Object, Long> ARRIVAL_TIMES = new MapMaker().weakKeys().makeMap();
    private static final String DELETED_MARKER_KEY = "chat.deleted_marker";
    private static volatile WeakReference<ChatComponent> chat = new WeakReference<>(null);

    private Timestamps() {
    }

    public static void setChat(ChatComponent component) {
        chat = new WeakReference<>(component);
    }

    public static void refreshChat() {
        ChatComponent component = chat.get();
        if (component != null) {
            component.rescaleChat();
        }
    }

    public static Component decorate(Object message, Component content) {
        if (content == null || isDeletedMarker(content)) {
            return content;
        }

        Long arrival = ARRIVAL_TIMES.get(message);
        if (arrival == null) {
            arrival = System.currentTimeMillis();
            Long previous = ARRIVAL_TIMES.putIfAbsent(message, arrival);
            if (previous != null) {
                arrival = previous;
            }
        }

        ModConfig config = Main.getConfig();
        if (!config.isEnableMod()) {
            return content;
        }

        String timestamp = Main.getFormattedTimestamp(arrival);

        if (config.isEnableHover()) {
            Style style = content.getStyle();
            HoverEvent hover = HoverCompat.withTimestamp(style.getHoverEvent(), timestamp);
            if (hover != null) {
                return content.copy().setStyle(style.withHoverEvent(hover));
            }
        }

        return Component.nullToEmpty(timestamp + "§r").copy().append(content);
    }

    private static boolean isDeletedMarker(Component content) {
        return content.getSiblings().isEmpty() && String.valueOf(content).contains("'" + DELETED_MARKER_KEY + "'");
    }

}

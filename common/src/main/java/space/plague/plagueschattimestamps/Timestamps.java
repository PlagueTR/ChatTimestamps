package space.plague.plagueschattimestamps;

import space.plague.plagueschattimestamps.config.ModConfig;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Timestamps {

    private static final int DEFAULT_HISTORY_SIZE = 100;
    private static final int SPARE_ENTRIES = 64;
    private static final Map<MessageKey, Long> ARRIVAL_TIMES = new LinkedHashMap<>();
    private static final String DELETED_MARKER_KEY = "chat.deleted_marker";
    private static volatile WeakReference<ChatComponent> chat = new WeakReference<>(null);

    private Timestamps() {
    }

    public static void setChat(ChatComponent component) {
        chat = new WeakReference<>(component);
    }

    public static void clearArrivalTimes() {
        synchronized (ARRIVAL_TIMES) {
            ARRIVAL_TIMES.clear();
        }
    }

    public static int cachedArrivalTimes() {
        synchronized (ARRIVAL_TIMES) {
            return ARRIVAL_TIMES.size();
        }
    }

    private static int historySize() {
        Object component = chat.get();
        if (component instanceof ChatHistory) {
            return ((ChatHistory) component).plagueschattimestamps$historySize();
        }
        return DEFAULT_HISTORY_SIZE;
    }

    private static long arrivalTime(Object message) {
        MessageKey key = new MessageKey(message);
        synchronized (ARRIVAL_TIMES) {
            Long arrival = ARRIVAL_TIMES.get(key);
            if (arrival != null) {
                return arrival;
            }
            long now = System.currentTimeMillis();
            ARRIVAL_TIMES.put(key, now);
            long limit = (long) historySize() + SPARE_ENTRIES;
            Iterator<MessageKey> oldest = ARRIVAL_TIMES.keySet().iterator();
            while (ARRIVAL_TIMES.size() > limit && oldest.hasNext()) {
                oldest.next();
                oldest.remove();
            }
            return now;
        }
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

        long arrival = arrivalTime(message);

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

    private static final class MessageKey {

        private final Object message;

        private MessageKey(Object message) {
            this.message = message;
        }

        @Override
        public int hashCode() {
            return System.identityHashCode(message);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof MessageKey && ((MessageKey) other).message == message;
        }

    }

    private static boolean isDeletedMarker(Component content) {
        return content.getSiblings().isEmpty() && String.valueOf(content).contains("'" + DELETED_MARKER_KEY + "'");
    }

}

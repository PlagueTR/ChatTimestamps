package space.plague.plagueschattimestamps;

import space.plague.plagueschattimestamps.config.ModConfig;
import space.plague.plagueschattimestamps.config.ModConfigManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Main {

    public static final String MOD_ID = "plagueschattimestamps";
    public static final String MOD_NAME = "Plague Chat Timestamps";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    private static final char PLACEHOLDER = '​';
    private static final Pattern AMPERSAND_CODE = Pattern.compile("(?i)&([0-9a-fk-or])");
    private static final Pattern SECTION_CODE = Pattern.compile("(?i)§[0-9a-fk-or]");

    private static final class Format {
        final SimpleDateFormat dateFormat;
        final String[] codes;

        Format(SimpleDateFormat dateFormat, String[] codes) {
            this.dateFormat = dateFormat;
            this.codes = codes;
        }
    }

    private static volatile Format format = parse(ModConfig.DEFAULT_TIMESTAMP_FORMAT);

    private Main() {
    }

    public static void init() {
        LOGGER.info("Loading...");

        ModConfigManager.load();
        setFormat(getConfig().getTimestampFormat());

        LOGGER.info("All done!");
    }

    public static ModConfig getConfig() {
        return ModConfigManager.getConfig();
    }

    public static void saveConfig() {
        ModConfigManager.save();
    }

    public static boolean isValidFormat(String timestampFormat) {
        return parse(timestampFormat) != null;
    }

    public static void setFormat(String timestampFormat) {
        Format parsed = parse(timestampFormat);
        if (parsed == null) {
            LOGGER.warn("Invalid timestamp format {}, using the default format", timestampFormat);
            parsed = parse(ModConfig.DEFAULT_TIMESTAMP_FORMAT);
        }
        format = parsed;
    }

    private static Format parse(String timestampFormat) {
        if (timestampFormat == null) {
            return null;
        }
        String withCodes = AMPERSAND_CODE.matcher(timestampFormat).replaceAll("§$1");

        List<String> codes = new ArrayList<>();
        Matcher matcher = SECTION_CODE.matcher(withCodes);
        while (matcher.find()) {
            codes.add(matcher.group());
        }

        String pattern = SECTION_CODE.matcher(withCodes).replaceAll(String.valueOf(PLACEHOLDER));
        try {
            return new Format(new SimpleDateFormat(pattern), codes.toArray(new String[0]));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static String getFormattedTimestamp(long time) {
        Format current = format;
        String text;
        synchronized (current.dateFormat) {
            text = current.dateFormat.format(new Date(time));
        }

        StringBuilder result = new StringBuilder(text.length() + current.codes.length * 2);
        int next = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == PLACEHOLDER && next < current.codes.length) {
                result.append(current.codes[next++]);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

}

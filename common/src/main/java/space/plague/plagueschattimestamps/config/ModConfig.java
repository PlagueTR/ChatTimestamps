package space.plague.plagueschattimestamps.config;

import space.plague.plagueschattimestamps.Main;

public final class ModConfig {

    public static final String DEFAULT_TIMESTAMP_FORMAT = "&7[HH:mm:ss] ";

    private boolean enableMod = true;

    private String timestampFormat = DEFAULT_TIMESTAMP_FORMAT;

    private boolean enableHover = false;

    public boolean isEnableMod() {
        return enableMod;
    }

    public void setEnableMod(boolean enableMod) {
        this.enableMod = enableMod;
    }

    public String getTimestampFormat() {
        return timestampFormat;
    }

    public void setTimestampFormat(String timestampFormat) {
        this.timestampFormat = timestampFormat;
        Main.setFormat(timestampFormat);
    }

    public boolean isEnableHover() {
        return enableHover;
    }

    public void setEnableHover(boolean enableHover) {
        this.enableHover = enableHover;
    }

}

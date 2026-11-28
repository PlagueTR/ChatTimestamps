package space.plague.plagueschattimestamps.fabric;

import space.plague.plagueschattimestamps.Main;

import net.fabricmc.api.ModInitializer;

public final class MainFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Main.init();
    }

}

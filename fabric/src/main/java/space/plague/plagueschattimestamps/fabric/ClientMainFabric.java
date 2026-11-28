package space.plague.plagueschattimestamps.fabric;

import space.plague.plagueschattimestamps.ClientMain;

import net.fabricmc.api.ClientModInitializer;

public final class ClientMainFabric implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientMain.init();
    }

}

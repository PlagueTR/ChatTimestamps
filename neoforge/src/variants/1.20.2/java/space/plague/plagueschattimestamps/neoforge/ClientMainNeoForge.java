package space.plague.plagueschattimestamps.neoforge;

import space.plague.plagueschattimestamps.ClientMain;
import space.plague.plagueschattimestamps.config.gui.GeneralOptionsScreen;

import net.neoforged.fml.ModList;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.neoforge.client.ConfigScreenHandler;

final class ClientMainNeoForge {

    private ClientMainNeoForge() {
    }

    static void init() {
        ClientMain.init();

        if (ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> GeneralOptionsScreen.create(parent)));
        }
    }

}

package space.plague.plagueschattimestamps.forge;

import space.plague.plagueschattimestamps.ClientMain;
import space.plague.plagueschattimestamps.config.gui.GeneralOptionsScreen;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;

final class ClientMainForge {

    private ClientMainForge() {
    }

    static void init() {
        ClientMain.init();

        if (ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> GeneralOptionsScreen.create(parent)));
        }
    }

}

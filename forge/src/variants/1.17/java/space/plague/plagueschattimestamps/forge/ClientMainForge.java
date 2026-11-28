package space.plague.plagueschattimestamps.forge;

import space.plague.plagueschattimestamps.ClientMain;
import space.plague.plagueschattimestamps.config.gui.GeneralOptionsScreen;

import net.minecraftforge.fmlclient.ConfigGuiHandler;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;

final class ClientMainForge {

    private ClientMainForge() {
    }

    static void init() {
        ClientMain.init();

        if (ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(ConfigGuiHandler.ConfigGuiFactory.class,
                    () -> new ConfigGuiHandler.ConfigGuiFactory((minecraft, parent) -> GeneralOptionsScreen.create(parent)));
        }
    }

}

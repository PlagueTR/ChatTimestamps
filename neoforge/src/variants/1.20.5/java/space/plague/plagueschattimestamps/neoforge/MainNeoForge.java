package space.plague.plagueschattimestamps.neoforge;

import space.plague.plagueschattimestamps.Main;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(Main.MOD_ID)
public final class MainNeoForge {

    public MainNeoForge(ModContainer container) {
        Main.init();

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientMainNeoForge.init(container);
        }
    }

}

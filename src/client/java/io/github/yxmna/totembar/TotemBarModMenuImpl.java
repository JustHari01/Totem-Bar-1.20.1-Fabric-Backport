package io.github.yxmna.totembar;

import com.terraformersmc.modmenu.api.ModMenuApi;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import net.minecraft.client.gui.screen.Screen;

public class TotemBarModMenuImpl implements ModMenuApi {
    @Override
    public ConfigScreenFactory<Screen> getModConfigScreenFactory() {
        if (!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("cloth-config2")) {
            return parent -> null;
        }
        return TotemBarModMenuScreen::create;
    }
}

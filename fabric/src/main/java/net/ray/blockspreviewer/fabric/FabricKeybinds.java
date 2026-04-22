package net.ray.blockspreviewer.fabric;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.ray.blockspreviewer.Keybinds;
public class FabricKeybinds {


    public static void register() {
        Keybinds.togglePreview = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                Keybinds.TOGGLE,
                InputConstants.Type.KEYSYM,
                Keybinds.TOGGLE_KEY,
                Keybinds.CATEGORY
        ));

        Keybinds.holdPreview = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                Keybinds.HOLD,
                InputConstants.Type.KEYSYM,
                Keybinds.HOLD_KEY,
                Keybinds.CATEGORY
        ));

        Keybinds.toggleFilter = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                Keybinds.TOGGLE_FILTER,
                InputConstants.Type.KEYSYM,
                Keybinds.FILTER_KEY,
                Keybinds.CATEGORY
        ));
    }
}
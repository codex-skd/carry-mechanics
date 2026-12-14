package com.skd.carrymechanics.client.keybinds;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;

public class CarryKeybinds {

    public static final KeyMapping CARRY_KEY = new KeyMapping(
            "key.carry_mechanics.carry",
            InputConstants.KEY_LSHIFT,
            KeyMapping.Category.MISC
    );
}

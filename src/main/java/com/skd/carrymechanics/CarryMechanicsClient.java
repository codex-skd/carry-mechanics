package com.skd.carrymechanics;

import com.skd.carrymechanics.client.keybinds.CarryKeybinds;
import com.skd.carrymechanics.events.ClientEvents;

/** Client-only setup. Only referenced from CarryMechanics when running on the physical client. */
public class CarryMechanicsClient {

    public static void init() {
        CarryKeybinds.register();
        ClientEvents.register();
        CarryMechanics.LOGGER.info("Carry Mechanics client initialized.");
    }
}

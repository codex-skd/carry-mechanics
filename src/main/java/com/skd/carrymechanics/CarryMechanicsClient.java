package com.skd.carrymechanics;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = CarryMechanics.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CarryMechanicsClient {

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        CarryMechanics.LOGGER.info("Carry Mechanics client initialized.");
    }
}

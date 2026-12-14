package com.skd.carrymechanics;

import com.mojang.logging.LogUtils;
import com.skd.carrymechanics.carry.CarryDataCapability;
import com.skd.carrymechanics.config.CarryConfig;
import com.skd.carrymechanics.networking.NetworkHelper;
import com.skd.carrymechanics.scripting.ScriptReloadListener;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(CarryMechanics.MODID)
public class CarryMechanics {
    public static final String MODID = "carry_mechanics";
    public static final String MOD_NAME = "Carry Mechanics";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CarryMechanics(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(CarryDataCapability::register);

        CarryConfig.init();
        context.registerConfig(ModConfig.Type.COMMON, CarryConfig.COMMON_SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, CarryConfig.CLIENT_SPEC);

        MinecraftForge.EVENT_BUS.register(this);

        ScriptReloadListener.register();
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(NetworkHelper::registerPackets);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Carry Mechanics loaded on server.");
    }
}

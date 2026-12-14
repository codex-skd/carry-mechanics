package com.skd.carrymechanics;

import com.mojang.logging.LogUtils;
import com.skd.carrymechanics.carry.CarryDataCapability;
import com.skd.carrymechanics.config.CarryConfig;
import com.skd.carrymechanics.networking.NetworkHelper;
import com.skd.carrymechanics.scripting.ScriptReloadListener;
import com.skd.carrymechanics.events.CommonEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.eventbus.api.bus.BusGroup;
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
        BusGroup modBusGroup = context.getModBusGroup();

        FMLCommonSetupEvent.getBus(modBusGroup).addListener(this::commonSetup);

        CarryConfig.init();
        context.registerConfig(ModConfig.Type.COMMON, CarryConfig.COMMON_SPEC);
        context.registerConfig(ModConfig.Type.CLIENT, CarryConfig.CLIENT_SPEC);

        ServerStartingEvent.BUS.addListener(this::onServerStarting);

        CommonEvents.register();
        ScriptReloadListener.register();

        if (FMLEnvironment.dist == Dist.CLIENT) {
            CarryMechanicsClient.init();
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(NetworkHelper::registerPackets);
    }

    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Carry Mechanics loaded on server.");
    }
}

package com.skd.carrymechanics.events;

import com.skd.carrymechanics.carry.CarryData;
import com.skd.carrymechanics.carry.CarryDataManager;
import com.skd.carrymechanics.client.compat.FirstPersonCompat;
import com.skd.carrymechanics.client.render.CarriedObjectRender;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.event.TickEvent;

public class ClientEvents {

    /** Client-only: called from CarryMechanicsClient (EventBus 7, each event has its own static BUS). */
    public static void register() {
        TickEvent.ClientTickEvent.Pre.BUS.addListener(ClientEvents::onClientTick);
        RenderHandEvent.BUS.addListener(ClientEvents::onRenderHand);
    }

    private static void onClientTick(TickEvent.ClientTickEvent.Pre event) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return;

        CarryData data = CarryDataManager.getCarryData(player);
        if (data.isCarrying()) {
            player.getInventory().setSelectedSlot(data.getSelected());
        }
    }

    /** Returns true to cancel the vanilla hand render. */
    private static boolean onRenderHand(RenderHandEvent event) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) return false;

        CarryData data = CarryDataManager.getCarryData(player);
        if (!data.isCarrying()) return false;

        // First Person Model already cancels the vanilla hand and draws the carried object
        // through the player body render layer. Drawing it again in hand space would
        // duplicate it (and place the body copy against the camera).
        if (FirstPersonCompat.isActive()) return false;

        if (event.getHand() == InteractionHand.MAIN_HAND) {
            CarriedObjectRender.draw(player, event.getPoseStack(), event.getPackedLight(), event.getNodeCollector(), true);
        }
        return true;
    }
}

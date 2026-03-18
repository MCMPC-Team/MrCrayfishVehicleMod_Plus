package com.mrcrayfish.cvm.client.handler;

import com.mrcrayfish.cvm.client.KeyBinds;
import com.mrcrayfish.cvm.entity.VehicleEntity;
import com.mrcrayfish.cvm.network.PacketHandler;
import com.mrcrayfish.cvm.network.message.MessageCycleSeats;
import com.mrcrayfish.cvm.network.message.MessageHitchTrailer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.lwjgl.glfw.GLFW;

/**
 * Author: MrCrayfish
 */
public class InputHandler
{
    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event)
    {
        Minecraft minecraft = Minecraft.getInstance();
        if(minecraft.player == null || minecraft.screen != null)
            return;

        if(event.getAction() != GLFW.GLFW_PRESS)
            return;

        if(KeyBinds.KEY_CYCLE_SEATS.isDown())
        {
            if(minecraft.player.getVehicle() instanceof VehicleEntity)
            {
                PacketHandler.getPlayChannel().sendToServer(new MessageCycleSeats());
            }
        }

        if(KeyBinds.KEY_HITCH_TRAILER.isDown())
        {
            if(minecraft.player.getVehicle() instanceof VehicleEntity)
            {
                VehicleEntity vehicle = (VehicleEntity) minecraft.player.getVehicle();
                if(vehicle.canTowTrailers())
                {
                    PacketHandler.getPlayChannel().sendToServer(new MessageHitchTrailer(vehicle.getTrailer() == null));
                }
            }
        }
    }
}

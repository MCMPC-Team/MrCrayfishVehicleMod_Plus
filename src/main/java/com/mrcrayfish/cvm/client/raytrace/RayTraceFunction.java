package com.mrcrayfish.cvm.client.raytrace;

import com.mrcrayfish.obfuscate.common.data.SyncedPlayerData;
import com.mrcrayfish.cvm.Config;
import com.mrcrayfish.cvm.client.handler.ControllerHandler;
import com.mrcrayfish.cvm.entity.PoweredVehicleEntity;
import com.mrcrayfish.cvm.init.ModDataKeys;
import com.mrcrayfish.cvm.item.JerryCanItem;
import com.mrcrayfish.cvm.network.PacketHandler;
import com.mrcrayfish.cvm.network.message.MessageFuelVehicle;
import com.mrcrayfish.cvm.block.entity.GasPumpTankBlockEntity;
import com.mrcrayfish.cvm.block.entity.GasPumpBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.templates.FluidTank;

import javax.annotation.Nullable;
import java.util.Optional;

/**
 * Author: MrCrayfish
 */
public interface RayTraceFunction
{
    @Nullable
    Hand apply(EntityRayTracer rayTracer, VehicleRayTraceResult result, PlayerEntity player);

    /**
     * Checks if fuel can be transferred from a jerry can to a powered vehicle, and sends a packet to do so every other tick, if it can
     *
     * @return whether or not fueling can continue
     */
    RayTraceFunction FUNCTION_FUELING = (rayTracer, result, player) ->
    {
        Entity entity = result.getEntity();
        if(!(entity instanceof PoweredVehicleEntity))
            return null;

        PoweredVehicleEntity poweredVehicle = (PoweredVehicleEntity) entity;
        if(!poweredVehicle.requiresEnergy() || poweredVehicle.getCurrentEnergy() >= poweredVehicle.getEnergyCapacity())
            return null;

        gasPump: if(SyncedPlayerData.instance().get(player, ModDataKeys.GAS_PUMP).isPresent() && ControllerHandler.isRightClicking())
        {
            BlockPos pos = SyncedPlayerData.instance().get(player, ModDataKeys.GAS_PUMP).get();
            BlockEntity blockEntity = player.level.getBlockEntity(pos);
            if(!(blockEntity instanceof GasPumpBlockEntity))
                break gasPump;

            blockEntity = player.level.getBlockEntity(pos.below());
            if(!(blockEntity instanceof GasPumpTankBlockEntity))
                break gasPump;

            GasPumpTankBlockEntity gasPumpTank = (GasPumpTankBlockEntity) blockEntity;
            FluidTank tank = gasPumpTank.getFluidTank();
            FluidStack stack = tank.getFluid();
            if(stack.isEmpty() || !Config.SERVER.validFuels.get().contains(stack.getFluid().getRegistryName().toString()))
                break gasPump;

            if(rayTracer.getContinuousInteractionTickCounter() % 2 == 0)
            {
                PacketHandler.getPlayChannel().sendToServer(new MessageFuelVehicle(result.getEntity().getId(), Hand.MAIN_HAND));
            }
            return Hand.MAIN_HAND;
        }

        for(Hand hand : Hand.values())
        {
            ItemStack stack = player.getItemInHand(hand);
            if(stack.isEmpty() || !(stack.getItem() instanceof JerryCanItem) || !ControllerHandler.isRightClicking())
                continue;

            Optional<IFluidHandlerItem> optional = stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY).resolve();
            if(!optional.isPresent())
                continue;

            IFluidHandlerItem handler = optional.get();
            FluidStack fluidStack = handler.getFluidInTank(0);
            if(fluidStack.isEmpty() || !Config.SERVER.validFuels.get().contains(fluidStack.getFluid().getRegistryName().toString()))
                continue;

            if(rayTracer.getContinuousInteractionTickCounter() % 2 == 0)
            {
                PacketHandler.getPlayChannel().sendToServer(new MessageFuelVehicle(entity.getId(), hand));
            }
            return hand;
        }
        return null;
    };
}

package com.mrcrayfish.cvm.block.entity;

import com.mrcrayfish.cvm.init.ModBlocks;
import com.mrcrayfish.cvm.init.ModTileEntities;
import net.minecraft.block.entity.BlockEntityType;

/**
 * Author: MrCrayfish
 */
public class FuelDrumBlockEntity extends TileFluidHandlerSynced
{
    public FuelDrumBlockEntity()
    {
        super(ModTileEntities.FUEL_DRUM.get(), ModBlocks.FUEL_DRUM.get().getCapacity());
    }

    public FuelDrumBlockEntity(BlockEntityType<?> blockEntityType, int capacity)
    {
        super(blockEntityType, capacity);
    }

    public boolean hasFluid()
    {
        return !this.tank.getFluid().isEmpty();
    }

    public int getAmount()
    {
        return this.tank.getFluidAmount();
    }

    public int getCapacity()
    {
        return this.tank.getCapacity();
    }
}

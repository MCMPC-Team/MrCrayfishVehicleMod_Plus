package com.mrcrayfish.cvm.block.entity;

import com.mrcrayfish.cvm.init.ModBlocks;
import com.mrcrayfish.cvm.init.ModTileEntities;

/**
 * Author: MrCrayfish
 */
public class IndustrialFuelDrumBlockEntity extends FuelDrumBlockEntity
{
    public IndustrialFuelDrumBlockEntity()
    {
        super(ModTileEntities.INDUSTRIAL_FUEL_DRUM.get(), ModBlocks.INDUSTRIAL_FUEL_DRUM.get().getCapacity());
    }
}

package com.mrcrayfish.cvm.tileentity;

import com.mrcrayfish.cvm.init.ModBlocks;
import com.mrcrayfish.cvm.init.ModTileEntities;

/**
 * Author: MrCrayfish
 */
public class IndustrialFuelDrumTileEntity extends FuelDrumTileEntity
{
    public IndustrialFuelDrumTileEntity()
    {
        super(ModTileEntities.INDUSTRIAL_FUEL_DRUM.get(), ModBlocks.INDUSTRIAL_FUEL_DRUM.get().getCapacity());
    }
}

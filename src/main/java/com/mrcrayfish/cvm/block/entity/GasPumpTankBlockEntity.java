package com.mrcrayfish.cvm.block.entity;

import com.mrcrayfish.cvm.Config;
import com.mrcrayfish.cvm.init.ModTileEntities;

/**
 * Author: MrCrayfish
 */
public class GasPumpTankBlockEntity extends TileFluidHandlerSynced
{
    public GasPumpTankBlockEntity()
    {
        super(ModTileEntities.GAS_PUMP_TANK.get(), Config.SERVER.gasPumpCapacity.get());
    }
}
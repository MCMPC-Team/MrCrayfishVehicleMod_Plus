package com.mrcrayfish.cvm.tileentity;

import com.mrcrayfish.cvm.Config;
import com.mrcrayfish.cvm.init.ModTileEntities;

/**
 * Author: MrCrayfish
 */
public class GasPumpTankTileEntity extends TileFluidHandlerSynced
{
    public GasPumpTankTileEntity()
    {
        super(ModTileEntities.GAS_PUMP_TANK.get(), Config.SERVER.gasPumpCapacity.get());
    }
}
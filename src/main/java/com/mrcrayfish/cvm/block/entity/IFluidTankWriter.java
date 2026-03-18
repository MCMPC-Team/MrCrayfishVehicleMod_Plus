package com.mrcrayfish.cvm.tileentity;

import net.minecraft.nbt.CompoundNBT;

/**
 * Author: MrCrayfish
 */
public interface IFluidTankWriter
{
    void writeTanks(CompoundNBT compound);

    boolean areTanksEmpty();
}
package com.mrcrayfish.cvm.block.entity;

import net.minecraft.nbt.CompoundNBT;

/**
 * Author: MrCrayfish
 */
public interface IFluidTankWriter
{
    void writeTanks(CompoundNBT compound);

    boolean areTanksEmpty();
}
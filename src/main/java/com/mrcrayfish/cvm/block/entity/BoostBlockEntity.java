package com.mrcrayfish.cvm.block.entity;

import com.mrcrayfish.cvm.init.ModTileEntities;
import net.minecraft.block.BlockState;
import net.minecraft.nbt.CompoundNBT;
import net.minecraftforge.common.util.Constants;

/**
 * Author: MrCrayfish
 */
public class BoostBlockEntity extends BlockEntitySynced
{
    private float speedMultiplier;

    public BoostBlockEntity()
    {
        super(ModTileEntities.BOOST.get());
    }

    public BoostBlockEntity(float defaultSpeedMultiplier)
    {
        super(ModTileEntities.BOOST.get());
        this.speedMultiplier = defaultSpeedMultiplier;
    }

    public float getSpeedMultiplier()
    {
        return speedMultiplier;
    }

    @Override
    public void load(BlockState state, CompoundNBT compound)
    {
        super.load(state, compound);
        if(compound.contains("SpeedMultiplier", Constants.NBT.TAG_FLOAT))
        {
            this.speedMultiplier = compound.getFloat("SpeedMultiplier");
        }
    }

    @Override
    public CompoundNBT save(CompoundNBT compound)
    {
        compound.putFloat("SpeedMultiplier", this.speedMultiplier);
        return super.save(compound);
    }
}


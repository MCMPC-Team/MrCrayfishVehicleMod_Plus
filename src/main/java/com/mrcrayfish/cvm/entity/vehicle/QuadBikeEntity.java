package com.mrcrayfish.cvm.entity.vehicle;

import com.mrcrayfish.cvm.entity.LandVehicleEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.world.World;

/**
 * Author: MrCrayfish
 */
public class QuadBikeEntity extends LandVehicleEntity
{
    public QuadBikeEntity(EntityType<? extends QuadBikeEntity> type, World worldIn)
    {
        super(type, worldIn);
    }
}

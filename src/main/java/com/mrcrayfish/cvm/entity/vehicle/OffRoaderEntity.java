package com.mrcrayfish.cvm.entity.vehicle;

import com.mrcrayfish.cvm.entity.LandVehicleEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.world.World;

/**
 * Author: MrCrayfish
 */
public class OffRoaderEntity extends LandVehicleEntity
{
    public OffRoaderEntity(EntityType<? extends OffRoaderEntity> type, World worldIn)
    {
        super(type, worldIn);
    }
}

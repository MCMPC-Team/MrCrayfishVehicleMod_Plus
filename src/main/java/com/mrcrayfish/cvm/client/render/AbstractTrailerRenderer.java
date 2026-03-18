package com.mrcrayfish.cvm.client.render;

import com.mrcrayfish.cvm.entity.TrailerEntity;
import com.mrcrayfish.cvm.entity.properties.VehicleProperties;
import net.minecraft.entity.EntityType;

/**
 * Author: MrCrayfish
 */
public abstract class AbstractTrailerRenderer<T extends TrailerEntity> extends AbstractVehicleRenderer<T>
{
    public AbstractTrailerRenderer(EntityType<T> type, VehicleProperties defaultProperties)
    {
        super(type, defaultProperties);
    }
}

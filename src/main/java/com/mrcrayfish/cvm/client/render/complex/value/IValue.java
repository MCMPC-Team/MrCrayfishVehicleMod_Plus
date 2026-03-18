package com.mrcrayfish.cvm.client.render.complex.value;

import com.mrcrayfish.cvm.entity.VehicleEntity;

/**
 * Author: MrCrayfish
 */
public interface IValue
{
    double getValue(VehicleEntity entity, float partialTicks);
}

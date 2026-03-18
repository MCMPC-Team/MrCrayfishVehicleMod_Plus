package com.mrcrayfish.cvm.client.render.complex.transforms;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mrcrayfish.cvm.client.raytrace.MatrixTransform;
import com.mrcrayfish.cvm.entity.VehicleEntity;

/**
 * Author: MrCrayfish
 */
public interface Transform
{
    void apply(VehicleEntity entity, MatrixStack stack, float partialTicks);

    MatrixTransform create(VehicleEntity entity, float partialTicks);
}

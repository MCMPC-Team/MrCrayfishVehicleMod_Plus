package com.mrcrayfish.cvm.client.render.vehicle;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mrcrayfish.cvm.client.model.VehicleModels;
import com.mrcrayfish.cvm.client.raytrace.RayTraceTransforms;
import com.mrcrayfish.cvm.client.raytrace.TransformHelper;
import com.mrcrayfish.cvm.client.render.AbstractHelicopterRenderer;
import com.mrcrayfish.cvm.entity.properties.VehicleProperties;
import com.mrcrayfish.cvm.entity.vehicle.CompactHelicopterEntity;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.entity.EntityType;

import javax.annotation.Nullable;

/**
 * Author: MrCrayfish
 */
public class CompactHelicopterRenderer extends AbstractHelicopterRenderer<CompactHelicopterEntity>
{
    public CompactHelicopterRenderer(EntityType<CompactHelicopterEntity> type, VehicleProperties defaultProperties)
    {
        super(type, defaultProperties);
    }

    @Override
    protected void render(@Nullable CompactHelicopterEntity vehicle, MatrixStack matrixStack, IRenderTypeBuffer renderTypeBuffer, float partialTicks, int light)
    {
        this.renderDamagedPart(vehicle, VehicleModels.HELICOPTER_BODY, matrixStack, renderTypeBuffer, light, partialTicks);
    }

    @Nullable
    @Override
    public RayTraceTransforms getRayTraceTransforms()
    {
        return (tracer, transforms, parts) ->
        {
            TransformHelper.createTransformListForPart(VehicleModels.HELICOPTER_BODY, parts, transforms);
        };
    }
}

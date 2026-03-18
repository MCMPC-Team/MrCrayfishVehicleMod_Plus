package com.mrcrayfish.cvm.client.raytrace.data;

import com.mrcrayfish.cvm.client.raytrace.InteractableBox;
import net.minecraft.util.math.AxisAlignedBB;

/**
 * Author: MrCrayfish
 */
public class InteractableBoxRayTraceData extends BoxRayTraceData
{
    private final InteractableBox<?> interactableBox;

    public InteractableBoxRayTraceData(InteractableBox<?> interactableBox)
    {
        super(interactableBox.getBoxSupplier().get());
        this.interactableBox = interactableBox;
    }

    public InteractableBox<?> getInteractableBox()
    {
        return this.interactableBox;
    }

    @Override
    public AxisAlignedBB getBox()
    {
        return this.interactableBox.getBoxSupplier().get();
    }
}

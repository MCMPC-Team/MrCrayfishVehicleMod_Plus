package com.mrcrayfish.cvm.item;

import com.mrcrayfish.cvm.VehicleMod;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;

/**
 * Author: MrCrayfish
 */
public class FluidPipeItem extends BlockItem
{
    public FluidPipeItem(Block block)
    {
        super(block, new Item.Properties().tab(VehicleMod.CREATIVE_TAB));
    }
}

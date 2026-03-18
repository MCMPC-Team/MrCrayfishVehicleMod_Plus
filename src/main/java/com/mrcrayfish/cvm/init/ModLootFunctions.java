package com.mrcrayfish.cvm.init;

import com.mrcrayfish.cvm.Reference;
import com.mrcrayfish.cvm.world.storage.loot.functions.CopyFluidTanks;
import net.minecraft.loot.ILootSerializer;
import net.minecraft.loot.LootFunctionType;
import net.minecraft.loot.functions.ILootFunction;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.registry.Registry;

/**
 * Author: MrCrayfish
 */
public class ModLootFunctions
{
    public static final LootFunctionType COPY_FLUID_TANKS = register("copy_fluid_tanks", new CopyFluidTanks.Serializer());

    // Load class
    public static void init()
    {
    }

    private static LootFunctionType register(String id, ILootSerializer<? extends ILootFunction> serializer)
    {
        return Registry.register(Registry.LOOT_FUNCTION_TYPE, new ResourceLocation(Reference.MOD_ID, id), new LootFunctionType(serializer));
    }
}
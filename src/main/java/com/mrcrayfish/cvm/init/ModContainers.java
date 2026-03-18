package com.mrcrayfish.cvm.init;

import com.mrcrayfish.cvm.Reference;
import com.mrcrayfish.cvm.common.inventory.IStorage;
import com.mrcrayfish.cvm.common.inventory.StorageInventory;
import com.mrcrayfish.cvm.entity.PoweredVehicleEntity;
import com.mrcrayfish.cvm.inventory.container.EditVehicleContainer;
import com.mrcrayfish.cvm.inventory.container.FluidExtractorContainer;
import com.mrcrayfish.cvm.inventory.container.FluidMixerContainer;
import com.mrcrayfish.cvm.inventory.container.StorageContainer;
import com.mrcrayfish.cvm.inventory.container.WorkstationContainer;
import com.mrcrayfish.cvm.block.entity.FluidExtractorBlockEntity;
import com.mrcrayfish.cvm.block.entity.FluidMixerBlockEntity;
import com.mrcrayfish.cvm.block.entity.WorkstationBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.ContainerType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.network.IContainerFactory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

/**
 * Author: MrCrayfish
 */
public class ModContainers
{
    public static final DeferredRegister<ContainerType<?>> REGISTER = DeferredRegister.create(ForgeRegistries.CONTAINERS, Reference.MOD_ID);

    public static final RegistryObject<ContainerType<FluidExtractorContainer>> FLUID_EXTRACTOR = register("fluid_extractor", (IContainerFactory<FluidExtractorContainer>) (windowId, playerInventory, data) -> {
        FluidExtractorBlockEntity fluidExtractor = (FluidExtractorBlockEntity) playerInventory.player.level.getBlockEntity(data.readBlockPos());
        return new FluidExtractorContainer(windowId, playerInventory, fluidExtractor);
    });
    public static final RegistryObject<ContainerType<FluidMixerContainer>> FLUID_MIXER = register("fluid_mixer", (IContainerFactory<FluidMixerContainer>) (windowId, playerInventory, data) -> {
        FluidMixerBlockEntity fluidMixer = (FluidMixerBlockEntity) playerInventory.player.level.getBlockEntity(data.readBlockPos());
        return new FluidMixerContainer(windowId, playerInventory, fluidMixer);
    });
    public static final RegistryObject<ContainerType<EditVehicleContainer>> EDIT_VEHICLE = register("edit_vehicle", (IContainerFactory<EditVehicleContainer>) (windowId, playerInventory, data) -> {
        PoweredVehicleEntity entity = (PoweredVehicleEntity) playerInventory.player.level.getEntity(data.readInt());
        return new EditVehicleContainer(windowId, entity.getVehicleInventory(), entity, playerInventory.player, playerInventory);
    });
    public static final RegistryObject<ContainerType<WorkstationContainer>> WORKSTATION = register("workstation", (IContainerFactory<WorkstationContainer>) (windowId, playerInventory, data) -> {
        WorkstationBlockEntity workstation = (WorkstationBlockEntity) playerInventory.player.level.getBlockEntity(data.readBlockPos());
        return new WorkstationContainer(windowId, playerInventory, workstation);
    });
    public static final RegistryObject<ContainerType<StorageContainer>> STORAGE = register("storage", (IContainerFactory<StorageContainer>) (windowId, playerInventory, data) -> {
        Entity entity = playerInventory.player.level.getEntity(data.readVarInt());
        StorageInventory storage = ((IStorage) entity).getStorageInventory(data.readUtf());
        return new StorageContainer(windowId, playerInventory, storage, playerInventory.player);
    });

    private static <T extends Container> RegistryObject<ContainerType<T>> register(String id, ContainerType.IFactory<T> factory)
    {
        return REGISTER.register(id, () -> new ContainerType<>(factory));
    }
}
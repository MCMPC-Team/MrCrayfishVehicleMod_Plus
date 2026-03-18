package com.mrcrayfish.cvm;

import com.mrcrayfish.cvm.client.ClientHandler;
import com.mrcrayfish.cvm.client.model.ComponentManager;
import com.mrcrayfish.cvm.client.model.VehicleModels;
import com.mrcrayfish.cvm.common.CommonEvents;
import com.mrcrayfish.cvm.common.FluidNetworkHandler;
import com.mrcrayfish.cvm.common.entity.HeldVehicleDataHandler;
import com.mrcrayfish.cvm.crafting.RecipeType;
import com.mrcrayfish.cvm.crafting.WorkstationIngredient;
import com.mrcrayfish.cvm.datagen.LootTableGen;
import com.mrcrayfish.cvm.datagen.RecipeGen;
import com.mrcrayfish.cvm.datagen.VehiclePropertiesGen;
import com.mrcrayfish.cvm.entity.properties.ExtendedProperties;
import com.mrcrayfish.cvm.entity.properties.HelicopterProperties;
import com.mrcrayfish.cvm.entity.properties.LandProperties;
import com.mrcrayfish.cvm.entity.properties.MotorcycleProperties;
import com.mrcrayfish.cvm.entity.properties.PlaneProperties;
import com.mrcrayfish.cvm.entity.properties.PoweredProperties;
import com.mrcrayfish.cvm.entity.properties.TrailerProperties;
import com.mrcrayfish.cvm.entity.properties.VehicleProperties;
import com.mrcrayfish.cvm.init.*;
import com.mrcrayfish.cvm.network.PacketHandler;
import net.minecraft.data.DataGenerator;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.GatherDataEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Author: MrCrayfish
 */
@Mod(Reference.MOD_ID)
public class VehicleMod
{
    public static final Logger LOGGER = LogManager.getLogger(Reference.MOD_ID);
    public static final ItemGroup CREATIVE_TAB = new ItemGroup(Reference.MOD_ID)
    {
        @Override
        public ItemStack makeIcon()
        {
            return new ItemStack(ModItems.IRON_SMALL_ENGINE.get());
        }
    };

    public VehicleMod()
    {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.REGISTER.register(eventBus);
        ModItems.REGISTER.register(eventBus);
        ModEntities.REGISTER.register(eventBus);
        ModTileEntities.REGISTER.register(eventBus);
        ModContainers.REGISTER.register(eventBus);
        ModParticleTypes.REGISTER.register(eventBus);
        ModSounds.REGISTER.register(eventBus);
        ModRecipeSerializers.REGISTER.register(eventBus);
        ModFluids.REGISTER.register(eventBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, Config.serverSpec);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.clientSpec);
        eventBus.addListener(this::onCommonSetup);
        eventBus.addListener(this::onClientSetup);
        eventBus.addListener(this::onGatherData);
        MinecraftForge.EVENT_BUS.register(new CommonEvents());
        MinecraftForge.EVENT_BUS.register(new ModCommands());
        MinecraftForge.EVENT_BUS.register(FluidNetworkHandler.instance());
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "powered"), PoweredProperties.class, PoweredProperties::new);
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "land"), LandProperties.class, LandProperties::new);
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "motorcycle"), MotorcycleProperties.class, MotorcycleProperties::new);
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "plane"), PlaneProperties.class, PlaneProperties::new);
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "helicopter"), HelicopterProperties.class, HelicopterProperties::new);
        ExtendedProperties.register(new ResourceLocation(Reference.MOD_ID, "trailer"), TrailerProperties.class, TrailerProperties::new);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ComponentManager.registerLoader(VehicleModels.LOADER));
    }

    private void onCommonSetup(FMLCommonSetupEvent event)
    {
        RecipeType.init();
        VehicleProperties.loadDefaultProperties();
        PacketHandler.registerPlayMessage();
        HeldVehicleDataHandler.register();
        ModDataKeys.register();
        ModLootFunctions.init();
        CraftingHelper.register(new ResourceLocation(Reference.MOD_ID, "workstation_ingredient"), WorkstationIngredient.Serializer.INSTANCE);
        event.enqueueWork(() -> VehicleProperties.registerDynamicProvider(() -> new VehiclePropertiesGen(null)));
    }

    private void onClientSetup(FMLClientSetupEvent event)
    {
        ClientHandler.setup();
    }

    private void onGatherData(GatherDataEvent event)
    {
        DataGenerator generator = event.getGenerator();
        generator.addProvider(new LootTableGen(generator));
        generator.addProvider(new RecipeGen(generator));
        generator.addProvider(new VehiclePropertiesGen(generator));
    }
}

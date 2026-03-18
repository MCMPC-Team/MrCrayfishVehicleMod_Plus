package com.mrcrayfish.cvm.client;

import com.mrcrayfish.cvm.Reference;
import com.mrcrayfish.cvm.client.handler.CameraHandler;
import com.mrcrayfish.cvm.client.handler.ControllerHandler;
import com.mrcrayfish.cvm.client.handler.FuelingHandler;
import com.mrcrayfish.cvm.client.handler.HeldVehicleHandler;
import com.mrcrayfish.cvm.client.handler.InputHandler;
import com.mrcrayfish.cvm.client.handler.OverlayHandler;
import com.mrcrayfish.cvm.client.handler.PlayerModelHandler;
import com.mrcrayfish.cvm.client.handler.SprayCanHandler;
import com.mrcrayfish.cvm.client.model.ComponentLoader;
import com.mrcrayfish.cvm.client.model.ComponentManager;
import com.mrcrayfish.cvm.client.particle.DustParticle;
import com.mrcrayfish.cvm.client.particle.TyreSmokeParticle;
import com.mrcrayfish.cvm.client.raytrace.EntityRayTracer;
import com.mrcrayfish.cvm.client.render.block.entity.FluidExtractorRenderer;
import com.mrcrayfish.cvm.client.render.block.entity.FluidPumpRenderer;
import com.mrcrayfish.cvm.client.render.block.entity.FuelDrumRenderer;
import com.mrcrayfish.cvm.client.render.block.entity.GasPumpRenderer;
import com.mrcrayfish.cvm.client.render.block.entity.GasPumpTankRenderer;
import com.mrcrayfish.cvm.client.render.block.entity.VehicleCrateRenderer;
import com.mrcrayfish.cvm.client.render.vehicle.*;
import com.mrcrayfish.cvm.client.screen.EditVehicleScreen;
import com.mrcrayfish.cvm.client.screen.FluidExtractorScreen;
import com.mrcrayfish.cvm.client.screen.FluidMixerScreen;
import com.mrcrayfish.cvm.client.screen.StorageScreen;
import com.mrcrayfish.cvm.client.screen.WorkstationScreen;
import com.mrcrayfish.cvm.entity.trailer.FertilizerTrailerEntity;
import com.mrcrayfish.cvm.entity.trailer.FluidTrailerEntity;
import com.mrcrayfish.cvm.entity.trailer.SeederTrailerEntity;
import com.mrcrayfish.cvm.entity.trailer.StorageTrailerEntity;
import com.mrcrayfish.cvm.entity.trailer.VehicleTrailerEntity;
import com.mrcrayfish.cvm.entity.vehicle.MopedEntity;
import com.mrcrayfish.cvm.entity.vehicle.SportsCarEntity;
import com.mrcrayfish.cvm.init.ModBlocks;
import com.mrcrayfish.cvm.init.ModContainers;
import com.mrcrayfish.cvm.init.ModEntities;
import com.mrcrayfish.cvm.init.ModFluids;
import com.mrcrayfish.cvm.init.ModParticleTypes;
import com.mrcrayfish.cvm.init.ModTileEntities;
import com.mrcrayfish.cvm.item.PartItem;
import com.mrcrayfish.cvm.item.SprayCanItem;
import com.mrcrayfish.cvm.util.FluidUtils;
import com.mrcrayfish.cvm.util.VehicleUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.resources.IReloadableResourceManager;
import net.minecraft.resources.IResourceManager;
import net.minecraft.util.Unit;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ParticleFactoryRegisterEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Author: MrCrayfish
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientHandler
{
    private static boolean controllableLoaded = false;

    public static boolean isControllableLoaded()
    {
        return controllableLoaded;
    }

    public static void setup()
    {
        if(ModList.get().isLoaded("controllable"))
        {
            ClientHandler.controllableLoaded = true;
            MinecraftForge.EVENT_BUS.register(new ControllerHandler());
            ControllerHandler.init();
        }

        MinecraftForge.EVENT_BUS.register(EntityRayTracer.instance());
        MinecraftForge.EVENT_BUS.register(CosmeticCache.instance());
        MinecraftForge.EVENT_BUS.register(CameraHandler.instance());
        MinecraftForge.EVENT_BUS.register(new FuelingHandler());
        MinecraftForge.EVENT_BUS.register(new HeldVehicleHandler());
        MinecraftForge.EVENT_BUS.register(new InputHandler());
        MinecraftForge.EVENT_BUS.register(new OverlayHandler());
        MinecraftForge.EVENT_BUS.register(new PlayerModelHandler());
        MinecraftForge.EVENT_BUS.register(new SprayCanHandler());
        MinecraftForge.EVENT_BUS.register(new ClientEvents());

        setupCustomBlockModels();
        setupRenderLayers();
        setupVehicleRenders();
        setupBlockEntityRenderers();
        setupScreenFactories();
        setupItemColors();
        setupInteractableVehicles();

        IResourceManager manager = Minecraft.getInstance().getResourceManager();
        if(manager instanceof IReloadableResourceManager)
        {
            ((IReloadableResourceManager) manager).registerReloadListener((stage, resourceManager, preparationsProfiler, reloadProfiler, backgroundExecutor, gameExecutor) -> {
                return stage.wait(Unit.INSTANCE).thenRun(() -> {
                    FluidUtils.clearCacheFluidColor();
                    EntityRayTracer.instance().clearDataForReregistration();
                    ComponentManager.clearCache();
                });
            });
        }
    }

    private static void setupCustomBlockModels()
    {
        //TODO add custom loader
        //ModelLoaderRegistry.registerLoader(new CustomLoader());
        //ModelLoaderRegistry.registerLoader(new ResourceLocation(Reference.MOD_ID, "ramp"), new CustomLoader());
    }

    private static void setupRenderLayers()
    {
        RenderTypeLookup.setRenderLayer(ModBlocks.WORKSTATION.get(), RenderType.cutout());
        RenderTypeLookup.setRenderLayer(ModBlocks.FLUID_EXTRACTOR.get(), RenderType.cutout());
        RenderTypeLookup.setRenderLayer(ModBlocks.GAS_PUMP.get(), RenderType.cutout());
        RenderTypeLookup.setRenderLayer(ModFluids.FUELIUM.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModFluids.FLOWING_FUELIUM.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModFluids.ENDER_SAP.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModFluids.FLOWING_ENDER_SAP.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModFluids.BLAZE_JUICE.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModFluids.FLOWING_BLAZE_JUICE.get(), RenderType.translucent());
        RenderTypeLookup.setRenderLayer(ModBlocks.FUEL_DRUM.get(), RenderType.cutout());
        RenderTypeLookup.setRenderLayer(ModBlocks.INDUSTRIAL_FUEL_DRUM.get(), RenderType.cutout());
        RenderTypeLookup.setRenderLayer(ModBlocks.TRAFFIC_CONE.get(), RenderType.cutout());
    }

    private static void setupVehicleRenders()
    {
        /* Register Vehicles */
        VehicleUtil.registerVehicleRenderer(ModEntities.QUAD_BIKE.get(), QuadBikeRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.SPORTS_CAR.get(), SportsCarRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.GO_KART.get(), GoKartRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.JET_SKI.get(), JetSkiRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.LAWN_MOWER.get(), LawnMowerRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.MOPED.get(), MopedRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.SPORTS_PLANE.get(), SportsPlaneRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.GOLF_CART.get(), GolfCartRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.OFF_ROADER.get(), OffRoaderRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.TRACTOR.get(), TractorRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.MINI_BUS.get(), MiniBusRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.DIRT_BIKE.get(), DirtBikeRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.COMPACT_HELICOPTER.get(), CompactHelicopterRenderer::new);

        /* Register Trailers */
        VehicleUtil.registerVehicleRenderer(ModEntities.VEHICLE_TRAILER.get(), VehicleTrailerRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.STORAGE_TRAILER.get(), StorageTrailerRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.FLUID_TRAILER.get(), FluidTrailerRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.SEEDER.get(), SeederTrailerRenderer::new);
        VehicleUtil.registerVehicleRenderer(ModEntities.FERTILIZER.get(), FertilizerTrailerRenderer::new);

        /* Register Mod Exclusive Vehicles */
        if(ModList.get().isLoaded("cfm"))
        {
            VehicleUtil.registerVehicleRenderer(ModEntities.SOFACOPTER.get(), SofaHelicopterRenderer::new);
        }

        RenderingRegistry.registerEntityRenderingHandler(ModEntities.JACK.get(), com.mrcrayfish.cvm.client.render.JackRenderer::new);
    }

    private static void setupBlockEntityRenderers()
    {
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.FLUID_EXTRACTOR.get(), FluidExtractorRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.FUEL_DRUM.get(), FuelDrumRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.INDUSTRIAL_FUEL_DRUM.get(), FuelDrumRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.VEHICLE_CRATE.get(), VehicleCrateRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.JACK.get(), com.mrcrayfish.cvm.client.render.block.entity.JackRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.GAS_PUMP.get(), GasPumpRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.GAS_PUMP_TANK.get(), GasPumpTankRenderer::new);
        ClientRegistry.bindBlockEntityRenderer(ModTileEntities.FLUID_PUMP.get(), FluidPumpRenderer::new);
    }

    private static void setupScreenFactories()
    {
        ScreenManager.register(ModContainers.FLUID_EXTRACTOR.get(), FluidExtractorScreen::new);
        ScreenManager.register(ModContainers.FLUID_MIXER.get(), FluidMixerScreen::new);
        ScreenManager.register(ModContainers.EDIT_VEHICLE.get(), EditVehicleScreen::new);
        ScreenManager.register(ModContainers.WORKSTATION.get(), WorkstationScreen::new);
        ScreenManager.register(ModContainers.STORAGE.get(), StorageScreen::new);
    }

    private static void setupItemColors()
    {
        IItemColor color = (stack, index) ->
        {
            if(index == 0 && stack.hasTag() && stack.getTag().contains("Color", Constants.NBT.TAG_INT))
            {
                return stack.getTag().getInt("Color");
            }
            return 0xFFFFFF;
        };

        ForgeRegistries.ITEMS.forEach(item ->
        {
            if(item instanceof SprayCanItem || (item instanceof PartItem && ((PartItem) item).isColored()))
            {
                Minecraft.getInstance().getItemColors().register(color, item);
            }
        });
    }

    private static void setupInteractableVehicles()
    {
        MopedEntity.registerInteractionBoxes();
        FertilizerTrailerEntity.registerInteractionBoxes();
        FluidTrailerEntity.registerInteractionBoxes();
        SeederTrailerEntity.registerInteractionBoxes();
        StorageTrailerEntity.registerInteractionBoxes();
        VehicleTrailerEntity.registerInteractionBoxes();
        SportsCarEntity.registerInteractionBoxes();
    }

    @SubscribeEvent
    public static void registerParticleFactories(ParticleFactoryRegisterEvent event)
    {
        ParticleManager manager = Minecraft.getInstance().particleEngine;
        manager.register(ModParticleTypes.TYRE_SMOKE.get(), TyreSmokeParticle.Factory::new);
        manager.register(ModParticleTypes.DUST.get(), DustParticle.Factory::new);
    }
}

package com.mrcrayfish.cvm.client.render.block.entity;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mrcrayfish.cvm.block.FluidPumpBlock;
import com.mrcrayfish.cvm.client.raytrace.EntityRayTracer;
import com.mrcrayfish.cvm.init.ModItems;
import com.mrcrayfish.cvm.block.entity.PumpBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.entity.BlockEntityRenderer;
import net.minecraft.client.renderer.block.entity.BlockEntityRendererDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.shapes.VoxelShape;
import net.minecraft.util.math.vector.Matrix4f;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;

/**
 * Author: MrCrayfish
 */
public class FluidPumpRenderer extends BlockEntityRenderer<PumpBlockEntity>
{
    public FluidPumpRenderer(BlockEntityRendererDispatcher dispatcher)
    {
        super(dispatcher);
    }

    @Override
    public void render(PumpBlockEntity blockEntity, float partialTicks, MatrixStack matrixStack, IRenderTypeBuffer renderTypeBuffer, int light, int overlay)
    {
        Entity entity = this.renderer.camera.getEntity();
        if(!(entity instanceof PlayerEntity))
            return;

        PlayerEntity player = (PlayerEntity) entity;
        if(player.getMainHandItem().getItem() != ModItems.WRENCH.get())
            return;

        this.renderInteractableBox(blockEntity, matrixStack, renderTypeBuffer);

        if(this.renderer.cameraHitResult == null || this.renderer.cameraHitResult.getType() != RayTraceResult.Type.BLOCK)
            return;

        BlockRayTraceResult result = (BlockRayTraceResult) this.renderer.cameraHitResult;
        if(!result.getBlockPos().equals(blockEntity.getBlockPos()))
            return;

        BlockPos pos = blockEntity.getBlockPos();
        BlockState state = blockEntity.getBlockState();
        FluidPumpBlock fluidPumpBlock = (FluidPumpBlock) state.getBlock();
        if(!fluidPumpBlock.isLookingAtHousing(state, this.renderer.cameraHitResult.getLocation().add(-pos.getX(), -pos.getY(), -pos.getZ())))
            return;

        matrixStack.pushPose();
        matrixStack.translate(0.5, 0.5, 0.5);

        Direction direction = state.getValue(FluidPumpBlock.DIRECTION);
        matrixStack.translate(-direction.getStepX() * 0.35, -direction.getStepY() * 0.35, -direction.getStepZ() * 0.35);

        matrixStack.mulPose(this.renderer.camera.rotation());
        matrixStack.scale(-0.015F, -0.015F, 0.015F);
        Matrix4f matrix4f = matrixStack.last().pose();
        FontRenderer fontRenderer = this.renderer.font;
        ITextComponent text = new TranslationTextComponent(blockEntity.getPowerMode().getKey());
        float x = (float)(-fontRenderer.width(text) / 2);
        fontRenderer.drawInBatch(text, x, 0, -1, true, matrix4f, renderTypeBuffer, true, 0, 15728880);
        matrixStack.popPose();
    }

    private void renderInteractableBox(PumpBlockEntity blockEntity, MatrixStack matrixStack, IRenderTypeBuffer renderTypeBuffer)
    {
        if(this.renderer.cameraHitResult != null && this.renderer.cameraHitResult.getType() == RayTraceResult.Type.BLOCK)
        {
            BlockRayTraceResult result = (BlockRayTraceResult) this.renderer.cameraHitResult;
            if(result.getBlockPos().equals(blockEntity.getBlockPos()))
            {
                BlockPos pos = blockEntity.getBlockPos();
                BlockState state = blockEntity.getBlockState();
                FluidPumpBlock fluidPumpBlock = (FluidPumpBlock) state.getBlock();
                if(fluidPumpBlock.isLookingAtHousing(state, this.renderer.cameraHitResult.getLocation().add(-pos.getX(), -pos.getY(), -pos.getZ())))
                {
                    return;
                }
            }
        }

        BlockState state = blockEntity.getBlockState();
        VoxelShape shape = FluidPumpBlock.PUMP_BOX[state.getValue(FluidPumpBlock.DIRECTION).getOpposite().get3DDataValue()];
        IVertexBuilder builder = renderTypeBuffer.getBuffer(RenderType.lines());
        EntityRayTracer.renderShape(matrixStack, builder, shape, 1.0F, 0.77F, 0.29F, 1.0F);
    }
}

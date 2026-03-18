package com.mrcrayfish.cvm.block.entity;

import com.mrcrayfish.cvm.util.BlockEntityUtil;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SUpdateBlockEntityPacket;
import net.minecraft.BlockEntity.BlockEntity;
import net.minecraft.BlockEntity.BlockEntityType;

import javax.annotation.Nullable;

public class BlockEntitySynced extends BlockEntity
{
    public BlockEntitySynced(BlockEntityType<?> BlockEntityTypeIn)
    {
        super(BlockEntityTypeIn);
    }

    public void syncToClient()
    {
        this.setChanged();
        BlockEntityUtil.sendUpdatePacket(this);
    }

    @Override
    public CompoundNBT getUpdateTag()
    {
        return this.save(new CompoundNBT());
    }

    @Nullable
    @Override
    public SUpdateBlockEntityPacket getUpdatePacket()
    {
        return new SUpdateBlockEntityPacket(this.getBlockPos(), 0, this.getUpdateTag());
    }

    @Override
    public void onDataPacket(final NetworkManager net, final SUpdateBlockEntityPacket pkt)
    {
        this.load(null, pkt.getTag());
    }
}
package com.claudechat.solarrf;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSolar extends Block {
    private static final AxisAlignedBB BOX = new AxisAlignedBB(0, 0, 0, 1, 0.375, 1);
    static final String[] NAMES = { "ソーラーパネル", "上級ソーラーパネル", "究極ソーラーパネル" };
    public final int tier;

    public BlockSolar(int tier) {
        super(Material.field_151573_f);
        this.tier = tier;
        func_149711_c(2.0F);
        func_149647_a(CreativeTabs.field_78028_d);
    }

    @Override public AxisAlignedBB func_185496_a(IBlockState s, IBlockAccess w, BlockPos p) { return BOX; }
    @Override public boolean func_149662_c(IBlockState s) { return false; }
    @Override public boolean func_149686_d(IBlockState s) { return false; }
    @Override public boolean hasTileEntity(IBlockState s) { return true; }
    @Override public TileEntity createTileEntity(World w, IBlockState s) { return new TileSolar(tier); }

    @Override
    public boolean func_180639_a(World w, BlockPos pos, IBlockState s, EntityPlayer player, EnumHand hand, ItemStack held, EnumFacing side, float hx, float hy, float hz) {
        if (w.field_72995_K) return true;
        TileEntity te = w.func_175625_s(pos);
        if (te instanceof TileSolar) {
            TileSolar t = (TileSolar) te;
            String state = t.lastGen > 0 ? "§a発電中 " + t.lastGen + " RF/t" : "§7停止中（" + t.reason() + "）";
            player.func_145747_a(new TextComponentString("§e[" + NAMES[tier] + "] " + state + " §f蓄電 " + t.energy + " / " + t.capacity() + " RF"));
        }
        return true;
    }
}

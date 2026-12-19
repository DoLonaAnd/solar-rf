package com.claudechat.solarrf;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

/** Solar panels that generate RF / Forge Energy in daylight and push it into adjacent blocks. */
@Mod(modid = SolarRF.MODID, name = "Solar RF", version = SolarRF.VERSION, acceptedMinecraftVersions = "[1.10.2]")
public class SolarRF {
    public static final String MODID = "solarrf";
    public static final String VERSION = "1.0.0";

    @SidedProxy(clientSide = "com.claudechat.solarrf.ClientProxy", serverSide = "com.claudechat.solarrf.CommonProxy")
    public static CommonProxy proxy;

    /** Tier settings: [daytime RF/t, buffer RF]. */
    public static final int[][] TIERS = { { 40, 100000 }, { 160, 400000 }, { 640, 1600000 } };
    public static final String[] IDS = { "solar_panel_basic", "solar_panel_advanced", "solar_panel_ultimate" };
    public static final BlockSolar[] BLOCKS = new BlockSolar[3];

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        Configuration cfg = new Configuration(e.getSuggestedConfigurationFile());
        String[] names = { "basic", "advanced", "ultimate" };
        for (int i = 0; i < 3; i++) {
            TIERS[i][0] = Math.max(1, cfg.get("panels", names[i] + "_rf_per_tick", TIERS[i][0], "Daytime output (RF/t). Rain halves it, night gives 0.").getInt());
            TIERS[i][1] = Math.max(1000, cfg.get("panels", names[i] + "_buffer", TIERS[i][1], "Internal energy buffer (RF).").getInt());
        }
        cfg.save();
        for (int i = 0; i < 3; i++) {
            BlockSolar b = new BlockSolar(i);
            b.setRegistryName(IDS[i]);
            b.func_149663_c(MODID + "." + IDS[i]);
            GameRegistry.register(b);
            ItemBlock ib = new ItemBlock(b);
            ib.setRegistryName(b.getRegistryName());
            GameRegistry.register(ib);
            BLOCKS[i] = b;
        }
        GameRegistry.registerTileEntity(TileSolar.class, MODID + ":solar_panel");
        proxy.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        // basic: glass on top, daylight detector + redstone, iron frame
        GameRegistry.addRecipe(new ItemStack(BLOCKS[0], 1, 0), "GGG", "RDR", "III",
                'G', Blocks.field_150359_w, 'R', Items.field_151137_ax, 'D', Blocks.field_150453_bW, 'I', Items.field_151042_j);
        // advanced: 4 basic + gold
        GameRegistry.addRecipe(new ItemStack(BLOCKS[1], 1, 0), "gSg", "SBS", "gSg",
                'S', BLOCKS[0], 'B', Blocks.field_150340_R, 'g', Items.field_151043_k);
        // ultimate: 4 advanced + diamond
        GameRegistry.addRecipe(new ItemStack(BLOCKS[2], 1, 0), "dSd", "SBS", "dSd",
                'S', BLOCKS[1], 'B', Blocks.field_150484_ah, 'd', Items.field_151045_i);
    }
}

package com.claudechat.solarrf;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        for (int i = 0; i < SolarRF.BLOCKS.length; i++) {
            Item item = Item.field_150901_e.func_82594_a(SolarRF.BLOCKS[i].getRegistryName());
            if (item != null) ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(SolarRF.MODID + ":" + SolarRF.IDS[i] + "#inventory"));
        }
    }
}

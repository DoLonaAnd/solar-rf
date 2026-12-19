package com.claudechat.solarrf;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;

public class TileSolar extends TileEntity implements ITickable {
    public int tier;
    public int energy;
    public int lastGen;
    private int check = 0;
    private boolean sun;

    public TileSolar() { this(0); }
    public TileSolar(int tier) { this.tier = tier; }

    int rate() { return SolarRF.TIERS[Math.max(0, Math.min(2, tier))][0]; }
    int capacity() { return SolarRF.TIERS[Math.max(0, Math.min(2, tier))][1]; }

    String reason() {
        World w = func_145831_w();
        if (w == null) return "-";
        try { if (w.field_73011_w != null && w.field_73011_w.func_177495_o()) return "空のないディメンション"; } catch (Throwable ignored) {}
        if (!w.func_72935_r()) return "夜";
        if (!w.func_175678_i(func_174877_v().func_177984_a())) return "空が見えない";
        if (energy >= capacity()) return "満タン";
        return "-";
    }

    @Override
    public void func_73660_a() {
        World w = func_145831_w();
        if (w == null || w.field_72995_K) return;
        if (check-- <= 0) { // sky check is a bit costly: once per second
            check = 20;
            boolean noSky = false;
            try { noSky = w.field_73011_w != null && w.field_73011_w.func_177495_o(); } catch (Throwable ignored) {}
            sun = !noSky && w.func_72935_r() && w.func_175678_i(func_174877_v().func_177984_a());
        }
        int gen = 0;
        if (sun) {
            gen = rate();
            if (w.func_72896_J()) gen /= 2;
            gen = Math.min(gen, capacity() - energy);
            energy += gen;
        }
        lastGen = gen;
        if (energy > 0) push(w);
        if (check == 0) func_70296_d();
    }

    private void push(World w) {
        BlockPos pos = func_174877_v();
        int perSide = Math.max(rate() * 4, 1); // allow draining the buffer faster than it fills
        for (EnumFacing f : EnumFacing.values()) {
            if (energy <= 0) return;
            TileEntity te = w.func_175625_s(pos.func_177972_a(f));
            if (te == null || te instanceof TileSolar) continue;
            EnumFacing from = f.func_176734_d();
            int give = Math.min(energy, perSide);
            int took = 0;
            try {
                if (te.hasCapability(CapabilityEnergy.ENERGY, from)) {
                    IEnergyStorage s = te.getCapability(CapabilityEnergy.ENERGY, from);
                    if (s != null && s.canReceive()) took = s.receiveEnergy(give, false);
                } else if (RFCompat.available()) {
                    took = RFCompat.give(te, from, give);
                }
            } catch (Throwable ignored) {}
            if (took > 0) energy -= Math.min(took, energy);
        }
    }

    @Override
    public void func_145839_a(NBTTagCompound t) {
        super.func_145839_a(t);
        tier = t.func_74762_e("tier");
        energy = t.func_74762_e("energy");
    }

    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound t) {
        super.func_189515_b(t);
        t.func_74768_a("tier", tier);
        t.func_74768_a("energy", energy);
        return t;
    }

    private final IEnergyStorage storage = new IEnergyStorage() {
        public int receiveEnergy(int max, boolean sim) { return 0; }
        public int extractEnergy(int max, boolean sim) { int n = Math.min(max, energy); if (!sim) energy -= n; return n; }
        public int getEnergyStored() { return energy; }
        public int getMaxEnergyStored() { return capacity(); }
        public boolean canExtract() { return true; }
        public boolean canReceive() { return false; }
    };

    @Override
    public boolean hasCapability(Capability<?> cap, EnumFacing f) {
        return cap == CapabilityEnergy.ENERGY || super.hasCapability(cap, f);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getCapability(Capability<T> cap, EnumFacing f) {
        if (cap == CapabilityEnergy.ENERGY) return CapabilityEnergy.ENERGY.cast(storage);
        return super.getCapability(cap, f);
    }
}

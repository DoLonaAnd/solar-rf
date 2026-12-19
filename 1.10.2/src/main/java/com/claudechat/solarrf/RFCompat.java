package com.claudechat.solarrf;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;

/** CoFH RF API support without a hard dependency (the API classes come with mods such as Genetics Reborn). */
final class RFCompat {
    private static Boolean ok;
    static boolean available() {
        if (ok == null) {
            try { Class.forName("cofh.api.energy.IEnergyReceiver", false, RFCompat.class.getClassLoader()); ok = true; }
            catch (Throwable t) { ok = false; }
        }
        return ok;
    }
    static int give(TileEntity te, EnumFacing from, int amount) { return Inner.give(te, from, amount); }

    /** Separate class so cofh classes are only loaded when present. */
    static final class Inner {
        static int give(TileEntity te, EnumFacing from, int amount) {
            if (te instanceof cofh.api.energy.IEnergyReceiver) {
                cofh.api.energy.IEnergyReceiver r = (cofh.api.energy.IEnergyReceiver) te;
                if (r.canConnectEnergy(from)) return Math.max(0, r.receiveEnergy(from, amount, false));
            }
            return 0;
        }
    }
}

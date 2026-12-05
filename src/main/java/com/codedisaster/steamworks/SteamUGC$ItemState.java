package com.codedisaster.steamworks;

import java.util.Collection;
import java.util.EnumSet;

public enum SteamUGC$ItemState {
   None(0),
   Subscribed(1),
   LegacyItem(2),
   Installed(4),
   NeedsUpdate(8),
   Downloading(16),
   DownloadPending(32);

   private final int bits;
   private static final SteamUGC$ItemState[] values = values();

   SteamUGC$ItemState(int var3) {
      this.bits = var3;
   }

   static Collection fromBits(int var0) {
      EnumSet var1 = EnumSet.noneOf(SteamUGC$ItemState.class);

      for (SteamUGC$ItemState var5 : values) {
         if ((var0 & var5.bits) == var5.bits) {
            var1.add(var5);
         }
      }

      return var1;
   }
}

package com.codedisaster.steamworks;

public enum SteamUniverse {
   Invalid(0),
   Public(1),
   Beta(2),
   Internal(3),
   Dev(4);

   private final int value;
   private static final SteamUniverse[] values = values();

   SteamUniverse(int var3) {
      this.value = var3;
   }

   static SteamUniverse byValue(int var0) {
      for (SteamUniverse var4 : values) {
         if (var4.value == var0) {
            return var4;
         }
      }

      return Invalid;
   }
}

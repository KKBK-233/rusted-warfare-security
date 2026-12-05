package com.codedisaster.steamworks;

public enum SteamUtils$SteamAPICallFailure {
   None(-1),
   SteamGone(0),
   NetworkFailure(1),
   InvalidHandle(2),
   MismatchedCallback(3);

   private final int code;
   private static final SteamUtils$SteamAPICallFailure[] values = values();

   SteamUtils$SteamAPICallFailure(int var3) {
      this.code = var3;
   }

   static SteamUtils$SteamAPICallFailure byValue(int var0) {
      for (SteamUtils$SteamAPICallFailure var4 : values) {
         if (var4.code == var0) {
            return var4;
         }
      }

      return None;
   }
}

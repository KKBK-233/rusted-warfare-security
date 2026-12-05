package com.codedisaster.steamworks;

public enum SteamMatchmaking$LobbyComparison {
   EqualToOrLessThan(-2),
   LessThan(-1),
   Equal(0),
   GreaterThan(1),
   EqualToOrGreaterThan(2),
   NotEqual(3);

   private final int value;

   SteamMatchmaking$LobbyComparison(int var3) {
      this.value = var3;
   }
}

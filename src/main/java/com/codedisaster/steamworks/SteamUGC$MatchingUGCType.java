package com.codedisaster.steamworks;

public enum SteamUGC$MatchingUGCType {
   Items(0),
   ItemsMtx(1),
   ItemsReadyToUse(2),
   Collections(3),
   Artwork(4),
   Videos(5),
   Screenshots(6),
   AllGuides(7),
   WebGuides(8),
   IntegratedGuides(9),
   UsableInGame(10),
   ControllerBindings(11),
   GameManagedItems(12),
   All(-1);

   private final int value;

   SteamUGC$MatchingUGCType(int var3) {
      this.value = var3;
   }
}

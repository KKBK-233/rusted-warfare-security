package com.codedisaster.steamworks;

import java.util.Collection;

public enum SteamFriends$FriendFlags {
   None(0),
   Blocked(1),
   FriendshipRequested(2),
   Immediate(4),
   ClanMember(8),
   OnGameServer(16),
   RequestingFriendship(128),
   RequestingInfo(256),
   Ignored(512),
   IgnoredFriend(1024),
   ChatMember(4096),
   All(65535);

   private final int bits;

   SteamFriends$FriendFlags(int var3) {
      this.bits = var3;
   }

   static int asBits(Collection var0) {
      int var1 = 0;

      for (SteamFriends$FriendFlags var3 : var0) {
         var1 |= var3.bits;
      }

      return var1;
   }
}

package com.codedisaster.steamworks;

public enum SteamMatchmaking$ChatRoomEnterResponse {
   Success(1),
   DoesntExist(2),
   NotAllowed(3),
   Full(4),
   Error(5),
   Banned(6),
   Limited(7),
   ClanDisabled(8),
   CommunityBan(9),
   MemberBlockedYou(10),
   YouBlockedMember(11);

   private final int code;
   private static final SteamMatchmaking$ChatRoomEnterResponse[] values = values();

   SteamMatchmaking$ChatRoomEnterResponse(int var3) {
      this.code = var3;
   }

   static SteamMatchmaking$ChatRoomEnterResponse byCode(int var0) {
      for (SteamMatchmaking$ChatRoomEnterResponse var4 : values) {
         if (var4.code == var0) {
            return var4;
         }
      }

      return Error;
   }
}

package com.codedisaster.steamworks;

public enum SteamMatchmaking$ChatEntryType {
   Invalid(0),
   ChatMsg(1),
   Typing(2),
   InviteGame(3),
   Emote(4),
   LeftConversation(6),
   Entered(7),
   WasKicked(8),
   WasBanned(9),
   Disconnected(10),
   HistoricalChat(11),
   Reserved1(12),
   Reserved2(13),
   LinkBlocked(14);

   private final int code;
   private static final SteamMatchmaking$ChatEntryType[] values = values();

   SteamMatchmaking$ChatEntryType(int var3) {
      this.code = var3;
   }

   static SteamMatchmaking$ChatEntryType byCode(int var0) {
      for (SteamMatchmaking$ChatEntryType var4 : values) {
         if (var4.code == var0) {
            return var4;
         }
      }

      return Invalid;
   }
}

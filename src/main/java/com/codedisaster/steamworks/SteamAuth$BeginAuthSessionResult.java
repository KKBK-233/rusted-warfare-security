package com.codedisaster.steamworks;

public enum SteamAuth$BeginAuthSessionResult {
   OK,
   InvalidTicket,
   DuplicateRequest,
   InvalidVersion,
   GameMismatch,
   ExpiredTicket;

   private static final SteamAuth$BeginAuthSessionResult[] values = values();

   static SteamAuth$BeginAuthSessionResult byOrdinal(int var0) {
      return values[var0];
   }
}

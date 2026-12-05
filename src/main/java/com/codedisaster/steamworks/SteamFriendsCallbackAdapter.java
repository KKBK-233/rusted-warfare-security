package com.codedisaster.steamworks;

class SteamFriendsCallbackAdapter extends SteamCallbackAdapter {
   private static final SteamFriends$PersonaChange[] personaChangeValues = SteamFriends$PersonaChange.values();

   SteamFriendsCallbackAdapter(SteamFriendsCallback var1) {
      super(var1);
   }

   void onSetPersonaNameResponse(boolean var1, boolean var2, int var3) {
      ((SteamFriendsCallback)this.callback).onSetPersonaNameResponse(var1, var2, SteamResult.byValue(var3));
   }

   void onPersonaStateChange(long var1, int var3) {
      SteamID var4 = new SteamID(var1);

      for (SteamFriends$PersonaChange var8 : personaChangeValues) {
         if (SteamFriends$PersonaChange.isSet(var8, var3)) {
            ((SteamFriendsCallback)this.callback).onPersonaStateChange(var4, var8);
         }
      }
   }

   void onGameOverlayActivated(boolean var1) {
      ((SteamFriendsCallback)this.callback).onGameOverlayActivated(var1);
   }

   void onGameLobbyJoinRequested(long var1, long var3) {
      ((SteamFriendsCallback)this.callback).onGameLobbyJoinRequested(new SteamID(var1), new SteamID(var3));
   }

   void onAvatarImageLoaded(long var1, int var3, int var4, int var5) {
      ((SteamFriendsCallback)this.callback).onAvatarImageLoaded(new SteamID(var1), var3, var4, var5);
   }

   void onFriendRichPresenceUpdate(long var1, int var3) {
      ((SteamFriendsCallback)this.callback).onFriendRichPresenceUpdate(new SteamID(var1), var3);
   }

   void onGameRichPresenceJoinRequested(long var1, String var3) {
      ((SteamFriendsCallback)this.callback).onGameRichPresenceJoinRequested(new SteamID(var1), var3);
   }
}

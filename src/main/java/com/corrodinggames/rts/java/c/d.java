package com.corrodinggames.rts.java.c;

import com.codedisaster.steamworks.SteamFriends$PersonaChange;
import com.codedisaster.steamworks.SteamFriendsCallback;
import com.codedisaster.steamworks.SteamID;
import com.codedisaster.steamworks.SteamResult;

public class d implements SteamFriendsCallback {
   b a;

   public d(b var1) {
      this.a = var1;
   }

   @Override
   public void onSetPersonaNameResponse(boolean var1, boolean var2, SteamResult var3) {
   }

   @Override
   public void onPersonaStateChange(SteamID var1, SteamFriends$PersonaChange var2) {
   }

   @Override
   public void onGameOverlayActivated(boolean var1) {
      com.corrodinggames.rts.gameFramework.l.e("onGameOverlayActivated");
   }

   @Override
   public void onGameLobbyJoinRequested(SteamID var1, SteamID var2) {
   }

   @Override
   public void onAvatarImageLoaded(SteamID var1, int var2, int var3, int var4) {
   }

   @Override
   public void onFriendRichPresenceUpdate(SteamID var1, int var2) {
   }

   @Override
   public void onGameRichPresenceJoinRequested(SteamID var1, String var2) {
   }
}

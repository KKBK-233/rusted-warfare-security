package com.codedisaster.steamworks;

public enum SteamFriends$OverlayToUserDialog {
   SteamID("steamid"),
   Chat("chat"),
   JoinTrade("jointrade"),
   Stats("stats"),
   Achievements("achievements"),
   FriendAdd("friendadd"),
   FriendRemove("friendremove"),
   FriendRequestAccept("friendrequestaccept"),
   FriendRequestIgnore("friendrequestignore");

   private final String id;

   SteamFriends$OverlayToUserDialog(String var3) {
      this.id = var3;
   }
}

package com.corrodinggames.rts.appFramework;

import android.net.Uri;

public class s extends b {
   boolean c = true;
   static boolean d = false;
   int[] e = new int[]{100, 250, 500, 1000, 2000, 5000, 10000};
   d f = new s$1(this);

   public void l() {
      String var1 = "rustedWarfare".replace("//", "%2F");
      Uri var2 = Uri.parse("content://com.android.externalstorage.documents/document/primary%3A" + var1);
      com.corrodinggames.rts.appFramework.c.a(this, 9, true, "Select a Rusted Warfare Folder to use", var2);
   }
}

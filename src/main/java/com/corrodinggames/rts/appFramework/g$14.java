package com.corrodinggames.rts.appFramework;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;

class g$14 implements OnClickListener {
   g$14(g var1) {
      this.a = var1;
   }

   public void onClick(DialogInterface var1, int var2) {
      com.corrodinggames.rts.gameFramework.l.e("Returning to battleroom clicked.");
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      var3.bX.ag();
      var3.bS.u = false;
   }
}

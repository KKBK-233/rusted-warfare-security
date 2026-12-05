package com.corrodinggames.rts.appFramework;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;

class g$4$1 implements OnClickListener {
   g$4$1(g$4 var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   public void onClick(DialogInterface var1, int var2) {
      g.b(this.b.c, this.a);
   }
}

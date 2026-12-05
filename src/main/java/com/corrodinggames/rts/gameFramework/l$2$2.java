package com.corrodinggames.rts.gameFramework;

import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;

class l$2$2 implements OnCancelListener {
   l$2$2(l$2 var1) {
      this.a = var1;
   }

   public void onCancel(DialogInterface var1) {
      this.a.a.bp = false;
   }
}

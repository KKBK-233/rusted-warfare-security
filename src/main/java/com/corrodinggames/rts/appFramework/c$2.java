package com.corrodinggames.rts.appFramework;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnClickListener;

final class c$2 implements OnClickListener {
   c$2(Activity var1, com.corrodinggames.rts.gameFramework.l var2, Runnable var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public void onClick(DialogInterface var1, int var2) {
      com.corrodinggames.rts.gameFramework.e.b var3 = com.corrodinggames.rts.gameFramework.e.a.a(true);
      if (!var3.b) {
         com.corrodinggames.rts.gameFramework.l.e("Storage setup: Not using SAF, not showing setup folder popup");
         boolean var7 = com.corrodinggames.rts.appFramework.c.b(this.a);
         if (var7) {
            this.b.bQ.storageType = 2;
            this.b.bQ.hasSelectedAStorageType = true;
            com.corrodinggames.rts.gameFramework.e.a.b();
            this.b.bQ.save();
         }
      } else if (this.a instanceof s) {
         com.corrodinggames.rts.gameFramework.l.e("Storage setup: Already on settings page");
         s var6 = (s)this.a;
         var6.l();
      } else {
         Intent var4 = new Intent(this.a, s.class);
         var4.putExtra("mode", "setupExternalFolder");
         com.corrodinggames.rts.appFramework.c.a(var4);
         this.a.a(var4);
         if (this.a instanceof b) {
            if (this.c != null) {
               c$2$1 var5 = new c$2$1(this);
               ((b)this.a).a(var5);
            }
         } else {
            com.corrodinggames.rts.gameFramework.l.b("context not instance CommonActivity");
         }
      }
   }
}

package com.corrodinggames.rts.appFramework;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;

public class p extends b {
   static p c;
   final Handler d;
   private Runnable e;

   public static void l() {
      if (c != null) {
         c.d.a(c.e);
      }
   }

   public static ArrayList m() {
      synchronized (com.corrodinggames.rts.gameFramework.j.n.f) {
         com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
         ArrayList var2 = new ArrayList();

         for (com.corrodinggames.rts.gameFramework.j.g var4 : var1.bX.bi) {
            var2.add(var4);
         }

         Collections.sort(var2, new p$1());
         return var2;
      }
   }
}

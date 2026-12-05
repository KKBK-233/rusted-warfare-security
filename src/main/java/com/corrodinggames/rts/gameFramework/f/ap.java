package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ap {
   private com.corrodinggames.rts.gameFramework.l a;
   private Paint b;
   private ArrayList c = new ArrayList();

   public strictfp ap(com.corrodinggames.rts.gameFramework.l var1) {
      this.a = var1;
      this.a();
   }

   public strictfp void a() {
      this.b = new Paint();
      this.b.a(255, 255, 255, 255);
      this.b.a(true);
      this.b.c(true);
      this.b.a(Typeface.a(Typeface.c, 1));
      this.a.a(this.b, 14.0F);
   }

   public strictfp synchronized void b() {
      this.c.clear();
   }

   public strictfp synchronized void a(com.corrodinggames.rts.game.units.am var1) {
      ar var2 = new ar(var1.eo, var1.ep, var1.r());
      var2.c = com.corrodinggames.rts.gameFramework.l.V();
      this.a(var2);
   }

   public strictfp synchronized void b(com.corrodinggames.rts.game.units.am var1) {
      at var2 = new at(var1.eo, var1.ep, var1.r());
      var2.c = com.corrodinggames.rts.gameFramework.l.V();
      this.a(var2);
   }

   public strictfp synchronized void c(com.corrodinggames.rts.game.units.am var1) {
      as var2 = new as(var1.eo, var1.ep, var1.bI());
      var2.c = com.corrodinggames.rts.gameFramework.l.V();
      this.a(var2);
   }

   public strictfp synchronized void a(String var1) {
      aq var2 = new aq(var1);
      var2.c = com.corrodinggames.rts.gameFramework.l.V();
      this.a(var2);
   }

   public strictfp synchronized void a(String var1, int var2) {
      aq var3 = new aq(var1);
      var3.c = com.corrodinggames.rts.gameFramework.l.V();
      var3.d = var2;
      var3.i = true;
      this.a(var3);
   }

   private strictfp void a(au var1) {
      boolean var2 = false;

      for (au var4 : this.c) {
         if (var4.a(var1)) {
            var4.b(var1);
            var2 = true;
            break;
         }
      }

      if (var2) {
         Collections.sort(this.c);
      } else {
         this.c.add(0, var1);
      }
   }

   public strictfp synchronized void a(float var1) {
      this.c();
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      int var3 = (int)(var2.cm - 130.0F * var2.cj);
      byte var4 = 20;
      int var5 = (int)(20.0F * var2.cj);

      for (au var7 : this.c) {
         String var8 = var7.a();
         if (var2.bQ.showWarLogOnScreen || var7.i) {
            if (var7.c + var7.d < System.currentTimeMillis()) {
               break;
            }

            if (var7.h) {
               this.b.a(255, 160, 160, 160);
            } else {
               this.b.a(255, 255, 255, 255);
            }

            var2.bO.a(var8, var4, var3, this.b);
            var3 -= var5;
         }
      }
   }

   public strictfp synchronized void c() {
      Iterator var1 = this.c.iterator();

      while (var1.hasNext()) {
         au var2 = (au)var1.next();
         if (var2.c + 20000L < System.currentTimeMillis()) {
            var1.remove();
         }
      }
   }

   public strictfp synchronized void d() {
      if (!this.c.isEmpty()) {
         for (au var2 : this.c) {
            if (!var2.h) {
               var2.h = true;
               this.a.b(var2.e, var2.f);
               break;
            }
         }
      }
   }
}

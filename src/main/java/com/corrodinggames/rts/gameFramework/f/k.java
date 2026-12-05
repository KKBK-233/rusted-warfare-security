package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.util.ArrayList;

public class k {
   g a;
   com.corrodinggames.rts.gameFramework.l b;
   Paint c;
   Paint d;
   RectF e = new RectF();

   k(com.corrodinggames.rts.gameFramework.l var1, g var2) {
      this.a = var2;
      this.b = var1;
      this.a();
   }

   public void a() {
      this.d = new Paint();
      this.d.a(255, 255, 255, 255);
      this.d.a(true);
      this.d.c(true);
      this.d.a(Typeface.a(Typeface.c, 1));
      this.b.a(this.d, 16.0F);
      this.c = new Paint();
      this.c.a(255, 255, 255, 255);
      this.c.a(true);
      this.c.c(true);
      this.c.a(Typeface.a(Typeface.c, 0));
      this.b.a(this.c, 16.0F);
   }

   public int a(float var1, int var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.g.a var4 = var3.cg;
      if (var4.e() == com.corrodinggames.rts.gameFramework.g.f.a) {
         return var2;
      }

      ArrayList var5 = var4.d();
      ArrayList var6 = new ArrayList();
      String var7 = var4.e().name();
      var7 = com.corrodinggames.rts.gameFramework.h.a.a("gui.leaderboard.type." + var7);
      l var8 = new l("", this.c, var7, this.d);
      var6.add(var8);
      int var9 = var2;
      byte var10 = 6;
      int var11 = (int)(var3.cl - var3.cq) - var10;
      int var12 = (int)(20.0F * var3.cj);

      for (com.corrodinggames.rts.gameFramework.g.d var14 : var5) {
         Paint var15 = var14.a() ? this.d : this.c;
         l var16 = new l(var4.a(var14), this.d, " " + var14.b(), var15);
         var16.g = var14.c();
         var16.c = var14.d();
         var6.add(var16);
      }

      float var20 = var3.bO.b(var7, this.c);
      float var22 = 0.0F;

      for (l var26 : var6) {
         if (var26.d > var22) {
            var22 = var26.d;
         }
      }

      for (l var27 : var6) {
         if (com.corrodinggames.rts.gameFramework.f.c(var27.d - var22) < 40.0F) {
            var27.d = var22;
         }

         float var17 = var27.d + var27.h;
         if (var17 > var20) {
            var20 = var17;
         }
      }

      var20 = com.corrodinggames.rts.gameFramework.f.e(var20 / 20.0F) * 20.0F;
      var11 -= (int)(var20 + 0.5F);
      this.e.a = var11 - var10;
      this.e.c = var11 + var10 + var20;
      this.e.b = var9 - var10 - var12;
      this.e.d = var9 + var10 + (var6.size() - 1) * var12;
      com.corrodinggames.rts.gameFramework.m.ag var25 = new com.corrodinggames.rts.gameFramework.m.ag();
      var25.b(Color.a(100, 0, 0, 0));
      var25.a(Paint$Style.c);
      var3.bO.a(this.e, var25);

      for (int var28 = 0; var28 < var6.size(); var28++) {
         l var29 = (l)var6.get(var28);
         var29.a.b(var29.c);
         var3.bO.a(var29.b, var11, var9, var29.a);
         var29.e.b(var29.g);
         var3.bO.a(var29.f, var11 + var29.d, var9, var29.e);
         var9 += var12;
      }

      return var9 + var12;
   }
}

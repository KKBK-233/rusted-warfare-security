package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Rect;

public class aj {
   com.corrodinggames.rts.gameFramework.utility.m a;
   Rect b;
   Paint c;
   Paint d;

   public void a(float var1, float var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      int var4 = 0;
      int var5 = com.corrodinggames.rts.gameFramework.f.d.a(this.c);

      for (ak var7 : this.a) {
         int var8 = 0;
         af var9 = null;

         for (af var11 : var7.a) {
            if (var9 != null) {
               var8 += var9.a(this.c);
            }

            int var12 = (int)(var1 + var8 + this.b.d());
            var12 -= var7.b / 2;
            int var13 = (int)(var2 + this.b.b + var5 / 2 + var4 * var5);
            if (!(var11 instanceof ai)) {
               if (var11 instanceof ah) {
                  ah var14 = (ah)var11;
                  com.corrodinggames.rts.gameFramework.m.e var15 = var14.a;
                  var3.bO.a(var15, var12, var13 - var15.q * var14.b, ae.c, 0.0F, var14.b);
               }

               var9 = var11;
            } else {
               ai var17 = (ai)var11;
               Paint var18 = var17.b(this.c);
               var3.bO.a(var17.d, var12, var13, var18);
               var9 = var11;
            }
         }

         var4++;
      }
   }
}

package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.n;

public enum f {
   a,
   b,
   c,
   d,
   e,
   f;

   public int a(n var1) {
      switch (this) {
         case a:
         default:
            return 0;
         case b:
            int var2 = var1.v();

            for (com.corrodinggames.rts.game.units.custom.e.a var5 : com.corrodinggames.rts.game.units.custom.e.a.f()) {
               if (var5.d()) {
                  float var6 = var5.b();
                  if (var6 != 0.0F) {
                     var2 = (int)(var2 + var6 * var1.b(var5));
                  }
               }
            }

            return var2;
         case c:
            return var1.T.n;
         case d:
            return var1.T.o;
         case e:
            return var1.T.n + var1.T.o;
         case f:
            return (int)var1.o;
      }
   }
}

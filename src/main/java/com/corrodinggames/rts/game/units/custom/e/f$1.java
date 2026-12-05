package com.corrodinggames.rts.game.units.custom.e;

import java.util.Comparator;

class f$1 implements Comparator {
   strictfp f$1(f var1) {
      this.a = var1;
   }

   public strictfp int a(e var1, e var2) {
      return var1.a != null && var2.a != null ? Float.compare(var1.a.x, var2.a.x) : 0;
   }
}

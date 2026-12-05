package com.corrodinggames.rts.game.units.custom;

import java.util.Comparator;

class q implements Comparator {
   public strictfp q() {
   }

   public strictfp int a(l var1, l var2) {
      return var1.M != null && var2.M != null ? var1.M.compareTo(var2.M) : 0;
   }
}

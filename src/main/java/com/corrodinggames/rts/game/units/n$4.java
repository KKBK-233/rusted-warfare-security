package com.corrodinggames.rts.game.units;

enum n$4 {
   @Override
   public boolean a(as var1) {
      if (var1 == null) {
         return false;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.custom.l) {
         com.corrodinggames.rts.game.units.custom.l var2 = (com.corrodinggames.rts.game.units.custom.l)var1;
         if (var2.J == null) {
            return false;
         }

         h var3 = h.L();
         return var3 == null || var3.E == null || var2.J == var3.E;
      } else {
         return false;
      }
   }
}

package com.corrodinggames.rts.game.units;

enum o$2 {
   @Override
   public boolean a(as var1) {
      if (var1 == null) {
         return false;
      }

      am var2 = am.c(var1);
      return !var2.bO() && !var1.j() ? var2.h() == ao.d : false;
   }
}

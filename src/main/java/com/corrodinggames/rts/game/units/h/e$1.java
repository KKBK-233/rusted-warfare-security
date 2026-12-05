package com.corrodinggames.rts.game.units.h;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.a.x;

final class e$1 extends x {
   e$1(int var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "-Surface unit. Allows it to fire missiles";
   }

   @Override
   public String b() {
      return "Surface";
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return !((e)var1).a;
   }
}

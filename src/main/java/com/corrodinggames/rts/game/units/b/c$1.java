package com.corrodinggames.rts.game.units.b;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.a.x;

final class c$1 extends x {
   c$1(int var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "-Surface unit.";
   }

   @Override
   public String b() {
      return "Fly";
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return !((c)var1).r;
   }
}

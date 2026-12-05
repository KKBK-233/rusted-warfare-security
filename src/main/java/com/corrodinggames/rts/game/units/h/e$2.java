package com.corrodinggames.rts.game.units.h;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.a.x;

final class e$2 extends x {
   e$2(int var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "-Dive unit underwater. Evades most attacks";
   }

   @Override
   public String b() {
      return "Dive";
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return ((e)var1).a;
   }
}

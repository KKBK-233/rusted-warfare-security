package com.corrodinggames.rts.game.units.b;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.a.x;

final class c$2 extends x {
   c$2(int var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "-Dive unit underwater.";
   }

   @Override
   public String b() {
      return "Dive";
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return ((c)var1).r && ((y)var1).cJ();
   }
}

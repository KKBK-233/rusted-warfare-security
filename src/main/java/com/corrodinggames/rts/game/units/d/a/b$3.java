package com.corrodinggames.rts.game.units.d.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.a.t;
import com.corrodinggames.rts.game.units.a.w;

final class b$3 extends w {
   b$3(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "-Large increase in range";
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeToArtillery");
   }

   @Override
   public int c() {
      return 1600;
   }

   @Override
   public float K() {
      return 4.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      b var3 = (b)var1;
      return var3.M() == 1 && var3.a(s.i, var2) <= 0 ? super.a(var1, var2) : false;
   }

   @Override
   public boolean b(am var1) {
      b var2 = (b)var1;
      return var2.M() == 1;
   }

   public ar L() {
      return null;
   }

   @Override
   public t f() {
      return t.c;
   }

   @Override
   public void f(am var1) {
      b var2 = (b)var1;
      var2.b(com.corrodinggames.rts.game.units.d.a.b.w);
      com.corrodinggames.rts.game.units.d.a.b.c(var2);
   }
}

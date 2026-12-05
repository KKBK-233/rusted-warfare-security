package com.corrodinggames.rts.game.units.d.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.a.t;
import com.corrodinggames.rts.game.units.a.w;

final class b$4 extends w {
   b$4(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "-Short range area affect\n-Adds self-repair";
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeToFlamethrower");
   }

   @Override
   public int c() {
      return 700;
   }

   @Override
   public float K() {
      return 0.002F;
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
      var2.b(com.corrodinggames.rts.game.units.d.a.b.x);
      com.corrodinggames.rts.game.units.d.a.b.d(var2);
   }
}

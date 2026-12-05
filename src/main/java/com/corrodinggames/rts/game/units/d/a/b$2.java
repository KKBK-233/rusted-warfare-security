package com.corrodinggames.rts.game.units.d.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.a.t;
import com.corrodinggames.rts.game.units.a.w;

final class b$2 extends w {
   b$2(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "-Extra attack damage, and range.\n-Large amount of HP\n-Self repair";
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeToGunT3");
   }

   @Override
   public int c() {
      return 11000;
   }

   @Override
   public float K() {
      return 3.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      b var3 = (b)var1;
      return var3.a(s.i, var2) > 0 ? false : super.a(var1, var2);
   }

   @Override
   public boolean b(am var1) {
      b var2 = (b)var1;
      return var2.l instanceof f;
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
      var2.b(com.corrodinggames.rts.game.units.d.a.b.v);
      com.corrodinggames.rts.game.units.d.a.b.b(var2);
   }
}

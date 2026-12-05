package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class f$1 extends com.corrodinggames.rts.game.units.a.w {
   f$1(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "-Allows factory to build Tech 2 units";
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeT2");
   }

   @Override
   public int c() {
      return 1500;
   }

   @Override
   public float K() {
      return 5.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      f var3 = (f)var1;
      return !var3.f && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

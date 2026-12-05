package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class v$1 extends com.corrodinggames.rts.game.units.a.w {
   v$1(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.supplyDepot.upgrade.description");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.supplyDepot.upgrade.name");
   }

   @Override
   public int c() {
      return 1000;
   }

   @Override
   public float K() {
      return 4.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      v var3 = (v)var1;
      return var3.f == 1 && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

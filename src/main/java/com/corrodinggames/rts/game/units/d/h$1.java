package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class h$1 extends com.corrodinggames.rts.game.units.a.w {
   h$1(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.fabricator.upgrade.description");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.fabricator.upgrade.name");
   }

   @Override
   public int c() {
      return ar.J.c(2);
   }

   @Override
   public float K() {
      return 3.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      h var3 = (h)var1;
      return var3.r == 1 && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   @Override
   public boolean b(am var1) {
      h var2 = (h)var1;
      return var2.r == 1;
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

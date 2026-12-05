package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class h$2 extends com.corrodinggames.rts.game.units.a.w {
   h$2(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.fabricator.upgrade.descriptionT3");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.fabricator.upgrade.nameT3");
   }

   @Override
   public int c() {
      return ar.J.c(3);
   }

   @Override
   public float K() {
      return 2.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      h var3 = (h)var1;
      return var3.r == 2 && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   @Override
   public boolean b(am var1) {
      h var2 = (h)var1;
      return var2.r == 2;
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

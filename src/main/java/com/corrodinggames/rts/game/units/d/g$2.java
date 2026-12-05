package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class g$2 extends com.corrodinggames.rts.game.units.a.w {
   g$2(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("units.extractor.upgrade.descriptionT3");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeT3");
   }

   @Override
   public int c() {
      return ar.a.c(3);
   }

   @Override
   public float K() {
      return 3.0E-4F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      g var3 = (g)var1;
      return var3.b == 2 && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

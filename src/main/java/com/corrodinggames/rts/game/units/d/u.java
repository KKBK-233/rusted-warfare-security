package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

class u extends com.corrodinggames.rts.game.units.a.w {
   public strictfp u() {
      super(t.g.a());
   }

   @Override
   public strictfp boolean g() {
      return false;
   }

   @Override
   public strictfp String a() {
      return "-Allows factory to build Tech 2 units";
   }

   @Override
   public strictfp String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.upgradeT2");
   }

   @Override
   public strictfp int c() {
      return ar.d.c(2);
   }

   @Override
   public strictfp float K() {
      return 4.0E-4F;
   }

   @Override
   public strictfp boolean a(am var1, boolean var2) {
      t var3 = (t)var1;
      return var3.r == 1 && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   @Override
   public strictfp boolean b(am var1) {
      t var2 = (t)var1;
      return var2.r == 1;
   }

   public strictfp ar L() {
      return null;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.c;
   }
}

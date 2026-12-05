package com.corrodinggames.rts.game.units;

class l extends com.corrodinggames.rts.game.units.a.x {
   boolean a;
   boolean b;

   public strictfp l(boolean var1, boolean var2) {
      super("changeTypeFilter" + var1 + "d:" + var2);
      this.a = var1;
      this.b = var2;
   }

   @Override
   public strictfp boolean b(am var1) {
      h var2 = com.corrodinggames.rts.game.units.h.L();
      return var2 != null ? var2.G == n.b : true;
   }

   @Override
   public strictfp String b() {
      if (this.b) {
         h var1 = com.corrodinggames.rts.game.units.h.L();
         if (var1 != null) {
            return var1.F != null ? var1.F.a() : "All types";
         } else {
            return "Type Filter";
         }
      } else {
         return this.a ? "<- Set type" : "Set type ->";
      }
   }

   @Override
   public strictfp String d() {
      if (!this.b) {
         return this.a ? "<-" : "->";
      } else {
         h var1 = com.corrodinggames.rts.game.units.h.L();
         if (var1 == null) {
            return "NA";
         } else {
            return var1.F == null ? "All mods" : var1.F.a();
         }
      }
   }

   @Override
   public strictfp String a() {
      return "Change filtered type";
   }

   @Override
   public strictfp float l() {
      return !com.corrodinggames.rts.gameFramework.f.g.bP ? 0.8F : 0.5F;
   }

   @Override
   public strictfp int m() {
      return this.b ? 2 : 4;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.t f() {
      return this.b ? com.corrodinggames.rts.game.units.a.t.g : super.f();
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.u e() {
      return this.b ? com.corrodinggames.rts.game.units.a.u.i : super.e();
   }
}

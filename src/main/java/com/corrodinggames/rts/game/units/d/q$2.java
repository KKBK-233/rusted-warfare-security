package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class q$2 extends com.corrodinggames.rts.game.units.a.w {
   q$2(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.buildNuke.description");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.buildNuke");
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
      q var3 = (q)var1;
      float var4 = var3.c + var3.a(this.N(), var2);
      return var4 >= 4.0F ? false : super.a(var1, var2);
   }

   public ar L() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.d;
   }
}

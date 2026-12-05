package com.corrodinggames.rts.game.units;

final class h$1 extends com.corrodinggames.rts.game.units.a.s {
   h$1(String var1) {
      super(var1);
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return !com.corrodinggames.rts.game.units.h.w();
   }

   @Override
   public String a() {
      return "Reload all unit data from disk (for modding)";
   }

   @Override
   public String b() {
      return "Reload units";
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   public ar g_() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.u e() {
      return com.corrodinggames.rts.game.units.a.u.a;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.f;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public boolean h() {
      return true;
   }
}

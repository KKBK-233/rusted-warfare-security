package com.corrodinggames.rts.game.units;

final class h$12 extends com.corrodinggames.rts.game.units.a.s {
   h$12(String var1) {
      super(var1);
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return !com.corrodinggames.rts.game.units.h.w();
   }

   @Override
   public String a() {
      return "Reload data only for active units on map (for modding). This is a faster than reload but will be incomplete.";
   }

   @Override
   public String b() {
      return "Quick reload";
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   public ar k() {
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

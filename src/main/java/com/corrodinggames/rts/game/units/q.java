package com.corrodinggames.rts.game.units;

class q extends com.corrodinggames.rts.game.units.a.s {
   r a;

   public q(r var1) {
      super("SetTerrainType" + var1.ordinal());
      this.a = var1;
   }

   @Override
   public boolean b(am var1) {
      h var2 = com.corrodinggames.rts.game.units.h.L();
      return var2 != null ? var2.G == n.c : true;
   }

   @Override
   public String a() {
      return "Set terrain type to: " + this.a.name();
   }

   @Override
   public String b() {
      return "Set " + this.a.name();
   }

   @Override
   public boolean h_() {
      return false;
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   public ar n() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.u e() {
      return com.corrodinggames.rts.game.units.a.u.g;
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
   public boolean a(am var1, boolean var2) {
      return true;
   }

   @Override
   public boolean h() {
      return true;
   }

   @Override
   public boolean o() {
      return true;
   }

   @Override
   public boolean a(float var1, float var2) {
      return true;
   }

   @Override
   public boolean p() {
      return true;
   }
}

package com.corrodinggames.rts.game.units;

enum ar$43 {
   @Override
   public boolean j() {
      return true;
   }

   @Override
   public boolean C() {
      return true;
   }

   @Override
   public am a(boolean var1) {
      com.corrodinggames.rts.game.units.d.a.b var2 = new com.corrodinggames.rts.game.units.d.a.b(var1);
      var2.a_("gunT3");
      return var2;
   }

   @Override
   public void b() {
   }

   @Override
   public int c() {
      return ar.f.c() + com.corrodinggames.rts.game.units.d.a.b.dL.c() + com.corrodinggames.rts.game.units.d.a.b.dM.c();
   }

   @Override
   public float D() {
      return 3.0E-4F;
   }
}

package com.corrodinggames.rts.game.units;

enum ar$18 {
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
      return new com.corrodinggames.rts.game.units.d.p(var1);
   }

   @Override
   public void b() {
      com.corrodinggames.rts.game.units.d.p.b();
   }

   @Override
   public int c() {
      return 1200;
   }

   @Override
   public int c(int var1) {
      return var1 == 2 ? 2000 : 0;
   }

   @Override
   public float D() {
      return 0.001F;
   }
}

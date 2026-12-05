package com.corrodinggames.rts.game.units;

enum ar$1 {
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
      return new com.corrodinggames.rts.game.units.d.g(var1);
   }

   @Override
   public void b() {
      com.corrodinggames.rts.game.units.d.g.K();
   }

   @Override
   public int c() {
      return 700;
   }

   @Override
   public int c(int var1) {
      if (var1 == 2) {
         return 1200;
      } else {
         return var1 == 3 ? 2500 : 0;
      }
   }

   @Override
   public boolean p() {
      return true;
   }

   @Override
   public float D() {
      return 0.001F;
   }

   @Override
   public int a(am var1) {
      return var1.cJ() ? 110 : 0;
   }
}

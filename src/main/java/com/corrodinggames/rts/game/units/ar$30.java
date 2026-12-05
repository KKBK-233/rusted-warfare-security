package com.corrodinggames.rts.game.units;

enum ar$30 {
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
      return new com.corrodinggames.rts.game.units.d.h(var1);
   }

   @Override
   public void b() {
      com.corrodinggames.rts.game.units.d.h.K();
   }

   @Override
   public int c() {
      return 1500;
   }

   @Override
   public int c(int var1) {
      if (var1 == 2) {
         return 3000;
      } else {
         return var1 == 3 ? 5000 : 0;
      }
   }

   @Override
   public float D() {
      return 6.0E-4F;
   }
}

package com.corrodinggames.rts.game.units;

import java.util.ArrayList;

enum ar$23 {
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
      return new com.corrodinggames.rts.game.units.d.a(var1);
   }

   @Override
   public void b() {
      com.corrodinggames.rts.game.units.d.a.b();
   }

   @Override
   public int c() {
      return 1000;
   }

   @Override
   public int c(int var1) {
      return var1 == 2 ? 1500 : 0;
   }

   @Override
   public float D() {
      return 0.001F;
   }

   @Override
   public void a(ArrayList var1, int var2) {
      com.corrodinggames.rts.game.units.d.a.a(var1, var2);
   }
}

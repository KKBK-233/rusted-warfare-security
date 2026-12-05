package com.corrodinggames.rts.game.units;

import java.util.ArrayList;

enum ar$34 {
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
      return new com.corrodinggames.rts.game.units.d.t(var1);
   }

   @Override
   public void b() {
      com.corrodinggames.rts.game.units.d.t.b();
   }

   @Override
   public int c() {
      return 1000;
   }

   @Override
   public int c(int var1) {
      return var1 == 2 ? 2000 : 0;
   }

   @Override
   public float D() {
      return 7.0E-4F;
   }

   @Override
   public void a(ArrayList var1, int var2) {
      com.corrodinggames.rts.game.units.d.t.a(var1, var2);
   }

   @Override
   public int a(am var1) {
      return 110;
   }
}

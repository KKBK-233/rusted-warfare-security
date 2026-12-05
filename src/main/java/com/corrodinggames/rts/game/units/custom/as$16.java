package com.corrodinggames.rts.game.units.custom;

final class as$16 extends aw {
   as$16(int var1, String var2) {
      super(var1, var2);
   }

   @Override
   public double a(as var1) {
      return var1.g;
   }

   @Override
   public void a(as var1, double var2) {
      var1.g = (int)var2;
   }

   @Override
   public void a(j var1, double var2) {
      super.a(var1, var2);
      var1.cA = (float)var2;
   }
}

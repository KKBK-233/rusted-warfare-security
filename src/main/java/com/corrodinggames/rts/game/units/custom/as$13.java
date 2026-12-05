package com.corrodinggames.rts.game.units.custom;

final class as$13 extends ax {
   as$13(int var1, String var2) {
      super(var1, var2);
   }

   @Override
   public double a(j var1) {
      return var1.cB;
   }

   @Override
   public void b(j var1, double var2) {
      var1.cB = (float)var2;
   }

   @Override
   public void a(j var1, double var2) {
      super.a(var1, var2);
      var1.cB = (float)var2;
   }
}

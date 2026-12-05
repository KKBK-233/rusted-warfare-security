package com.corrodinggames.rts.game.units.custom;

public abstract class aw extends at {
   public aw(int var1, String var2) {
      super(var1, var2);
   }

   @Override
   public double a(j var1, as var2) {
      return this.a(var2);
   }

   @Override
   public void a(j var1, double var2) {
      var1.dJ();
      this.a(var1.y, var2);
   }

   public abstract double a(as var1);

   public abstract void a(as var1, double var2);

   @Override
   public boolean b() {
      return false;
   }
}

package com.corrodinggames.rts.game.units.custom;

public abstract class ax extends at {
   public ax(int var1, String var2) {
      super(var1, var2);
   }

   @Override
   public double a(j var1, as var2) {
      return this.a(var1);
   }

   @Override
   public void a(j var1, double var2) {
      var1.dJ();
      this.b(var1, var2);
   }

   public abstract double a(j var1);

   public abstract void b(j var1, double var2);

   @Override
   public boolean b() {
      return true;
   }
}

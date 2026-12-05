package com.corrodinggames.rts.game.units;

public class aj extends com.corrodinggames.rts.game.units.f.i {
   float a;
   float b;
   public ai c;

   aj() {
   }

   @Override
   public int excludeTeam(y var1) {
      return -2;
   }

   @Override
   public com.corrodinggames.rts.game.n onlyEnemiesOfTeam(y var1) {
      return null;
   }

   @Override
   public void setup(y var1, float var2) {
      this.c = null;
   }

   public void a(float var1, float var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void callback(y var1, float var2, am var3) {
      if (var3 instanceof ai && !var3.bV && var3.c(this.a, this.b, 0.0F)) {
         this.c = (ai)var3;
      }
   }
}

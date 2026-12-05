package com.corrodinggames.rts.gameFramework.f;

class at extends ar {
   public strictfp at(float var1, float var2, com.corrodinggames.rts.game.units.as var3) {
      super(var1, var2, var3);
   }

   @Override
   public strictfp String a() {
      if (this.g == null) {
         this.g = String.format(com.corrodinggames.rts.gameFramework.h.a.a("gui.log.upgradeCompleted"), this.a.e(), this.b);
      }

      return this.g;
   }
}

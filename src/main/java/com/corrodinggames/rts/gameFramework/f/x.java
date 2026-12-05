package com.corrodinggames.rts.gameFramework.f;

public class x extends com.corrodinggames.rts.game.units.x {
   com.corrodinggames.rts.game.units.custom.e.f a = new com.corrodinggames.rts.game.units.custom.e.f();

   public com.corrodinggames.rts.game.units.ar b() {
      return com.corrodinggames.rts.game.units.ar.R;
   }

   public x() {
      super(true);
      this.bX = com.corrodinggames.rts.game.n.i;
   }

   @Override
   public void a(float var1) {
      super.a(var1);
      com.corrodinggames.rts.gameFramework.l.a("PlaceholderUnit was updated");
      this.ci();
   }

   @Override
   public strictfp boolean t() {
      return true;
   }

   @Override
   public strictfp boolean u() {
      return true;
   }

   @Override
   public com.corrodinggames.rts.game.units.custom.e.f df() {
      return this.a;
   }

   public void a(com.corrodinggames.rts.game.units.custom.e.f var1) {
      this.a = var1;
   }
}

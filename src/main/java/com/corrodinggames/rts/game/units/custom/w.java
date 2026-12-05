package com.corrodinggames.rts.game.units.custom;

public class w extends v {
   @Override
   public strictfp void a() {
      if (!this.e) {
         this.d = l.n(this.c);
         if (this.d == null) {
            throw new bo("Could not find customUnit target:" + this.d() + " used on:" + this.a + " in section:" + this.b);
         }
      }
   }

   public strictfp l e() {
      return (l)this.d;
   }
}

package com.corrodinggames.rts.game.units.custom;

public class o {
   String a;
   f b;

   public strictfp o(l var1) {
      this.c = var1;
   }

   public strictfp void a() {
      if (this.a != null && this.b() == null) {
         throw new RuntimeException("Failed to find animation:" + this.a);
      }
   }

   public strictfp f b() {
      if (this.a == null) {
         return null;
      }

      if (this.b != null) {
         return this.b;
      }

      for (f var2 : this.c.dr) {
         if (var2.a.equalsIgnoreCase(this.a)) {
            this.b = var2;
            return var2;
         }
      }

      return null;
   }
}

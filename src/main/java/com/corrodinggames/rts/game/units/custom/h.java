package com.corrodinggames.rts.game.units.custom;

public final class h {
   public final g[] a;

   public h(g[] var1) {
      this.a = var1;
   }

   public boolean a() {
      return this.a.length == 0;
   }

   public boolean a(h var1) {
      if (var1 == null) {
         return this.a();
      }

      if (this.a.length != var1.a.length) {
         return false;
      }

      for (g var5 : this.a) {
         boolean var6 = false;

         for (g var10 : var1.a) {
            if (var5 == var10) {
               var6 = true;
               break;
            }
         }

         if (!var6) {
            return false;
         }
      }

      return true;
   }

   public int b() {
      return this.a.length;
   }

   @Override
   public String toString() {
      String var1 = "";
      boolean var2 = true;

      for (g var6 : this.a) {
         if (!var2) {
            var1 = var1 + ", ";
         }

         var2 = false;
         var1 = var1 + var6.a;
      }

      return "{" + var1 + "}";
   }
}

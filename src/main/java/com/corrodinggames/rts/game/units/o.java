package com.corrodinggames.rts.game.units;

public enum o {
   a,
   b,
   c,
   d,
   e;

   strictfp o() {
   }

   public abstract boolean a(as var1);

   public strictfp String a() {
      return this.name();
   }

   public strictfp o a(boolean var1) {
      return !var1 ? this.a(1, 0) : this.a(-1, 0);
   }

   public strictfp o a(int var1, int var2) {
      int var3 = this.ordinal() + var1;
      var3 %= values().length;
      if (var3 < 0) {
         var3 += values().length;
      }

      o var4 = values()[var3];
      if (!var4.b()) {
         if (var2 > 30) {
            com.corrodinggames.rts.gameFramework.l.e("jumpBy recursion limit hit");
            return var4;
         }

         var4 = var4.a(var1, var2 + 1);
      }

      return var4;
   }

   public strictfp boolean b() {
      return true;
   }
}

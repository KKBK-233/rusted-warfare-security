package com.corrodinggames.rts.game.units.custom.b;

public class e {
   public com.corrodinggames.rts.gameFramework.m.e a;
   public com.corrodinggames.rts.gameFramework.m.e[] b;
   public int c;
   public int d;
   public int e = 1;
   public int f = 1;

   public strictfp void a(d var1) {
      e var2 = this;
      int var3 = var2.a.p;
      int var4 = var2.a.q;
      var2.c = var3;
      var2.d = var4;
      if (var1.K > 0) {
         var2.c = var1.K;
      } else if (var1.J > 0) {
         var2.c = var3 / var1.J;
      }

      if (var1.L > 0) {
         var2.d = var1.L;
      }

      if (var2.c > 0) {
         var2.f = var3 / var2.c;
      }

      if (var2.d > 0) {
         var2.e = var4 / var2.d;
      }

      if (var2.f <= 0) {
         var2.f = 1;
      }

      if (var2.e <= 0) {
         var2.e = 1;
      }
   }
}

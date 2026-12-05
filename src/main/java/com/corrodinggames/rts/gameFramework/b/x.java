package com.corrodinggames.rts.gameFramework.b;

import android.util.Log;

public class x extends b {
   private final boolean m;
   private int n = 3553;
   protected boolean l;

   public x(int var1, int var2, boolean var3) {
      this(var1, var2, var3, 3553);
   }

   public x(int var1, int var2, boolean var3, int var4) {
      this.m = var3;
      this.a(var1, var2);
      this.n = var4;
   }

   @Override
   public void b(k var1) {
      u var2 = var1.a();
      this.a = var2.a();
      if (this.n == 3553) {
         var1.a(this, 6408, 5121, 6408);
      }

      var1.d(this);
      this.b = 1;
      this.a(var1);
   }

   @Override
   protected boolean c(k var1) {
      if (this.i()) {
         return true;
      }

      Log.c("RawTexture", "lost the content due to context change");
      return false;
   }

   @Override
   public int g() {
      return this.n;
   }

   public boolean k() {
      return this.l;
   }

   @Override
   public void b(int var1) {
   }

   @Override
   public int h() {
      return 9729;
   }
}

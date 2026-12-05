package com.corrodinggames.rts.gameFramework.b;

import android.graphics.RectF;

public class ae extends b {
   ad l;
   public float m;
   public float n;
   public int o;
   public int p;

   @Override
   protected boolean c(k var1) {
      return false;
   }

   @Override
   protected int g() {
      return 3553;
   }

   @Override
   public void b(int var1) {
      this.l.b(var1);
   }

   @Override
   public int h() {
      return this.l.h();
   }

   @Override
   public void a(RectF var1) {
      float var2 = this.g;
      float var3 = this.h;
      var1.a = var1.a * var2 + this.m;
      var1.c = var1.c * var2 + this.m;
      var1.b = var1.b * var3 + this.n;
      var1.d = var1.d * var3 + this.n;
   }

   @Override
   public void a(RectF var1, RectF var2) {
   }

   @Override
   public void b(k var1) {
      com.corrodinggames.rts.gameFramework.l.e("SubTexture prepare TODO");
   }
}

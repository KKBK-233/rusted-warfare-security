package com.corrodinggames.rts.gameFramework.b;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;

public class ad extends b {
   int l = 9729;

   public ad(k var1, int var2, int var3) {
      this.a(var2, var3);
      this.a = var1.a().a();
      var1.d(this);
      var1.a(this, 6408, 5121, 6408);
   }

   public void a(k var1, Bitmap var2, int var3, int var4) {
      var1.f();
      int var5 = this.g();
      var1.b(this);
      com.corrodinggames.rts.gameFramework.b.n.q();
      GLUtils.texSubImage2D(var5, 0, var3, var4, var2, 6408, 5121);
   }

   @Override
   protected boolean c(k var1) {
      return false;
   }

   @Override
   public void b(k var1) {
      com.corrodinggames.rts.gameFramework.l.e("BackingTexture prepare TODO");
   }

   @Override
   protected int g() {
      return 3553;
   }

   @Override
   public void b(int var1) {
      if (this.l != var1) {
         int var2 = this.g();
         GLES20.glTexParameterf(var2, 10241, var1);
         GLES20.glTexParameterf(var2, 10240, var1);
         this.l = var1;
      }
   }

   @Override
   public int h() {
      return this.l;
   }
}

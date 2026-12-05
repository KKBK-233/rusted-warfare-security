package com.corrodinggames.rts.java.b;

import com.corrodinggames.rts.java.Main;

public class a extends com.corrodinggames.librocket.a {
   public Main f;
   boolean g = false;

   public static synchronized a p() {
      if (a != null) {
         throw new RuntimeException("CommonGuiEngine already exists");
      }

      a var0 = new a();
      a = var0;
      return var0;
   }

   @Override
   public void g() {
      this.f.i();
   }

   @Override
   public void h() {
      this.f.u = true;
   }

   @Override
   public int i() {
      return this.f.j.e();
   }

   @Override
   public void d(boolean var1) {
      this.f.a(var1);
   }
}

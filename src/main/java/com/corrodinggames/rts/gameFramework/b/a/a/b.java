package com.corrodinggames.rts.gameFramework.b.a.a;

import com.corrodinggames.rts.gameFramework.b.a.f;

public abstract class b {
   private int a;
   private int b;
   private int c;
   private boolean d = false;

   public void a() {
      this.a(null, null, null);
   }

   public void a(String var1, String var2, com.corrodinggames.rts.gameFramework.b.a.a[] var3) {
      this.b = f.a(35633, var1);
      this.c = f.a(35632, var2);
      this.a = f.a(this.b, this.c, var3);
      this.d = true;
   }

   public int b() {
      return this.a;
   }
}

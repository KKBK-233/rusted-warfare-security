package com.corrodinggames.rts.java;

import org.newdawn.slick.Font;

class f {
   int a;
   boolean b;
   boolean c;
   Font d;
   int e;
   String[] f;

   f(e var1) {
      this.g = var1;
      this.f = new String[30];
   }

   public f a() {
      f var1 = new f(this.g);
      var1.a = this.a;
      var1.b = this.b;
      var1.c = this.c;
      return var1;
   }

   @Override
   public String toString() {
      return "FontKey:(size:" + this.a + ",  bold:" + this.b + " fallback:" + this.c + ")";
   }

   boolean a(String var1) {
      if (var1 == null) {
         return true;
      }

      boolean var2 = com.corrodinggames.rts.java.e.a(var1);
      if (!var2) {
         return true;
      }

      for (int var3 = 0; var3 < this.f.length; var3++) {
         String var4 = this.f[var3];
         if (var4 != null && var4.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   void b(String var1) {
      this.f[this.e] = var1;
      this.e++;
      if (this.e >= this.f.length) {
         this.e = 0;
      }
   }
}

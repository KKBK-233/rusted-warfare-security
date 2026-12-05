package com.corrodinggames.rts.gameFramework.k;

public final class e extends j {
   boolean a;
   int b;
   final a c = new a(100);
   final a d = new a(900);

   @Override
   public strictfp void a(n var1) {
      int var2 = var1.c;
      if (var2 <= this.b) {
         if (var2 == this.b) {
            this.c.b(var1);
         } else {
            this.c();
            this.b = var2;
            this.c.a(var1);
         }
      } else {
         this.d.b(var1);
      }
   }

   @Override
   public strictfp n a() {
      long var1 = -1L;

      try {
         if (this.c.b > 0) {
            return this.c.b();
         } else if (this.d.b == 0) {
            this.b = Integer.MAX_VALUE;
            return null;
         } else {
            this.d();
            return this.c.b();
         }
      } finally {
         ;
      }
   }

   @Override
   public strictfp void b() {
      this.a((m)null);
   }

   public strictfp void a(m var1) {
      if (var1 != null) {
         n[] var2 = this.c.a();

         for (int var3 = this.c.b - 1; var3 >= 0; var3--) {
            n var4 = var2[var3];
            var1.a(var4);
         }

         n[] var6 = this.d.a();

         for (int var7 = this.d.b - 1; var7 >= 0; var7--) {
            n var5 = var6[var7];
            var1.a(var5);
         }
      }

      this.c.clear();
      this.d.clear();
      this.b = Integer.MAX_VALUE;
      this.a = true;
   }

   private strictfp void c() {
      n[] var1 = this.c.a();
      int var2 = 0;

      for (int var3 = this.c.b; var2 < var3; var2++) {
         n var4 = var1[var2];
         this.d.a(var4);
      }

      this.c.clear();
   }

   private strictfp void d() {
      long var1 = -1L;
      int var3 = Integer.MAX_VALUE;
      a var4 = this.d;
      n[] var5 = var4.a();

      for (int var6 = var4.b - 1; var6 >= 0; var6--) {
         n var7 = var5[var6];
         int var8 = var7.c;
         if (var8 < var3) {
            var3 = var8;
         }
      }

      for (int var9 = var4.b - 1; var9 >= 0; var9--) {
         n var10 = var5[var9];
         if (var10.c == var3) {
            this.c.a(var10);
            int var11 = var4.b - 1;
            var5[var9] = var5[var11];
            var5[var11] = null;
            var4.b = var11;
         }
      }

      this.b = var3;
   }
}

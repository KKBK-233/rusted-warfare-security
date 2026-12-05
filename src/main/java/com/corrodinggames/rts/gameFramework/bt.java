package com.corrodinggames.rts.gameFramework;

public class bt {
   boolean a = true;
   int b;
   double c;
   double d;
   long e;
   String f;

   public bt(String var1) {
      this.f = var1;
   }

   public bt(String var1, boolean var2) {
      this.f = var1;
      this.a = var2;
   }

   public void a() {
      if (this.a) {
         if (this.e != 0L) {
            this.e = Long.MIN_VALUE;
         } else {
            this.e = br.a();
         }
      }
   }

   public void b() {
      if (this.a) {
         long var1 = br.a();
         double var3 = br.a(this.e, var1);
         this.c += var3;
         this.b++;
         if (var3 > this.d) {
            this.d = var3;
         }

         this.e = 0L;
      }
   }

   public String c() {
      if (!this.a) {
         return "{ Not enabled }";
      }

      String var1 = "{ ";
      if (this.b > 0) {
         var1 = var1 + "#" + this.b + " = ";
         var1 = var1 + "peak:" + com.corrodinggames.rts.gameFramework.f.a(this.d, 2) + "ms ";
         var1 = var1 + "avg:" + com.corrodinggames.rts.gameFramework.f.a(this.c / this.b, 2) + "ms ";
         var1 = var1 + "total:" + com.corrodinggames.rts.gameFramework.f.a(this.c, 2) + "ms ";
      } else {
         var1 = var1 + "#0 = NA";
      }

      return var1 + "}";
   }

   public void d() {
      if (this.a) {
         this.b();
         this.e();
      }
   }

   public void e() {
      if (this.a) {
         if (this.b > 0) {
            l.e(l.a(this.f + " - " + this.c(), "\u001b[36m"));
            this.f();
         }
      }
   }

   public void f() {
      this.b = 0;
      this.c = 0.0;
      this.d = 0.0;
   }
}

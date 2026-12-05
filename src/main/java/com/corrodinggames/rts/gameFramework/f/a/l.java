package com.corrodinggames.rts.gameFramework.f.a;

import android.graphics.PointF;
import android.graphics.RectF;
import com.corrodinggames.rts.gameFramework.m.y;

public abstract class l {
   static final PointF e = new PointF();
   static final RectF f = new RectF();
   float g;
   float h;
   float i = 50.0F;
   float j = 50.0F;
   float k;
   float l;
   float m;
   float n;
   float o;
   float p;
   float q;
   float r;
   boolean s = false;
   boolean t = false;
   boolean u;
   l v;
   com.corrodinggames.rts.gameFramework.utility.m w = new com.corrodinggames.rts.gameFramework.utility.m();
   m x = com.corrodinggames.rts.gameFramework.f.a.m.b;
   float y;
   float z;
   static final PointF A = new PointF();
   k B;

   public String a() {
      return this.getClass().getSimpleName();
   }

   public y d() {
      return com.corrodinggames.rts.gameFramework.l.B().bO;
   }

   public RectF a(RectF var1, float var2, float var3) {
      var1.a = 0.0F + var2;
      var1.b = 0.0F + var3;
      var1.c = 0.0F + this.i + var2;
      var1.d = 0.0F + this.j + var3;
      return var1;
   }

   public RectF a(RectF var1) {
      A.a = this.g;
      A.b = this.h;
      if (this.v != null) {
         this.v.a(A);
      }

      var1.a = 0.0F + A.a;
      var1.b = 0.0F + A.b;
      var1.c = 0.0F + this.i + A.a;
      var1.d = 0.0F + this.j + A.b;
      return var1;
   }

   public void b() {
      for (l var2 : this.w) {
         var2.b();
      }

      this.y = 0.0F;
      this.z = 0.0F;
      if (this.x != com.corrodinggames.rts.gameFramework.f.a.m.a) {
         if (this.x == com.corrodinggames.rts.gameFramework.f.a.m.b) {
            float var5 = 0.0F;
            float var7 = 0.0F;

            for (l var4 : this.w) {
               if (var4.i > var5) {
                  var5 = var4.g();
               }

               var7 += var4.h();
            }

            this.y = var7;
            this.z = var5;
            b(this.z * 0.5F, this.y * 0.5F, this.w);
         } else {
            if (this.x != com.corrodinggames.rts.gameFramework.f.a.m.c) {
               throw new RuntimeException("Unknown layout style:" + this.x);
            }

            float var6 = 0.0F;
            float var8 = 0.0F;

            for (l var10 : this.w) {
               if (var10.j > var6) {
                  var6 = var10.h();
               }

               var8 += var10.g();
            }

            this.y = var6;
            this.z = var8;
            a(this.z * 0.5F, this.y * 0.5F, this.w);
         }
      }

      this.s = false;
   }

   public static void a(float var0, float var1, com.corrodinggames.rts.gameFramework.utility.m var2) {
      float var4 = var1;
      float var5 = 0.0F;

      for (l var7 : var2) {
         var5 += var7.g();
      }

      float var3 = var0 - var5 * 0.5F;

      for (l var11 : var2) {
         var3 += var11.q;
         var11.g = var3;
         var3 += var11.i;
         var3 += var11.r;
         var11.d(var4);
      }
   }

   public static void b(float var0, float var1, com.corrodinggames.rts.gameFramework.utility.m var2) {
      float var3 = var0;
      float var5 = 0.0F;

      for (l var7 : var2) {
         var5 += var7.h();
      }

      float var4 = var1 - var5 * 0.5F;

      for (l var11 : var2) {
         var4 += var11.o;
         var11.h = var4;
         var4 += var11.j;
         var4 += var11.p;
         var11.c(var3);
      }
   }

   public void a(PointF var1) {
      if (this.v != null) {
         this.v.a(var1);
      }

      var1.a = var1.a + this.g;
      var1.b = var1.b + this.h;
   }

   public void a(l var1) {
      var1.b(this);
   }

   public void b(l var1) {
      this.a(var1, false);
   }

   public void a(l var1, boolean var2) {
      if (this.v != var1) {
         if (this.v != null) {
            this.v.w.remove(this);
         }

         this.v = var1;
         if (var1 != null) {
            if (!var2) {
               var1.w.add(this);
            } else {
               var1.w.add(0, this);
            }
         }

         this.e();
      }
   }

   public void e() {
      this.s = true;
      if (this.v != null) {
         this.v.e();
      }
   }

   public void b(float var1) {
      if (this.w.size() > 0) {
         for (l var3 : this.w) {
            var3.b(var1);
         }
      }
   }

   public void f() {
      A.a = this.g;
      A.b = this.h;
      if (this.v != null) {
         this.v.a(A);
      }

      this.a(A.a, A.b);
      if (this.w.size() > 0) {
         for (l var2 : this.w) {
            var2.f();
         }
      }
   }

   public void a(float var1, float var2) {
      if (this.t) {
         y var3 = this.d();
         RectF var4 = this.a(new RectF(), var1, var2);
         com.corrodinggames.rts.gameFramework.f.a.h.m.a(var3, var4);
      }
   }

   public void a(k var1) {
      this.B = var1;
   }

   public boolean a(c var1) {
      if (var1.a() && this.c(var1)) {
         com.corrodinggames.rts.gameFramework.l.e("UI click " + this.a());
         return this.B != null ? this.B.a(var1) : false;
      }

      if (var1.b()) {
         if (this.c(var1)) {
            this.u = true;
         } else {
            this.u = false;
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean b(c var1) {
      if (this.w.size() > 0) {
         for (l var3 : this.w) {
            if (var3.b(var1)) {
               return true;
            }
         }
      }

      return this.a(var1);
   }

   public boolean c(c var1) {
      this.a(f);
      return f.b(var1.a, var1.b);
   }

   public void c(float var1) {
      this.g = var1 - this.i * 0.5F;
   }

   public void d(float var1) {
      this.h = var1 - this.j * 0.5F;
   }

   public void e(float var1) {
      this.o = var1;
      this.p = var1;
      this.q = var1;
      this.r = var1;
   }

   public void f(float var1) {
      this.k = var1;
      this.l = var1;
      this.m = var1;
      this.n = var1;
   }

   public float g() {
      return this.q + this.i + this.r;
   }

   public float h() {
      return this.o + this.j + this.p;
   }

   public void i() {
      this.b((l)null);
   }
}

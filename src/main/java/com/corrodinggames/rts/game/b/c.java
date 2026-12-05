package com.corrodinggames.rts.game.b;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.PorterDuff.Mode;
import com.corrodinggames.rts.gameFramework.br;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.u;
import com.corrodinggames.rts.gameFramework.w;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.m.y;
import com.corrodinggames.rts.gameFramework.m.z;
import java.util.ArrayList;

public final class c {
   int a = 7;
   public com.corrodinggames.rts.gameFramework.m.e b = null;
   public y c = null;
   d[][] d = (d[][])null;
   public ag e = new ag();
   int f;
   int g;
   int h;
   int i;
   int j;
   int k;
   float l;
   float m = 1.0F;
   boolean n;
   Rect o = new Rect();
   int p = 0;

   public strictfp void a() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      float var2 = this.g();
      this.m = var2;
      if (this.m > 1.0F) {
      }

      this.i = (int)(this.h / this.m);
      this.k = (int)(this.j / this.m);
      this.l = 1.0F / this.k;
      this.f = var1.cu - this.i / 2;
      this.g = var1.cv - this.i / 2;
      byte var3 = 20;
      float var4 = 1.0F / var3;
      this.f = (int)(this.f * var4) * var3;
      this.g = (int)(this.g * var4) * var3;

      for (int var5 = 0; var5 < this.a; var5++) {
         for (int var6 = 0; var6 < this.a; var6++) {
            d var7 = this.d[var5][var6];
            var7.k = true;
            var7.n = false;
         }
      }
   }

   public strictfp void b() {
      for (int var1 = 0; var1 < this.a; var1++) {
         int var2 = 0;

         while (var2 < this.a) {
            d var3 = this.d[var1][var2];
            var3.i = var1;
            var3.j = var2++;
         }
      }
   }

   public strictfp void a(int var1) {
      d[] var2 = new d[this.a];
      if (var1 > 0) {
         for (int var3 = 0; var3 < this.a; var3++) {
            var2[var3] = this.d[var3][0];
         }

         for (int var5 = 1; var5 < this.a; var5++) {
            for (int var4 = 0; var4 < this.a; var4++) {
               this.d[var4][var5 - 1] = this.d[var4][var5];
            }
         }

         for (int var6 = 0; var6 < this.a; var6++) {
            this.d[var6][this.a - 1] = var2[var6];
         }

         for (int var7 = 0; var7 < this.a; var7++) {
            this.d[var7][this.a - 1].k = true;
         }
      } else {
         for (int var8 = 0; var8 < this.a; var8++) {
            var2[var8] = this.d[var8][this.a - 1];
         }

         for (int var9 = this.a - 2; var9 >= 0; var9--) {
            for (int var12 = 0; var12 < this.a; var12++) {
               this.d[var12][var9 + 1] = this.d[var12][var9];
            }
         }

         for (int var10 = 0; var10 < this.a; var10++) {
            this.d[var10][0] = var2[var10];
         }

         for (int var11 = 0; var11 < this.a; var11++) {
            this.d[var11][0].k = true;
         }
      }

      this.b();
   }

   public strictfp void b(int var1) {
      d[] var2 = new d[this.a];
      if (var1 > 0) {
         for (int var3 = 0; var3 < this.a; var3++) {
            var2[var3] = this.d[0][var3];
         }

         for (int var5 = 1; var5 < this.a; var5++) {
            for (int var4 = 0; var4 < this.a; var4++) {
               this.d[var5 - 1][var4] = this.d[var5][var4];
            }
         }

         for (int var6 = 0; var6 < this.a; var6++) {
            this.d[this.a - 1][var6] = var2[var6];
         }

         for (int var7 = 0; var7 < this.a; var7++) {
            this.d[this.a - 1][var7].k = true;
         }
      } else {
         for (int var8 = 0; var8 < this.a; var8++) {
            var2[var8] = this.d[this.a - 1][var8];
         }

         for (int var9 = this.a - 2; var9 >= 0; var9--) {
            for (int var12 = 0; var12 < this.a; var12++) {
               this.d[var9 + 1][var12] = this.d[var9][var12];
            }
         }

         for (int var10 = 0; var10 < this.a; var10++) {
            this.d[0][var10] = var2[var10];
         }

         for (int var11 = 0; var11 < this.a; var11++) {
            this.d[0][var11].k = true;
         }
      }

      this.b();
   }

   public strictfp d a(int var1, int var2) {
      if (var1 < 0 || var1 >= this.a) {
         return null;
      } else if (var2 < 0 || var2 >= this.a) {
         return null;
      } else {
         return this.d == null ? null : this.d[var1][var2];
      }
   }

   public strictfp void a(int var1, int var2, boolean var3) {
      l var4 = com.corrodinggames.rts.gameFramework.l.B();
      b var5 = var4.bL;
      int var6 = var5.n;
      int var7 = var5.o;
      int var8 = var1 * var6;
      int var9 = var2 * var7;
      int var10 = var8 - this.f;
      int var11 = var9 - this.g;
      this.a(var10 - var6, var11 - var7, 3 * var6, 3 * var7, var3);
   }

   public strictfp void c() {
      if (this.d != null) {
         for (int var1 = 0; var1 < this.a; var1++) {
            for (int var2 = 0; var2 < this.a; var2++) {
               d var3 = this.d[var1][var2];
               var3.k = true;
            }
         }
      }
   }

   public strictfp void a(int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = (int)(var1 * this.l);
      int var7 = (int)(var2 * this.l);
      d var8 = this.a(var6, var7);
      if (var8 != null) {
         if (var5) {
            var8.l = true;
         } else {
            var8.k = true;
         }

         boolean var9 = false;
         boolean var10 = false;
         if (var1 + var3 >= var8.i * this.k + this.i) {
            var9 = true;
         }

         if (var2 + var4 >= var8.j * this.k + this.i) {
            var10 = true;
         }

         if (var9) {
            d var11 = this.a(var6 + 1, var7);
            if (var11 != null) {
               if (var5) {
                  var11.l = true;
               } else {
                  var11.k = true;
               }
            }
         }

         if (var10) {
            d var12 = this.a(var6, var7 + 1);
            if (var12 != null) {
               if (var5) {
                  var12.l = true;
               } else {
                  var12.k = true;
               }
            }
         }

         if (var9 && var10) {
            d var13 = this.a(var6 + 1, var7 + 1);
            if (var13 != null) {
               if (var5) {
                  var13.l = true;
               } else {
                  var13.k = true;
               }
            }
         }
      }
   }

   public strictfp void a(com.corrodinggames.rts.game.l var1) {
      RectF var2 = var1.c();

      for (int var3 = 0; var3 < this.a; var3++) {
         for (int var4 = 0; var4 < this.a; var4++) {
            if (this.d != null) {
               d var5 = this.d[var3][var4];
               Rect var6 = var5.b();
               if (com.corrodinggames.rts.gameFramework.f.a(var6, var2)) {
                  boolean var7 = this.m != 1.0F;
                  if (var7) {
                  }

                  var1.a(var5.a, var5.c(), var5.d(), this.m);
                  var5.d.p();
                  if (var7) {
                  }
               }
            }
         }
      }
   }

   public strictfp void a(int var1, int var2, y var3) {
      d var4 = this.d[var1][var2];
      boolean var5 = this.m != 1.0F;
      if (var5) {
      }

      Rect var6 = var4.b();
      com.corrodinggames.rts.gameFramework.f.a(var6, 95.0F);
      w[] var7 = w.er.a();
      int var8 = w.er.size();

      for (int var9 = 0; var9 < var8; var9++) {
         w var10 = var7[var9];
         if (var10 instanceof com.corrodinggames.rts.game.l) {
            com.corrodinggames.rts.game.l var11 = (com.corrodinggames.rts.game.l)var10;
            if (var6.b((int)var11.eo, (int)var11.ep)) {
               var11.a(var3, var4.c(), var4.d(), this.m);
            }
         }
      }

      if (var5) {
      }
   }

   public strictfp void b(int var1, int var2, y var3) {
      l var4 = com.corrodinggames.rts.gameFramework.l.B();
      b var5 = var4.bL;
      if (var4.bS.F()) {
         int var6 = this.f + var1 * this.k;
         int var7 = this.g + var2 * this.k;
         int var8 = var6;
         int var9 = var7;
         int var10 = this.i;
         int var11 = this.i;
         int var12 = var5.u.n;
         int var13 = var5.u.o;
         int var14 = (int)(var8 * var5.r);
         if (var14 < 0) {
            boolean var19 = false;
         }

         int var15 = (int)(var9 * var5.s);
         if (var15 < 0) {
            boolean var20 = false;
         }

         int var16 = (int)((var8 + var10) * var5.r);
         if (var16 > var12 - 1) {
            var16 = var12 - 1;
         }

         int var17 = (int)((var9 + var11) * var5.s);
         if (var17 > var13 - 1) {
            var17 = var13 - 1;
         }

         if (this.m < 0.4) {
            return;
         }

         boolean var18 = this.m != 1.0F;
         if (var18) {
            var3.i();
            var3.a(this.m, this.m);
         }

         if (var18) {
            var3.j();
         }
      }
   }

   public strictfp void b(int var1, int var2) {
      d var3 = com.corrodinggames.rts.game.b.b.al.d[var1][var2];
      l var4 = com.corrodinggames.rts.gameFramework.l.B();
      b var5 = var4.bL;
      var3.n = true;
      this.c.b(-16777216);
      com.corrodinggames.rts.gameFramework.m.e var6 = var4.bW.J;
      if (var6 != null) {
         Rect var7 = new Rect();
         RectF var8 = new RectF();
         float var9 = (float)(this.f + var1 * this.k) / (var5.n * var5.C);
         float var10 = (float)(this.g + var2 * this.k) / (var5.o * var5.D);
         float var11 = (float)(this.f + (var1 + 1) * this.k) / (var5.n * var5.C);
         float var12 = (float)(this.g + (var2 + 1) * this.k) / (var5.o * var5.D);
         var7.a((int)(var9 * var6.p), (int)(var10 * var6.q), (int)(var11 * var6.p), (int)(var12 * var6.q));
         var8.a(0.0F, 0.0F, this.h, this.h);
         this.c.a(var6, var7, var8, this.e);
      }

      this.c.p();
      if (com.corrodinggames.rts.gameFramework.l.aW) {
         var3.a.a(0, Mode.CLEAR);
      }

      var3.a.b(this.b, 0.0F, 0.0F, null);
      var3.d.p();
   }

   public strictfp void c(int var1, int var2) {
      this.c(var1, var2, this.c);
   }

   public strictfp void c(int var1, int var2, y var3) {
      d var4 = com.corrodinggames.rts.game.b.b.al.d[var1][var2];
      l var9 = com.corrodinggames.rts.gameFramework.l.B();
      b var10 = var9.bL;
      boolean var11 = false;
      if (var9.bQ.renderFancyWater) {
         var11 = true;
      }

      if (com.corrodinggames.rts.gameFramework.l.C() || com.corrodinggames.rts.gameFramework.l.D()) {
         var11 = true;
      }

      if (var11) {
         var3.a(0, Mode.CLEAR);
      } else {
         boolean var12 = false;
         if (com.corrodinggames.rts.gameFramework.l.C()) {
            var12 = true;
         }

         if (com.corrodinggames.rts.gameFramework.l.aX) {
            var12 = true;
         }

         if (com.corrodinggames.rts.gameFramework.f.g.bO) {
         }

         if (var10.E) {
         }

         if (var12) {
            var3.b(-16777216);
         }
      }

      if (com.corrodinggames.rts.gameFramework.l.aX) {
         var3.a(0, Mode.CLEAR);
      }

      int var22 = this.f + var1 * this.k;
      int var13 = this.g + var2 * this.k;
      boolean var14 = true;
      boolean var15 = false;
      boolean var16 = true;
      boolean var17 = false;
      boolean var18 = false;
      boolean var19 = false;
      if (!var10.u.w) {
         var18 = true;
      }

      if (var10.E) {
         var19 = true;
      }

      if (com.corrodinggames.rts.game.b.b.d) {
         var18 = false;
         var19 = false;
      }

      if (var18) {
         var3.a(true);
      }

      var10.u.a(var3, var22, var13, var22, var13, this.i, this.i, this.m, this.m, var10.E, false, false);
      if (var10.v != null) {
         if (var18 && var10.v.w) {
            var3.f();
            com.corrodinggames.rts.gameFramework.l.e("Ending blit early");
         }

         var10.v.a(var3, var22, var13, var22, var13, this.i, this.i, this.m, this.m, var10.E, false, false);
      }

      if (var10.w != null) {
         if (var18 && var10.w.w) {
            var3.f();
            com.corrodinggames.rts.gameFramework.l.e("Ending blit early");
         }

         var10.w.a(var3, var22, var13, var22, var13, this.i, this.i, this.m, this.m, var10.E, false, false);
      }

      for (e var21 : var10.z) {
         if (var21.m) {
            if (var18 && var21.w) {
               var3.f();
               com.corrodinggames.rts.gameFramework.l.e("Ending blit early");
            }

            var21.a(var3, var22, var13, var22, var13, this.i, this.i, this.m, this.m, var10.E, false, false);
         }
      }

      this.a(var1, var2, var3);
      if (var10.E) {
         if (var19) {
            var3.a(false);
         }

         var10.u.a(var3, var22, var13, var22, var13, this.i, this.i, this.m, this.m, var10.E, true, true);
      }

      if (var18 || var19) {
         var3.f();
      }

      if (var9.bS.F()) {
         this.b(var1, var2, var3);
      }

      var4.k = false;
      var4.l = false;
      var4.m = 0;
      var4.n = false;
      var3.p();
      if (var11 || com.corrodinggames.rts.gameFramework.l.aW) {
         var4.a.a(0, Mode.CLEAR);
      }

      var4.a.b(this.b, 0.0F, 0.0F, null);
      var4.d.p();
      if (com.corrodinggames.rts.game.b.b.c) {
         var4.a.a("" + var4.c, 40.0F, 40.0F, com.corrodinggames.rts.game.b.b.h);
      }

      var4.c++;
   }

   public strictfp void d() {
      if (!com.corrodinggames.rts.gameFramework.l.aU || com.corrodinggames.rts.gameFramework.l.aX || com.corrodinggames.rts.gameFramework.l.aY) {
         l var1 = com.corrodinggames.rts.gameFramework.l.B();
         int var2 = Math.max((int)var1.cF, (int)var1.cH) + 3;
         if (this.d != null && this.h * this.a < var2 + this.h + 1) {
            com.corrodinggames.rts.gameFramework.l.b(
               "map", "screen must have changed size, layerBufferSize too small at " + this.a + ", adding to LayerBitmapBuffer"
            );
            com.corrodinggames.rts.gameFramework.l.b("map", "new viewpoint:" + var1.cF + ", " + var1.cH);
            this.c(this.a + 1);
         }

         if (this.d == null) {
            com.corrodinggames.rts.gameFramework.l.b("map", "setupLayerBuffers for size:" + var2);
            long var3 = System.nanoTime();
            if (!com.corrodinggames.rts.gameFramework.l.aX && !com.corrodinggames.rts.gameFramework.l.aY) {
               var2 = Math.max(600, var2);
               this.h = var2 / (this.a - 2) + 7 + 4;
               byte var5 = 20;
               float var6 = 1.0F / var5;
               this.h = (int)(this.h * var6 + 0.5F) * var5;
            } else {
               this.h = 1024;
               this.a = (int)((float)var2 / this.h + 1.5F);
            }

            if (this.h * this.a < var2 + this.h + 1) {
               com.corrodinggames.rts.gameFramework.l.b("layerBufferSize is too small");
               com.corrodinggames.rts.gameFramework.l.b("layerBufferCount:" + this.a);
               com.corrodinggames.rts.gameFramework.l.b("(layerBufferSize*(layerBufferCount):" + this.h * this.a);
               com.corrodinggames.rts.gameFramework.l.b("longest+layerBufferSize+1:" + (var2 + this.h + 1));
               com.corrodinggames.rts.gameFramework.l.b("longest:" + var2);
               if (!com.corrodinggames.rts.gameFramework.l.aX && !com.corrodinggames.rts.gameFramework.l.aY) {
                  this.h += 100;
               } else {
                  this.a++;
               }
            }

            com.corrodinggames.rts.gameFramework.l.e("layerBufferSize:" + this.h);
            this.j = this.h - 4;
            com.corrodinggames.rts.gameFramework.l.b(
               "layerBuffer:" + this.a + "x" + this.a + " = " + this.a * this.a + (com.corrodinggames.rts.game.b.b.I ? " x2 for soft fade " : "")
            );
            this.d = new d[this.a][this.a];
            boolean var8 = false;
            if (var1.bQ.renderFancyWater) {
               var8 = true;
            }

            if (com.corrodinggames.rts.gameFramework.l.C() || com.corrodinggames.rts.gameFramework.l.D()) {
               var8 = true;
            }

            if (this.h <= 0) {
               com.corrodinggames.rts.gameFramework.l.b("layerBuffer buffer size was too small at: " + this.h);
               this.h = 512;
            }

            if (var8) {
               this.b = var1.bO.a(this.h, this.h, true);
            } else {
               this.b = var1.bO.a(this.h, this.h, false);
            }

            this.b.b(true);
            this.c = var1.bO.b(this.b);
            this.f();
            long var9 = System.nanoTime();
            com.corrodinggames.rts.gameFramework.l.e("----- layerBuffers create in:" + (var9 - var3) / 1000000.0 + " ms");
         }
      }
   }

   public strictfp void c(int var1) {
      if (var1 < this.a) {
         com.corrodinggames.rts.gameFramework.l.g("newLayerBufferCount:" + var1);
      } else {
         d[][] var2 = new d[var1][var1];

         for (int var3 = 0; var3 < this.a; var3++) {
            for (int var4 = 0; var4 < this.a; var4++) {
               var2[var3][var4] = this.d[var3][var4];
            }
         }

         this.d = var2;
         this.a = var1;
         this.f();
      }
   }

   public strictfp void e() {
      com.corrodinggames.rts.game.b.b.I = false;
      com.corrodinggames.rts.game.b.b.J = true;

      for (int var1 = 0; var1 < this.a; var1++) {
         for (int var2 = 0; var2 < this.a; var2++) {
            d var3 = this.d[var1][var2];
            if (var3 != null) {
               if (var3.f != null) {
                  var3.f.q();
                  var3.f = null;
               }

               if (var3.e != null) {
                  var3.e.o();
                  var3.e = null;
               }
            }
         }
      }
   }

   public strictfp void f() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      ArrayList var2 = null;
      boolean var3 = false;

      for (int var4 = 0; var4 < this.a; var4++) {
         for (int var5 = 0; var5 < this.a; var5++) {
            d var6 = this.d[var4][var5];
            if (var6 == null) {
               var6 = new d(this, var4, var5);
               var6.b = this.p++;
               this.d[var4][var5] = var6;
               if (this.h <= 0) {
                  com.corrodinggames.rts.gameFramework.l.b("initMissingLayerBufferImages: layerBuffer buffer size was too small at: " + this.h);
                  this.h = 512;
               }

               if (var3) {
                  var6.d = var1.bO.r();
               } else if (var1.bQ.renderFancyWater) {
                  var6.d = var1.bO.a(this.h, this.h, true);
               } else {
                  var6.d = var1.bO.a(this.h, this.h, false);
               }

               var6.d.b(true);
               if (var6.d.A()) {
                  if (!var3) {
                     com.corrodinggames.rts.gameFramework.l.b("initMissingLayerBufferImages: Failed to create map buffer at :" + this.h + "px");
                  }

                  var6.a = new z();
               } else {
                  try {
                     var6.a = var1.bO.b(var6.d);
                  } catch (OutOfMemoryError var9) {
                     if (!var3) {
                        com.corrodinggames.rts.gameFramework.l.a(u.b, var9);
                     }

                     var3 = true;
                     var6.a = new z();
                  }
               }

               if (var2 == null) {
                  var2 = new ArrayList();
               }

               var2.add(var6);
            }
         }
      }

      if (var3 && com.corrodinggames.rts.game.b.b.I) {
         this.e();
      }

      if (var2 != null) {
         for (d var11 : var2) {
            if (com.corrodinggames.rts.game.b.b.I) {
               try {
                  var11.a();
               } catch (OutOfMemoryError var8) {
                  this.e();
                  com.corrodinggames.rts.gameFramework.l.b("Not enough free memory to enable smooth fog fading");
                  System.gc();
                  break;
               }
            }
         }
      }

      this.a();
   }

   public strictfp float g() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return var1.cX > 1.0F ? 1.0F : var1.cX;
   }

   public strictfp void a(float var1) {
      l var2 = com.corrodinggames.rts.gameFramework.l.B();
      b var3 = var2.bL;
      Long var4 = null;
      boolean var5 = false;
      float var6 = this.g();
      boolean var7 = false;
      float var8 = var6 / this.m;
      if (com.corrodinggames.rts.gameFramework.f.c(var8 - 1.0F) < 0.01F) {
         var8 = 1.0F;
      }

      if (var6 > 0.6) {
         float var9 = 0.3F;
         if (com.corrodinggames.rts.gameFramework.l.av()) {
            var9 = 0.1F;
         }

         if (var6 - this.m > var9) {
            var7 = true;
         }

         if (var6 == 1.0F && this.m != 1.0F) {
            var7 = true;
         }
      }

      if (var8 != 1.0F) {
         byte var40 = 10;
         float var10 = 0.03F;
         float var11 = 0.03F;
         if (var6 < 0.3F) {
            var40 = 20;
            var10 = 0.09F;
         } else if (var6 < 0.5F) {
            var40 = 20;
            var10 = 0.07F;
         }

         if (var6 > 1.3F) {
            var40 = 7;
         }

         if (!com.corrodinggames.rts.gameFramework.l.av()) {
            var40 += 10;
         }

         if (com.corrodinggames.rts.gameFramework.f.c(var3.aj - var6) > var11) {
            var3.aj = var2.cX;
            var3.ak = 0;
         } else {
            var3.ak++;
         }

         if (var3.ak < 3) {
            var3.ai = 0.0F;
         } else if (com.corrodinggames.rts.gameFramework.f.c(var6 - this.m) > var10) {
            var3.ai++;
         }

         if (var3.ai > var40) {
            var3.ai = 0.0F;
            var7 = true;
         }
      }

      if (var2.cu + var2.cA + 4.0F > this.f + this.a * this.k) {
         this.f = this.f + this.k;
         this.b(1);
      }

      if (var2.cu - 1 < this.f) {
         this.f = this.f - this.k;
         this.b(-1);
      }

      if (var2.cv + var2.cB + 4.0F > this.g + this.a * this.k) {
         this.g = this.g + this.k;
         this.a(1);
      }

      if (var2.cv - 1 < this.g) {
         this.g = this.g - this.k;
         this.a(-1);
      }

      if (var2.cu + var2.cA + 4.0F > this.f + this.a * this.k) {
         var7 = true;
      }

      if (var2.cu - 1 < this.f) {
         var7 = true;
      }

      if (var2.cv + var2.cB + 4.0F > this.g + this.a * this.k) {
         var7 = true;
      }

      if (var2.cv - 1 < this.g) {
         var7 = true;
      }

      if (var7) {
         this.a();
      }

      var8 = var2.cX / this.m;
      if (com.corrodinggames.rts.gameFramework.f.c(var8 - 1.0F) < 1.0E-4F) {
         var8 = 1.0F;
      }

      float var41 = var2.cF / var8 + 2.0F;
      float var42 = var2.cH / var8 + 2.0F;
      if (var8 != 1.0F) {
         var2.bO.k();
         var2.bO.a(var8, var8);
         var3.ao.a(var2.cK);
         var3.ao.c = (int)(var3.ao.a + var3.ao.b() / var8) + 2;
         var3.ao.d = (int)(var3.ao.b + var3.ao.c() / var8) + 2;
         var2.bO.a(var3.ao);
      }

      float var43 = (this.f - var2.cw) * this.m;
      float var12 = (this.g - var2.cx) * this.m;
      float var13 = (int)var43;
      float var14 = (int)var12;
      int var15 = 0;
      boolean var16 = false;
      if (com.corrodinggames.rts.gameFramework.l.av() && var2.cX < 0.3) {
         var16 = true;
      }

      this.e.a(var16);
      this.e.d(var16);
      this.e.b(var16);
      boolean var17 = false;

      try {
         for (int var18 = 0; var18 < this.a; var18++) {
            for (int var19 = 0; var19 < this.a; var19++) {
               d var20 = this.d[var18][var19];
               int var21 = (int)(var13 + var18 * this.k * this.m);
               int var22 = (int)(var14 + var19 * this.k * this.m);
               if (var20.l && !this.n) {
                  var20.m++;
               }

               var20.p.a(var21 + 1, var22 + 1, var21 + this.h - 2, var22 + this.h - 2);
               if (var20.p.a <= var41 && var20.p.b <= var42) {
                  if (var20.p.c > var41) {
                     var20.p.c = (int)var41;
                  }

                  if (var20.p.d > var42) {
                     var20.p.d = (int)var42;
                  }

                  int var23 = (int)((0.0F - var2.cw) * this.m);
                  int var24 = (int)((0.0F - var2.cx) * this.m);
                  int var25 = (int)((var3.i() - var2.cw) * this.m);
                  int var26 = (int)((var3.j() - var2.cx) * this.m);
                  if (var20.p.a < var23) {
                     var20.p.a = var23;
                  }

                  if (var20.p.b < var24) {
                     var20.p.b = var24;
                  }

                  if (var20.p.c > var25) {
                     var20.p.c = var25;
                  }

                  if (var20.p.d > var26) {
                     var20.p.d = var26;
                  }

                  if (!var20.p.a()) {
                     boolean var27 = false;
                     boolean var28 = true;
                     if (var20.k) {
                        var27 = true;
                        var28 = false;
                     }

                     if (var20.l) {
                        byte var29 = 10;
                        if (var15 > 3) {
                           var29 += 2;
                        }

                        if (var15 > 6) {
                           var29 += 2;
                        }

                        if (var20.m > var29) {
                           var20.m = 0;
                           var27 = true;
                           var15++;
                        }
                     }

                     if (var27) {
                        var5 = true;
                        boolean var44 = false;
                        long var30 = br.a();
                        if (var4 == null) {
                           var4 = var30;
                        } else {
                           short var32 = 200;
                           if (this.n) {
                              var32 = 30;
                           }

                           if (br.a(var4, var30) > var32) {
                              var44 = true;
                              this.n = true;
                           }
                        }

                        if (var44 && var20.k && !var20.n) {
                           this.b(var18, var19);
                        }

                        if (!var44) {
                           if (com.corrodinggames.rts.game.b.b.I) {
                              if (var20.e != null && var20.e.p != var20.d.p) {
                                 com.corrodinggames.rts.gameFramework.l.e("wrong sized fadeOutBitmap width:" + var20.e.p + " vs " + var20.d.p);
                                 var20.e.o();
                                 var20.e = null;
                              }

                              if (var20.e == null) {
                                 try {
                                    var20.a();
                                 } catch (OutOfMemoryError var37) {
                                    var37.printStackTrace();
                                    com.corrodinggames.rts.gameFramework.l.a(u.b, var37);
                                    this.e();
                                    com.corrodinggames.rts.gameFramework.l.b("Not enough free memory to keep smooth fog fading");
                                    System.gc();
                                 }

                                 if (com.corrodinggames.rts.game.b.b.I && var20.e == null) {
                                    var2.i("Disabling smooth fog fading due to error");
                                    this.e();
                                    com.corrodinggames.rts.gameFramework.l.b("fadeOutBitmap == null");
                                    System.gc();
                                 }
                              }
                           }

                           if (com.corrodinggames.rts.game.b.b.I) {
                              if (var20.g > 0.0F) {
                              }

                              com.corrodinggames.rts.gameFramework.m.e var45 = var20.d;
                              var20.d = var20.e;
                              var20.e = var45;
                              y var33 = var20.a;
                              var20.a = var20.f;
                              var20.f = var33;
                              if (var28) {
                                 var20.g = 1.0F;
                              } else {
                                 var20.g = 0.0F;
                              }
                           } else {
                              var20.g = 0.0F;
                           }

                           if (com.corrodinggames.rts.gameFramework.l.at() && !var17) {
                              com.corrodinggames.rts.game.b.b.a();
                              var17 = true;
                           }

                           var2.bO.i();
                           this.c(var18, var19);
                           var2.bO.j();
                           if (com.corrodinggames.rts.game.b.b.a) {
                              br.a("re-drawTile", var30);
                           }
                        }
                     }

                     var20.o.a(var20.p);
                     var20.o.a(-var21, -var22);
                     var20.q.a(var20.p);
                     var20.q.a(-var13, -var14);
                     var20.q.a(var43, var12);
                     if (var20.g > 0.0F) {
                        var20.h.a(var16);
                        var20.h.c((int)((1.0F - var20.g) * 255.0F));
                        var2.bO.a(var20.e, var20.o, var20.q, this.e);
                        if (var20.g < 0.98) {
                           var2.bO.a(var20.d, var20.o, var20.q, var20.h);
                        }

                        var20.g -= 0.1F * var1;
                     } else if (var20.d.A()) {
                        var2.bO.a(var20.d, var20.q, this.e, 0.0F, 0.0F, 0, 0);
                     } else {
                        var2.bO.a(var20.d, var20.o, var20.q, this.e);
                     }
                  }
               }
            }
         }
      } finally {
         if (var17) {
            com.corrodinggames.rts.game.b.b.b();
         }
      }

      if (var8 != 1.0F) {
         var2.bO.l();
      }

      if (!var5) {
         this.n = false;
      }
   }
}

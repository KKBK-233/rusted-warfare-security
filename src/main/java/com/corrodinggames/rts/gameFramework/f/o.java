package com.corrodinggames.rts.gameFramework.f;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Point;
import android.graphics.Rect;
import com.corrodinggames.rts.gameFramework.br;
import java.util.ArrayList;
import java.util.Iterator;

public class o {
   float a;
   float b;
   public float c = 120.0F;
   public float d = 120.0F;
   public boolean e;
   public boolean f;
   public int g;
   public int h;
   public float i;
   public float j;
   int k;
   int l;
   boolean m;
   final Paint n = new Paint();
   final Paint o = new Paint();
   final Paint p = new Paint();
   float q = 0.0F;
   float r = 0.0F;
   final Paint s = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint t = new Paint();
   final Paint u = new Paint();
   final Paint v = new Paint();
   public final Rect w = new Rect();
   final Paint x = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint y = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint z = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint A = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint B = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint C = new com.corrodinggames.rts.gameFramework.m.ag();
   final Paint D = new com.corrodinggames.rts.gameFramework.m.ag();
   final Rect E = new Rect();
   com.corrodinggames.rts.gameFramework.m.e F;
   com.corrodinggames.rts.gameFramework.m.y G;
   com.corrodinggames.rts.gameFramework.m.e H;
   com.corrodinggames.rts.gameFramework.m.y I;
   public com.corrodinggames.rts.gameFramework.m.e J;
   com.corrodinggames.rts.gameFramework.m.y K;
   float L = 0.0F;
   float M;
   float N;
   public boolean O = false;
   public boolean P = false;
   public float Q = 0.0F;
   int R = 30;
   int S = -1;
   public com.corrodinggames.rts.gameFramework.m.e T;
   public com.corrodinggames.rts.gameFramework.m.e U;
   final Rect V = new Rect();
   com.corrodinggames.rts.gameFramework.m.ag[] W;
   com.corrodinggames.rts.gameFramework.m.ag X;
   float Y;
   public final ArrayList Z = new ArrayList();
   public final ArrayList aa = new ArrayList();
   private final ArrayList ag = new ArrayList();
   Rect ab = new Rect();
   static ArrayList ac = new ArrayList();
   Point ad = new Point();
   com.corrodinggames.rts.gameFramework.m.m ae = new o$1(this);
   ArrayList af = new ArrayList();

   public void a(int var1, int var2, float var3, com.corrodinggames.rts.game.units.am var4) {
      boolean var5 = var4 != null && var4.bI();

      for (q var7 : this.Z) {
         if (var7.a == var5 && com.corrodinggames.rts.gameFramework.f.d(var1 - var7.b) < 40 && com.corrodinggames.rts.gameFramework.f.d(var2 - var7.c) < 40) {
            var7.d += var3;
            return;
         }
      }

      q var8 = new q(this, var3, var1, var2, var5);
      this.Z.add(var8);
   }

   public void a(Context var1) {
      this.o.a(Paint$Style.b);
      this.o.a(1.0F);
      this.s.a(255, 255, 255, 255);
      this.s.a(Paint$Style.b);
      this.s.a(1.0F);
      this.W = new com.corrodinggames.rts.gameFramework.m.ag[11];

      for (int var2 = 0; var2 <= 10; var2++) {
         this.W[var2] = new com.corrodinggames.rts.gameFramework.m.ag();
         this.W[var2].b(-16777216);
         this.W[var2].a(Paint$Style.a);
         this.W[var2].c(var2 * 25);
      }

      this.X = new com.corrodinggames.rts.gameFramework.m.ag();
      this.X.b(-16777216);
      this.X.a(Paint$Style.a);
      this.t.a(255, 255, 0, 0);
      this.t.a(Paint$Style.b);
      this.t.a(2.0F);
      this.u.a(155, 255, 0, 0);
      this.u.a(Paint$Style.b);
      this.u.a(2.0F);
      this.v.a(200, 12, 227, 219);
      this.v.a(Paint$Style.b);
      this.v.a(2.0F);
      this.x.b(-16711936);
      this.y.b(-256);
      this.z.b(-65536);
      this.A.b(a(this.x.e()));
      this.B.b(a(this.y.e()));
      this.C.b(a(this.z.e()));
      this.D.a(210, 255, 255, 255);
   }

   public static int a(int var0) {
      return Color.a(Color.a(var0), (int)(Color.b(var0) * 0.5F), (int)(Color.c(var0) * 0.5F), (int)(Color.d(var0) * 0.5F));
   }

   public void a() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (!com.corrodinggames.rts.gameFramework.f.g.bR) {
         this.a = (int)(var1.cl - (this.c + 0.0F));
         this.b = 0.0F;
      } else {
         this.a = 0.0F;
         this.b = (int)(var1.cm - (this.d + 0.0F));
      }
   }

   public int b() {
      return (int)(this.b + this.d);
   }

   public void a(com.corrodinggames.rts.game.b.b var1, boolean var2) {
      this.af.clear();
      if (var2) {
         this.m = true;
      } else {
         this.g = 1;
         this.h = 1;
         this.i = 1.0F;
         this.j = 1.0F;
         this.f = false;
         this.e = false;
      }
   }

   public void c() {
      if (this.J != null) {
         this.J.o();
         this.J = null;
      }

      if (this.F != null) {
         this.F.o();
         this.F = null;
      }

      if (this.T != null) {
         this.T.o();
         this.T = null;
      }

      if (this.U != null) {
         this.U.o();
         this.U = null;
      }

      if (this.I != null) {
         this.I.q();
         this.I = null;
      }

      if (this.H != null) {
         this.H.o();
         this.H = null;
      }

      this.K = null;
      this.e = false;
   }

   public float d() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return var1.cq;
   }

   public void e() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.f();
      com.corrodinggames.rts.gameFramework.l.e("Creating minimap image buffers..");
      if (this.F == null) {
         this.F = var1.bO.a((int)this.c, (int)this.d, false);
         this.G = var1.bO.b(this.F);
      }

      if (this.J == null) {
         this.J = var1.bO.a((int)this.c, (int)this.d, false);
         this.K = var1.bO.b(this.J);
      }

      if (this.H == null) {
         this.H = var1.bO.a((int)this.c, (int)this.d, false);
         this.I = var1.bO.b(this.H);
      }
   }

   public void f() {
      this.c = this.d();
      this.d = this.c;
      this.a();
   }

   public void g() {
      boolean var1 = true;
      long var2 = br.a();
      com.corrodinggames.rts.gameFramework.l.e("--setting up minimap--");
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      this.f();
      this.g = var4.bL.C * var4.bL.n;
      this.h = var4.bL.D * var4.bL.o;
      if (this.g <= 0) {
         this.g = 1;
      }

      if (this.h <= 0) {
         this.h = 1;
      }

      this.i = 1.0F / this.g;
      this.j = 1.0F / this.h;
      this.f = true;
      this.e();
      this.Z.clear();
      this.aa.clear();
      this.ag.clear();

      for (Point var6 : var4.bL.A) {
         this.ag.add(new t(this, var6.a, var6.b));
      }

      this.G.b(-16777216);
      this.K.b(-16777216);
      boolean var18 = false;
      boolean var19 = false;
      boolean var7 = false;
      if (!var1) {
         Rect var8 = new Rect(0, 0, (int)this.c, (int)this.d);
         var4.bL.u.a(this.G, 0.0F, 0.0F, 0.0F, 0.0F, this.g, this.h, this.c / this.g, this.d / this.h, false, false, false);
         Paint var9 = new Paint();
         var9.a(50, 0, 0, 0);
         this.G.b(var8, var9);
      } else {
         byte var20 = 2;

         for (int var22 = 0; var22 < var20; var22++) {
            for (int var10 = 0; var10 < var20; var10++) {
               this.I.b(-16777216);
               int var11 = (int)this.c / var20;
               int var12 = (int)this.d / var20;
               int var13 = this.g / var20;
               int var14 = this.h / var20;
               var4.bL
                  .u
                  .a(this.I, var13 * var22, var14 * var10, var13 * var22, var14 * var10, var13, var14, this.c / var13, this.d / var14, false, false, false);
               Rect var15 = new Rect(0, 0, (int)this.c, (int)this.d);
               Rect var16 = new Rect(var11 * var22, var12 * var10, var11 * (var22 + 1), var12 * (var10 + 1));
               Paint var17 = new Paint();
               var17.a(true);
               var17.d(true);
               var17.b(true);
               this.K.a(this.H, var15, var16, var17);
            }
         }

         Rect var23 = new Rect(0, 0, (int)this.c, (int)this.d);
         this.G.b(-16777216);
         Paint var24 = new Paint();
         var24.a(true);
         var24.d(true);
         var24.b(true);
         var24.a(200, 255, 255, 255);
         this.G.a(this.J, var23, var23, var24);
      }

      this.I.b(-16777216);
      this.K.b(-16777216);
      this.M = 50.0F;
      this.a(0.0F, 1.0F);
      this.e = true;
      double var21 = br.a(var2);
      com.corrodinggames.rts.gameFramework.l.e("Minimap map render took:" + br.a(var21));
   }

   void a(float var1, float var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      this.ab.a(0, (int)(var1 * this.d), (int)this.c, (int)(var2 * this.d));
      this.I.a(this.F, this.ab, this.ab, null);
      com.corrodinggames.rts.game.b.b var4 = var3.bL;
      if (var4.E) {
         boolean var5 = var4.G;
         com.corrodinggames.rts.gameFramework.m.ag var6 = this.W[5];
         com.corrodinggames.rts.gameFramework.m.ag var7 = this.W[10];
         com.corrodinggames.rts.gameFramework.m.ag var8 = this.X;
         var8.c(255);
         if (var5) {
            var7 = this.W[7];
            float var9 = 1.0F - (1.0F - var6.f() / 255.0F) * (1.0F - var7.f() / 255.0F);
            var8.c((int)(var9 * 255.0F));
         }

         float var26 = this.c / var4.C;
         float var10 = this.d / var4.D;
         byte var11 = 0;
         byte var12 = 0;
         int var13 = (int)(var1 * var4.D) - 1;
         int var14 = (int)(var2 * var4.D) + 1;
         if (var13 < 0) {
            var13 = 0;
         }

         if (var14 < 0) {
            var14 = 0;
         }

         if (var13 > var3.bL.D) {
            var13 = var4.D;
         }

         if (var14 > var3.bL.D) {
            var14 = var4.D;
         }

         int var15 = 0;
         byte[][] var16 = var3.bs.N;
         if (var16 != null) {
            int var17 = var4.C;
            Rect var18 = this.V;

            for (int var19 = var13; var19 < var14; var19++) {
               for (int var20 = 0; var20 < var17; var20++) {
                  byte var21 = var16[var20][var19];
                  if (var21 != 0) {
                     int var22 = var20;
                     int var23 = var20;

                     while (var23 < var17 - 1 && var16[var23][var19] == var21) {
                        var23++;
                     }

                     var20 = var23;
                     var18.a(var11 + (int)(var22 * var26), var12 + (int)(var19 * var10), var11 + (int)((var23 + 1) * var26), var12 + (int)((var19 + 1) * var10));
                     com.corrodinggames.rts.gameFramework.m.ag var24;
                     if (var21 == 10) {
                        var24 = var8;
                     } else {
                        var24 = var6;
                     }

                     this.I.b(var18, var24);
                     if (++var15 > 2) {
                        var15 = 0;
                     }
                  }
               }
            }
         }
      }

      this.K.a(this.H, this.ab, this.ab, null);
      this.J.p();
      if (com.corrodinggames.rts.gameFramework.l.aY) {
      }
   }

   static s a(int var0, Paint var1) {
      synchronized (ac) {
         s var3 = null;

         for (s var5 : ac) {
            if (var5.d >= var0 && (var3 == null || var5.d < var3.d)) {
               var3 = var5;
            }
         }

         if (var3 != null) {
            ac.remove(var3);
            var3.c = var1;
            return var3;
         }
      }

      return new s(var0 + 15, var1);
   }

   static void a(s var0) {
      var0.c = null;
      var0.b = 0;
      synchronized (ac) {
         if (ac.size() < 20) {
            ac.add(var0);
         } else {
            Iterator var2 = ac.iterator();

            while (var2.hasNext()) {
               s var3 = (s)var2.next();
               if (var3.d < var0.d) {
                  var2.remove();
                  ac.add(var0);
                  return;
               }
            }
         }
      }
   }

   void a(com.corrodinggames.rts.gameFramework.m.y var1, int var2, int var3, float var4, float var5) {
      com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
      byte var11 = 1;
      byte var7;
      byte var8;
      byte var9;
      byte var10;
      if (this.c < 50.0F) {
         var8 = 0;
         var7 = 0;
         var10 = 1;
         var9 = 1;
         var11 = 1;
      } else if (this.c < 120.0F) {
         var8 = 0;
         var7 = 0;
         var10 = 2;
         var9 = 2;
         var11 = 2;
      } else {
         var8 = -1;
         var7 = -1;
         var10 = 2;
         var9 = 2;
         var11 = 3;
      }

      var7 += var2;
      var10 += var2;
      var9 += var3;
      var8 += var3;
      boolean var12 = false;
      if (var6.bs.b() || var6.cb.j()) {
         var12 = true;
      }

      for (int var13 = -1; var13 < com.corrodinggames.rts.game.n.c; var13++) {
         com.corrodinggames.rts.game.n var14 = com.corrodinggames.rts.game.n.k(var13);
         if (var14 != null) {
            Paint var15 = var14.ae;
            if (var6.bQ.useMinimapAllyColors) {
               if (var12) {
                  this.p.b(com.corrodinggames.rts.game.n.i(var14.r));
                  var15 = this.p;
               } else if (var6.bs == var14) {
                  var15 = this.x;
               } else if (var6.bs.d(var14)) {
                  var15 = this.y;
               } else if (var6.bs.c(var14)) {
                  var15 = this.z;
               }
            }

            int var16 = 0;
            if (var14.a(true, false) > 0) {
               com.corrodinggames.rts.game.units.am[] var17 = com.corrodinggames.rts.game.units.am.bE.a();
               int var18 = 0;

               for (int var19 = com.corrodinggames.rts.game.units.am.bE.size(); var18 < var19; var18++) {
                  com.corrodinggames.rts.game.units.am var20 = var17[var18];
                  if (var20.bX == var14 && var20.cR) {
                     var16++;
                  }
               }
            }

            if (var16 > 0) {
               var15.a(var11);
               s var30 = a(var16, var15);
               var30.e = !var6.bQ.renderWithLineWidth;
               com.corrodinggames.rts.game.units.am[] var32 = com.corrodinggames.rts.game.units.am.bE.a();
               int var34 = 0;

               for (int var37 = com.corrodinggames.rts.game.units.am.bE.size(); var34 < var37; var34++) {
                  com.corrodinggames.rts.game.units.am var21 = var32[var34];
                  if (var21.bX == var14 && var21.cR) {
                     var30.a(var21.cS, var21.cT);
                  }
               }

               if (var30.b != 0) {
                  var6.bO.a(var30);
               }
            }

            Paint var31 = var14.af;
            if (var6.bQ.useMinimapAllyColors) {
               if (var12) {
                  this.p.b(com.corrodinggames.rts.game.n.i(var14.r));
                  var15 = this.p;
               } else if (var6.bs == var14) {
                  var31 = this.A;
               } else if (var6.bs.d(var14)) {
                  var31 = this.B;
               } else if (var6.bs.c(var14)) {
                  var31 = this.C;
               }
            }

            int var33 = 0;
            Object[] var35 = com.corrodinggames.rts.gameFramework.d.a.w.b();
            int var38 = 0;

            for (int var40 = com.corrodinggames.rts.gameFramework.d.a.w.size(); var38 < var40; var38++) {
               com.corrodinggames.rts.gameFramework.d.a var22 = (com.corrodinggames.rts.gameFramework.d.a)var35[var38];
               if (var22.e == var14 && var22.k) {
                  var33++;
               }
            }

            if (var33 > 0) {
               var31.a(var11);
               s var36 = a(var33, var31);
               Object[] var39 = com.corrodinggames.rts.gameFramework.d.a.w.b();
               int var41 = 0;

               for (int var42 = com.corrodinggames.rts.gameFramework.d.a.w.size(); var41 < var42; var41++) {
                  com.corrodinggames.rts.gameFramework.d.a var23 = (com.corrodinggames.rts.gameFramework.d.a)var39[var41];
                  if (var23.e == var14 && var23.k) {
                     var36.a(var23.l, var23.m);
                  }
               }

               if (var36.b != 0) {
                  var6.bO.a(var36);
               }
            }
         }
      }
   }

   public void a(int var1, int var2, r var3) {
      p var4 = new p(this);
      var4.a = var1;
      var4.b = var2;
      var4.e = var3;
      var4.c = 0.9F;
      var4.d = 0.9F;
      this.aa.add(var4);
   }

   public void h() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.m = false;
      this.k = (int)this.a;
      this.l = (int)this.b;
      com.corrodinggames.rts.game.units.am[] var2 = com.corrodinggames.rts.game.units.am.bE.a();
      int var3 = 0;

      for (int var4 = com.corrodinggames.rts.game.units.am.bE.size(); var3 < var4; var3++) {
         com.corrodinggames.rts.game.units.am var5 = var2[var3];
         if (!var5.bV && var5.cN == null && var5.cf() && var5.c_() && !var5.u()) {
            Point var6 = this.b(var5.eo, var5.ep);
            var5.cS = var6.a;
            var5.cT = var6.b;
            var5.cR = true;
         } else {
            var5.cR = false;
         }
      }

      Object[] var8 = com.corrodinggames.rts.gameFramework.d.a.w.b();
      int var9 = 0;

      for (int var11 = com.corrodinggames.rts.gameFramework.d.a.w.size(); var9 < var11; var9++) {
         com.corrodinggames.rts.gameFramework.d.a var13 = (com.corrodinggames.rts.gameFramework.d.a)var8[var9];
         if (!var13.n && var13.u) {
            Point var7 = this.b(var13.g, var13.h);
            var13.l = var7.a;
            var13.m = var7.b;
            var13.k = true;
         }
      }

      com.corrodinggames.rts.game.n var10 = var1.bs;

      for (t var14 : this.ag) {
         var14.e = false;
         if (var1.bL.a(var10, var14.a, var14.b)) {
            var14.e = true;
            Point var15 = this.b(var14.a * var1.bL.n, var14.b * var1.bL.o);
            var14.c = var15.a;
            var14.d = var15.b;
         }
      }
   }

   public void a(float var1) {
      if (!com.corrodinggames.rts.gameFramework.l.aU || com.corrodinggames.rts.gameFramework.l.aW) {
         com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
         this.L = com.corrodinggames.rts.gameFramework.f.a(this.L, var1);
         if (this.L == 0.0F) {
            this.L = 15.0F;
            this.h();
         }

         this.Y += var1;
         if (this.Y > 15.0F) {
            q var3 = null;

            for (q var5 : this.Z) {
               if (var5.e != 0.0F) {
                  var5.d = 0.0F;
               } else if (var5.d > 15.0F) {
                  var5.d = 0.0F;
                  var5.e = 300.0F;
                  p var6 = new p(this);
                  var6.a = var5.b;
                  var6.b = var5.c;
                  if (var5.a) {
                     var6.e = com.corrodinggames.rts.gameFramework.f.r.a;
                  } else {
                     var6.e = com.corrodinggames.rts.gameFramework.f.r.b;
                     var6.c = 0.4F;
                     var6.d = 0.8F;
                  }

                  this.aa.add(var6);
               }

               var5.d = com.corrodinggames.rts.gameFramework.f.a(var5.d, 2.0F * this.Y);
               var5.e = com.corrodinggames.rts.gameFramework.f.a(var5.e, this.Y);
               if (var5.d == 0.0F && var5.e == 0.0F) {
                  var3 = var5;
               }
            }

            if (var3 != null) {
               this.Z.remove(var3);
            }

            for (p var8 : this.aa) {
               if (var8.e != com.corrodinggames.rts.gameFramework.f.r.d && var2.cQ.b(var8.a, var8.b)) {
                  var8.c = 0.0F;
                  var8.d = 0.0F;
               }
            }

            this.Y = 0.0F;
         }
      }
   }

   public float b(float var1) {
      return var1 * this.i * this.c;
   }

   public Point b(float var1, float var2) {
      if (!this.f) {
         this.ad.a(-1, -1);
         return this.ad;
      } else {
         int var3 = (int)(var1 * this.i * this.c + this.a);
         int var4 = (int)(var2 * this.j * this.d + this.b);
         this.ad.a(var3, var4);
         return this.ad;
      }
   }

   public Point c(float var1, float var2) {
      if (!(var1 < this.a) && !(var2 < this.b) && !(var1 > this.a + this.c) && !(var2 > this.b + this.d)) {
         int var3 = (int)((var1 - this.a) / this.c * this.g);
         int var4 = (int)((var2 - this.b) / this.d * this.h);
         this.ad.a(var3, var4);
         return this.ad;
      } else {
         return null;
      }
   }

   public float c(float var1) {
      if (var1 < this.a) {
         return this.a;
      } else {
         return var1 > this.a + this.c ? this.a + this.c : var1;
      }
   }

   public float d(float var1) {
      if (var1 < this.b) {
         return this.b;
      } else {
         return var1 > this.b + this.d ? this.b + this.d : var1;
      }
   }

   public void e(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.m.y var3 = var2.bO;
      this.a();
      if (this.J != null && !com.corrodinggames.rts.gameFramework.f.e(this.c, this.d(), 5.0F)) {
         com.corrodinggames.rts.gameFramework.l.b("minimap", "minimap size has changed, reseting");
         this.c();
      }

      if (!this.e || this.J == null) {
         this.g();
      }

      if (this.k != (int)this.a || this.l != (int)this.b || this.m) {
         this.h();
      }

      if (var2.bL.E) {
         if (this.O && !this.P) {
            this.M = com.corrodinggames.rts.gameFramework.f.a(this.M, 1.0F);
            if (this.M == 0.0F) {
               this.M = 40.0F;
               this.O = false;
               this.Q = 0.0F;
               this.P = true;
            }
         }

         if (this.P) {
            this.N = com.corrodinggames.rts.gameFramework.f.a(this.N, 1.0F);
            if (this.N == 0.0F) {
               this.N = 3.0F;
               if (this.J != null) {
                  float var4 = this.Q - 0.005F;
                  this.Q = (float)(this.Q + 0.04);
                  if (var4 < 0.0F) {
                     var4 = 0.0F;
                  }

                  if (this.Q >= 1.0F) {
                     this.Q = 1.0F;
                     this.P = false;
                  }

                  this.a(var4, this.Q);
               }
            }
         }
      }

      var3.b(this.J, this.a, this.b, this.n);
      this.w.a((int)this.a, (int)this.b, (int)(this.a + this.c), (int)(this.b + this.d - 0.4));
      boolean var16 = false;
      boolean var5 = false;
      boolean var6 = false;
      Object[] var7 = com.corrodinggames.rts.game.f.a.a();
      int var8 = 0;

      for (int var9 = com.corrodinggames.rts.game.f.a.a; var8 < var9; var8++) {
         com.corrodinggames.rts.game.f var10 = (com.corrodinggames.rts.game.f)var7[var8];
         if (var10.D) {
            var6 = true;
            var5 = true;
         }
      }

      for (p var25 : this.aa) {
         if (var25.e != com.corrodinggames.rts.gameFramework.f.r.b) {
            var16 = true;
            if (var25.e != com.corrodinggames.rts.gameFramework.f.r.d) {
               var5 = true;
            }
         }
      }

      if (!var16 && !var6) {
         this.o.a(255, 100, 100, 100);
         this.o.a(1.0F);
         if (com.corrodinggames.rts.gameFramework.f.g.bO) {
            this.o.a(115, 0, 0, 0);
            this.o.a(2.0F);
         }
      } else {
         this.q += 5.0F * var1;
         if (this.q > 180.0F) {
            this.q -= 180.0F;
         }

         float var18 = com.corrodinggames.rts.gameFramework.f.j(this.q);
         if (var6) {
            this.o.a(255, 0, (int)(0.0F + var18 * 230.0F), 0);
         } else if (!var5) {
            this.o.a(255, 12, (int)(0.0F + var18 * 220.0F), (int)(0.0F + var18 * 220.0F));
         } else {
            this.o.a(255, (int)(0.0F + var18 * 230.0F), 0, 0);
         }

         this.o.a(2.0F);
      }

      var3.b(this.w, this.o);

      for (t var26 : this.ag) {
         if (var26.e) {
            this.V.a(var26.c, var26.d, var26.c + 2, var26.d + 2);
            var3.b(this.V, this.D);
         }
      }

      this.a(var3, 0, 0, 0.0F, 1.0F);
      if (this.af.size() != 0) {
         Iterator var20 = this.af.iterator();

         while (var20.hasNext()) {
            u var27 = (u)var20.next();
            if (var27.a.bV) {
               var20.remove();
            } else {
               com.corrodinggames.rts.game.units.am var30 = var27.a;
               Point var11 = this.b(var30.eo, var30.ep);
               if (!var30.a(var11.a, var11.b)) {
                  var3.a(var11.a, var11.b, 4.0F, var30.bX.ae);
               }
            }
         }
      }

      var8 = 0;

      for (int var28 = com.corrodinggames.rts.game.f.a.a; var8 < var28; var8++) {
         com.corrodinggames.rts.game.f var31 = (com.corrodinggames.rts.game.f)var7[var8];
         if ((var31.D || var31.q != null && var31.q.D) && var31.j != null) {
            Point var33 = this.b(var31.eo, var31.ep);
            float var12 = 2.0F;
            if (var31.D) {
               var12 = 4.0F;
            }

            var3.a(var33.a, var33.b, var12, var31.j.bX.ae);
         }
      }

      Point var22 = this.b(var2.cw, var2.cx);
      this.E.a = var22.a;
      this.E.b = var22.b;
      Point var23 = this.b(var2.cw + var2.cA, var2.cx + var2.cB);
      this.E.c = var23.a;
      this.E.d = var23.b;
      if (this.E.a < this.w.a) {
         this.E.a = this.w.a;
      }

      if (this.E.c > this.w.c) {
         this.E.c = this.w.c;
      }

      if (this.E.b < this.w.b) {
         this.E.b = this.w.b;
      }

      if (this.E.d > this.w.d) {
         this.E.d = this.w.d;
      }

      var3.b(this.E, this.s);
      this.r += 6.0F * var1;
      if (this.r > 180.0F) {
         this.r -= 180.0F;
      }

      Iterator var24 = this.aa.iterator();

      while (var24.hasNext()) {
         p var29 = (p)var24.next();
         Point var32 = this.b(var29.a, var29.b);
         float var34 = var29.c;
         float var36 = 0.05F;
         Paint var13;
         if (var29.e == com.corrodinggames.rts.gameFramework.f.r.b) {
            var13 = this.u;
            var36 = 0.03F;
            float var14 = com.corrodinggames.rts.gameFramework.f.j(this.r);
            var13.a((int)(50.0F + var14 * 190.0F), (int)(50.0F + var14 * 190.0F), 0, 0);
         } else if (var29.e == com.corrodinggames.rts.gameFramework.f.r.d) {
            var13 = this.v;
         } else {
            var13 = this.t;
            float var37 = com.corrodinggames.rts.gameFramework.f.j(this.r);
            var13.a((int)(50.0F + var37 * 190.0F), (int)(50.0F + var37 * 190.0F), 0, 0);
         }

         var34 = com.corrodinggames.rts.gameFramework.f.b(var34, var36, 1.0F);
         if (var29.e == com.corrodinggames.rts.gameFramework.f.r.b) {
            float var38 = this.c * var34;
            float var15 = this.d * var34;
            var3.a(this.c(var32.a - var38), this.d(var32.b - var15), this.c(var32.a + var38), this.d(var32.b + var15), var13);
            var3.a(this.c(var32.a + var38), this.d(var32.b - var15), this.c(var32.a - var38), this.d(var32.b + var15), var13);
         } else {
            var3.a(this.c(var32.a - this.c * var34), this.d(var32.b), this.c(var32.a + this.c * var34), this.d(var32.b), var13);
            var3.a(this.c(var32.a), this.d(var32.b - this.d * var34), this.c(var32.a), this.d(var32.b + this.d * var34), var13);
         }

         var29.c = com.corrodinggames.rts.gameFramework.f.a(var29.c, 0.04F * var1);
         if (var29.c == 0.0F) {
            var29.d = com.corrodinggames.rts.gameFramework.f.a(var29.d, 0.005F * var1);
            if (var29.d == 0.0F) {
               var24.remove();
            }
         }
      }
   }

   public void a(com.corrodinggames.rts.game.units.am var1) {
      if (!this.af.contains(var1)) {
         u var2 = new u(this);
         var2.a = var1;
         this.af.add(var2);
      }
   }
}

package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Align;
import android.graphics.Paint$Style;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.PorterDuff.Mode;
import android.view.Menu;
import android.view.MenuItem;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.gameFramework.bq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class a extends bq {
   g a;
   com.corrodinggames.rts.gameFramework.l b;
   public boolean c = false;
   public boolean d = false;
   public boolean e;
   public float f;
   Paint g = new Paint();
   Paint h = new Paint();
   Paint i = new Paint();
   Paint j = new Paint();
   Paint k = new Paint();
   Paint l = new Paint();
   Paint m = new Paint();
   com.corrodinggames.rts.gameFramework.m.ag n;
   com.corrodinggames.rts.gameFramework.m.ag o;
   Paint p = new Paint();
   Paint q;
   Paint r;
   Rect s = new Rect();
   RectF t = new RectF();
   Rect u = new Rect();
   Rect v = new Rect();
   Rect w = new Rect();
   RectF x = new RectF();
   RectF y = new RectF();
   Rect z = new Rect();
   RectF A = new RectF();
   Rect B = new Rect();
   RectF C = new RectF();
   boolean D;
   float E;
   float F;
   float G;
   int H;
   boolean I;
   float J;
   float K;
   float L;
   float M;
   float N;
   float O;
   int P;
   float Q;
   float R;
   com.corrodinggames.rts.gameFramework.m.e S = null;
   com.corrodinggames.rts.gameFramework.m.e T = null;
   com.corrodinggames.rts.gameFramework.m.e U = null;
   com.corrodinggames.rts.gameFramework.m.e V = null;
   com.corrodinggames.rts.gameFramework.m.e W = null;
   com.corrodinggames.rts.gameFramework.m.e X = null;
   static Paint Y = new Paint();
   static PorterDuffColorFilter Z = new PorterDuffColorFilter(Color.a(200, 255, 200), Mode.MULTIPLY);
   com.corrodinggames.rts.game.units.am aa;
   com.corrodinggames.rts.game.units.a.s ab;
   float ac;
   long ad;
   float ae;
   float af;
   String ag;
   String ah;
   String ai;
   String aj;
   String ak;
   public String al;
   String am = null;
   float an = 0.0F;
   public float ao;
   public boolean ap;
   ArrayList aq = new ArrayList();
   com.corrodinggames.rts.game.units.a.y ar = new com.corrodinggames.rts.game.units.a.y(false);
   com.corrodinggames.rts.game.units.a.y as = new com.corrodinggames.rts.game.units.a.y(true);
   com.corrodinggames.rts.game.units.a.d at = new com.corrodinggames.rts.game.units.a.d();
   ArrayList au = new ArrayList();
   ArrayList av = new ArrayList();
   com.corrodinggames.rts.gameFramework.utility.m aw = new com.corrodinggames.rts.gameFramework.utility.m();
   ArrayList ax = new ArrayList();
   RectF ay = new RectF();
   HashMap az = new HashMap();
   ArrayList aA = new ArrayList();
   Rect aB = new Rect();
   float aC;
   v aD = new v();

   a(com.corrodinggames.rts.gameFramework.l var1, g var2) {
      this.a = var2;
      this.b = var1;
      this.b();
   }

   public void a() {
      this.ag = com.corrodinggames.rts.gameFramework.h.a.a("gui.unselectall");
      this.ah = com.corrodinggames.rts.gameFramework.h.a.a("gui.common.allyUnit");
      this.ai = com.corrodinggames.rts.gameFramework.h.a.a("gui.common.enemyUnit");
      this.aj = com.corrodinggames.rts.gameFramework.h.a.a("gui.common.neutralUnit");
      this.ak = com.corrodinggames.rts.gameFramework.h.a.a("gui.infoText.ownedBy");
      this.al = com.corrodinggames.rts.gameFramework.h.a.a("gui.infoText.unitCapReached");
   }

   public void b() {
      this.a();
      this.S = this.b.bO.a(R$drawable.zoom_button);
      this.T = this.b.bO.a(R$drawable.lock_icon_menu);
      this.U = this.b.bO.a(R$drawable.pause);
      this.V = this.b.bO.a(R$drawable.replay_pause);
      this.W = this.b.bO.a(R$drawable.fast);
      this.X = this.b.bO.a(R$drawable.replay_leaderboard);
      Y.a(255, 30, 30, 30);
      Y.a(Z);
      Y.d(true);
      this.q = new Paint();
      this.q.a(255, 255, 255, 255);
      this.q.a(Paint$Align.a);
      this.q.c(true);
      this.q.a(true);
      this.r = new Paint();
      this.r.a(255, 255, 255, 255);
      this.r.a(Paint$Align.a);
      this.r.c(true);
      this.r.a(true);
      this.n = new com.corrodinggames.rts.gameFramework.m.ag();
      this.n.b(Color.a(190, 255, 255, 255));
      this.n.o();
      this.o = new com.corrodinggames.rts.gameFramework.m.ag();
      this.o.b(Color.a(133, 255, 255, 255));
      this.o.o();
      this.aA.clear();

      for (int var1 = 0; var1 < 10; var1++) {
         this.aA.add(new am(this, var1 < 3));
      }
   }

   private float p() {
      float var1 = 4.6F / this.b.cY;
      if (var1 > 4.6F) {
         var1 = 4.6F;
      }

      return var1;
   }

   private float q() {
      return this.r() / this.b.cY;
   }

   private float r() {
      return this.b.cF / this.b.bL.i() < this.b.cH / this.b.bL.j() ? this.b.cF / this.b.bL.i() : this.b.cH / this.b.bL.j();
   }

   void a(float var1) {
      if (this.b.bQ.showZoomButton) {
         float var2 = this.b.cj * 0.7F;
         int var3 = (int)(50.0F * var2);
         int var4 = (int)this.b.cp;
         float var5 = com.corrodinggames.rts.gameFramework.l.a.c();
         if (var5 > 20.0F) {
            var3 = (int)(var3 + (var5 - 20.0F));
         }

         if (this.D) {
            this.s.a(var3 - 4, (int)(var4 - 50.0F * this.b.cj), var3 + 4, (int)(var4 + 50.0F * this.b.cj));
            this.i.a();
            this.i.b(Color.a(255, 0, 0, 0));
            this.b.bO.b(this.s, this.i);
         }

         float var6 = var4;
         if (this.b.cV > 1.0F) {
            var6 -= (this.b.cV - 1.0F) * 3.0F * this.b.cj;
         } else {
            float var7 = 20.0F;
            var6 += (this.b.cV * -var7 + var7 + 1.0F) * this.b.cj;
         }

         float var31 = 48.0F * var2;
         float var8 = 54.0F * var2;
         float var9 = var31 / 2.0F;
         float var10 = var8 / 2.0F;
         if (var6 < var10) {
            var6 = var10;
         }

         if (var6 > this.b.cm - var10) {
            var6 = (int)(this.b.cm - var10);
         }

         this.s.a((int)(var3 - var9), (int)(var6 - var10), (int)(var3 + var9), (int)(var6 + var10));
         if (!this.D) {
            Y.a(140, 215, 215, 215);
         } else {
            Y.a(255, 255, 255, 255);
         }

         this.b.bO.a(this.S, this.s.a, this.s.b, Y, 0.0F, var2);
         boolean var11 = this.D;
         if (!this.D && this.a.b(this.s.a, this.s.b, this.s.b(), this.s.c(), com.corrodinggames.rts.gameFramework.f.i.b)) {
            this.D = true;
            this.E = this.a.y;
         }

         if (!this.a.I) {
            this.D = false;
         }

         if (this.D) {
            this.F += var1;
            this.a.d();
            float var12 = this.a.y - this.E;
            if (var12 > 180.0F) {
               var12 = 180.0F;
            }

            if (var12 < -180.0F) {
               var12 = -180.0F;
            }

            var12 *= this.b.cV;
            if (var12 > 2.0F) {
               this.b.cV = this.b.cV - 5.0E-4F * com.corrodinggames.rts.gameFramework.f.c(var12) * var1;
               this.b.cW = false;
               if (this.b.cV < this.q()) {
                  this.b.cV = this.q();
                  this.b.cW = true;
               }
            } else if (var12 < -2.0F) {
               this.b.cV = this.b.cV + 5.0E-4F * com.corrodinggames.rts.gameFramework.f.c(var12) * var1;
               this.b.cW = false;
               if (this.b.cV > this.p()) {
                  this.b.cV = this.p();
                  this.b.cW = true;
               }
            }
         } else {
            if (var11 && this.F < 12.0F) {
            }

            this.F = 0.0F;
         }
      }

      if (this.b.bQ.mouseSupport) {
         if (this.a.a(this.b.af(), this.b.ag()) && !this.a.L) {
            int var13 = this.b.ai();
            if (var13 != 0) {
               this.G += var13 / 120.0F * 0.18F;
            }

            if (this.G > 1.0F) {
               this.G = 1.0F;
            }

            if (this.G < -1.0F) {
               this.G = -1.0F;
            }
         }

         if (this.G != 0.0F) {
            float var14 = 0.0032F * var1;
            if (this.G < 0.0F) {
               var14 = -var14;
            }

            var14 += this.G * 0.18F * var1;
            float var18 = this.G;
            this.G = com.corrodinggames.rts.gameFramework.f.a(this.G, com.corrodinggames.rts.gameFramework.f.c(var14));
            if (this.G == 0.0F) {
               var14 = var18;
            }

            var14 *= this.b.cV;
            this.b.cV += var14;
            this.b.cZ = true;
            this.b.da = this.b.af();
            this.b.db = this.b.ag();
            if (var14 != 0.0F) {
               this.b.cW = false;
            }
         }
      }

      if (this.b.bQ.gestureZoom && this.b.ac() && this.b.ae() >= 3) {
         this.R = 20.0F;
      }

      if (this.R < 10.0F) {
         this.I = false;
      }

      if (this.R > 0.0F) {
         this.R = com.corrodinggames.rts.gameFramework.f.a(this.R, var1);
         boolean var17 = this.b.ac() && this.b.ae() >= 3;
         this.a.aU = 3.0F;
         float var19 = 0.0F;
         float var21 = 0.0F;
         float var23 = 0.0F;
         if (!var17) {
            var19 = this.M;
            var21 = this.N;
            var23 = this.O;
         } else {
            for (int var26 = 0; var26 < this.b.ae(); var26++) {
               var19 += this.b.b(var26);
               var21 += this.b.c(var26);
            }

            var19 /= this.b.ae();
            var21 /= this.b.ae();
            var23 = 0.0F;

            for (int var27 = 0; var27 < this.b.ae(); var27++) {
               float var32 = this.b.b(var27);
               float var34 = this.b.c(var27);
               var23 += com.corrodinggames.rts.gameFramework.f.b(var19, var21, var32, var34);
            }
         }

         if (this.I && this.P != this.b.ae()) {
            this.I = false;
         }

         if (!this.I && var17) {
            this.I = true;
            this.J = var19;
            this.K = var21;
            this.L = var23;
            this.Q = this.b.cV;
            this.M = var19;
            this.N = var21;
            this.O = var23;
            this.P = this.b.ae();
         }

         if (var17) {
            float var28 = this.N - var21;
            var28 *= 2.0F;
            var28 *= this.b.cV;
            this.b.cV = this.b.cV + var28 / 250.0F / this.b.cj;
            this.b.cW = false;
            float var33 = this.O - var23;
            boolean var35 = false;
            if (var35) {
               this.b.cV = this.b.cV - var33 / 350.0F / this.b.cj;
               this.b.cW = false;
            }

            this.M = var19;
            this.N = var21;
            this.O = var23;
            this.P = this.b.ae();

            for (int var36 = 0; var36 < this.b.ae(); var36++) {
               float var38 = this.b.b(var36);
               float var39 = this.b.c(var36);
               this.b.bO.a(var19, var21, var38, var39, this.a.aN);
            }

            float var37 = 6.0F;
            this.b.bO.a(var19, var21, var19, this.K, this.a.aO);
            this.b.bO.a(var19, var21, var37, this.a.aN);
         }
      }

      if (this.b.cV > this.p()) {
         this.b.cV = this.p();
         this.b.cW = true;
      }

      if (this.b.cV < this.q()) {
         this.b.cV = this.q();
         this.b.cW = true;
      }
   }

   void b(float var1) {
      this.e = false;
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      byte var5 = 7;
      if (com.corrodinggames.rts.gameFramework.l.aw()) {
         var5 = 14;
      }

      if (this.b.ac() && this.a.ac == null) {
         boolean var6 = this.a.c(this.b);
         byte var7 = 1;
         if (this.b.bQ.mouseOrders == 2) {
            var7 = 2;
         }

         int var8 = this.b.f(var7);
         if (var6 || this.b.bQ.mouseSupport && var8 != -1 && !this.a.J && !this.a.K) {
            float var9 = this.b.b(0);
            float var10 = this.b.c(0);
            if (var8 != -1) {
               var9 = this.b.b(var8);
               var10 = this.b.c(var8);
            }

            if (!this.c) {
               var3 = true;
               this.y.a = (int)var9;
               this.y.b = (int)var10;
            }

            this.y.c = (int)var9;
            this.y.d = (int)var10;
            if (Math.abs(this.y.a - this.y.c) > var5 || Math.abs(this.y.b - this.y.d) > var5) {
               this.d = true;
            }

            var2 = true;
         } else if (this.b.ae() == 2 && this.R == 0.0F) {
            this.y.a = (int)this.b.b(0);
            this.y.b = (int)this.b.c(0);
            this.y.c = (int)this.b.b(1);
            this.y.d = (int)this.b.c(1);
            this.d = false;
            var2 = true;
         }

         if (var2) {
            this.f += var1;
            if (this.f < 18.0F) {
               var4 = true;
            }
         } else {
            this.f = 0.0F;
         }

         if (var2) {
            this.c = true;
            if (Math.abs(this.y.a - this.y.c) > var5 || Math.abs(this.y.b - this.y.d) > var5) {
               this.z.d = (int)this.y.d;
               this.z.b = (int)this.y.b;
               this.z.a = (int)this.y.a;
               this.z.c = (int)this.y.c;
               com.corrodinggames.rts.gameFramework.f.a(this.z);
               this.g.b(Color.a(255, 0, 255, 0));
               this.g.a(Paint$Style.b);
               this.g.a(1.0F);
               this.b.bO.b(this.z, this.g);
               this.e = true;
            }
         }
      }

      boolean var17 = false;
      boolean var18 = false;
      if (this.c && !var2) {
         if (var4 && this.b.ae() == 3) {
            var18 = true;
         } else {
            var17 = true;
         }
      }

      if (var18) {
         this.d = false;
         this.c = false;
      }

      if (var2 && !var4 || var17) {
         if (var3) {
            for (com.corrodinggames.rts.gameFramework.w var21 : com.corrodinggames.rts.gameFramework.w.er) {
               if (var21 instanceof com.corrodinggames.rts.game.units.c) {
                  com.corrodinggames.rts.game.units.c var23 = (com.corrodinggames.rts.game.units.c)var21;
                  var23.cI = var23.cG;
               }
            }
         }

         if (var17) {
            this.d = false;
            this.c = false;
         }

         this.A.a(this.y);
         com.corrodinggames.rts.gameFramework.f.a(this.A);
         if (Math.abs(this.A.a - this.A.c) > var5 || Math.abs(this.A.b - this.A.d) > var5) {
            this.A.d = this.A.d / this.b.cX;
            this.A.b = this.A.b / this.b.cX;
            this.A.a = this.A.a / this.b.cX;
            this.A.c = this.A.c / this.b.cX;
            this.A.a(this.b.cu, this.b.cv);
            this.a.aU = 4.0F;
            this.a.aV = 40.0F;
            this.a.U = false;
            boolean var20 = this.a.a(this.b);
            boolean var22 = this.a.b(this.b);
            boolean var24 = true;
            boolean var11 = true;
            boolean var12 = false;
            if (this.b.bQ.smartSelection_v2) {
               for (com.corrodinggames.rts.gameFramework.w var14 : com.corrodinggames.rts.gameFramework.w.er) {
                  if (var14 instanceof com.corrodinggames.rts.game.units.y) {
                     com.corrodinggames.rts.game.units.y var15 = (com.corrodinggames.rts.game.units.y)var14;
                     if (this.a(var15) && (!var20 || !var15.cI)) {
                        if (!var15.bI()) {
                           var24 = false;
                        }

                        if (var15.aS() && var15.l()) {
                           var11 = false;
                        }
                     }
                  }
               }
            }

            if (var22) {
               var24 = true;
            }

            for (com.corrodinggames.rts.gameFramework.w var27 : com.corrodinggames.rts.gameFramework.w.er) {
               if (var27 instanceof com.corrodinggames.rts.game.units.c) {
                  com.corrodinggames.rts.game.units.c var29 = (com.corrodinggames.rts.game.units.c)var27;
                  boolean var16 = false;
                  if (this.a(var29)) {
                     var16 = true;
                     if (!var24 && var29.bI()) {
                        var16 = false;
                     }

                     if (!var11 && var29.ak() && !var29.l()) {
                        var16 = false;
                     }
                  }

                  if (var22) {
                     if (var16) {
                        var16 = !var29.cI;
                     } else if (var29.cI) {
                        var16 = true;
                     }
                  } else if (var20 && var29.cI) {
                     var16 = true;
                  }

                  if (var16) {
                     this.a.j(var29);
                     if (var17 && var29.cH + 900 < this.b.bA && (!var20 && !var22 || !var29.cI)) {
                        var12 = true;
                     }
                  } else {
                     this.a.l(var29);
                  }
               }
            }

            if (var12) {
               for (com.corrodinggames.rts.gameFramework.w var28 : com.corrodinggames.rts.gameFramework.w.er) {
                  if (var28 instanceof com.corrodinggames.rts.game.units.c) {
                     com.corrodinggames.rts.game.units.c var30 = (com.corrodinggames.rts.game.units.c)var28;
                     var30.cH = this.b.bA;
                  }
               }
            }

            this.a.E();
         }
      }
   }

   private boolean a(com.corrodinggames.rts.game.units.c var1) {
      if (!var1.bV && var1.cN == null) {
         float var2 = var1.eo;
         float var3 = var1.ep - var1.eq;
         if (var3 <= 0.0F) {
            var3 += var1.eq;
         }

         if (this.A.b(var2, var3) && (this.a.m(var1) || this.b.bs.b()) && !var1.t()) {
            return true;
         }
      }

      return false;
   }

   public void a(String var1, int var2) {
      this.am = var1;
      this.an = var2;
   }

   public void b(String var1, int var2) {
      if (this.an <= 0.0F || var1.equals(this.am)) {
         this.am = var1;
         this.an = var2;
      }
   }

   public void a(String var1) {
      if (this.an > 0.0F && var1.equals(this.am)) {
         this.an = 0.0F;
      }
   }

   public void c(float var1) {
      if (this.an > 0.0F && this.am != null) {
         this.an = com.corrodinggames.rts.gameFramework.f.a(this.an, var1);
         this.b.bO.a(this.am, this.b.co, this.b.cp, this.a.aD, this.a.aI, 8.0F);
      }
   }

   public static boolean a(com.corrodinggames.rts.game.units.a.s var0) {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return var1.ar && var0.n_();
   }

   public void c() {
      this.H = 0;
   }

   public com.corrodinggames.rts.gameFramework.ad a(com.corrodinggames.rts.game.units.a.s var1, int var2, ArrayList var3) {
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      if (!com.corrodinggames.rts.gameFramework.l.av()) {
         return null;
      }

      if (var1.M() != null) {
         return var1.M();
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.n) {
         return null;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.d) {
         return null;
      }

      if (var1.f() == com.corrodinggames.rts.game.units.a.t.b) {
         return var4.bT.T;
      }

      if (var1.e() == com.corrodinggames.rts.game.units.a.u.m) {
         return var4.bT.Q;
      }

      if (var1.e() == com.corrodinggames.rts.game.units.a.u.l) {
         return var4.bT.P;
      }

      if (var1.e() == com.corrodinggames.rts.game.units.a.u.e) {
         return var4.bT.R;
      }

      if (var1.f() == com.corrodinggames.rts.game.units.a.t.c) {
         int var5 = 0;

         for (com.corrodinggames.rts.game.units.a.s var7 : var3) {
            if (var7 != var1 && var7.f() == com.corrodinggames.rts.game.units.a.t.c && this.a.b(var7)) {
               var5++;
            }
         }

         if (var5 == 0) {
            return var4.bT.S;
         }
      }

      com.corrodinggames.rts.game.units.a.t var8 = var1.f();
      if (var8 != com.corrodinggames.rts.game.units.a.t.g && var8 != com.corrodinggames.rts.game.units.a.t.h && var8 != com.corrodinggames.rts.game.units.a.t.i
         )
       {
         com.corrodinggames.rts.gameFramework.ad var9 = null;
         com.corrodinggames.rts.gameFramework.ad[] var10 = var4.bT.ag;
         if (this.H < var10.length) {
            var9 = var10[this.H];
            this.H++;
         }

         return var9;
      } else {
         return null;
      }
   }

   public ArrayList d() {
      this.au.clear();
      com.corrodinggames.rts.game.units.am[] var1 = this.a.bZ.a();
      int var2 = 0;

      for (int var3 = this.a.bZ.size(); var2 < var3; var2++) {
         com.corrodinggames.rts.game.units.am var4 = var1[var2];
         com.corrodinggames.rts.game.units.as var5 = var4.r();
         if (!this.au.contains(var5)) {
            this.au.add(var5);
         }
      }

      return this.au;
   }

   public ArrayList a(com.corrodinggames.rts.game.units.am var1, ArrayList var2) {
      int var3 = 0;
      this.aq.clear();
      int var4 = this.a.q();
      if (var4 == 0) {
         if (this.b.bQ.showChatAndPingShortcuts && this.b.M()) {
            this.aq.add(var3, this.a.q);
            this.aq.add(var3, this.a.r);
         }

         return this.aq;
      } else {
         if (com.corrodinggames.rts.gameFramework.f.g.bO && var1 != null && !(var1 instanceof com.corrodinggames.rts.game.units.h)) {
            this.aq.add(this.ar);
            this.aq.add(this.as);
         }

         if (var1 == null) {
         }

         if (var1 != null) {
            var3 = this.aq.size();
            if (var1.cG) {
               if (this.a.m(var1)) {
                  ArrayList var5 = var1.N();
                  if (var5 != null) {
                     this.aq.addAll(var5);
                  }
               } else {
                  ArrayList var14 = var1.N();
                  if (var14 != null) {
                     this.aq.addAll(var14);
                  }
               }
            }

            int var15 = 0;

            for (int var6 = var2.size(); var15 < var6; var15++) {
               com.corrodinggames.rts.game.units.am var7 = (com.corrodinggames.rts.game.units.am)var2.get(var15);
               if (this.a.m(var7) && (var7.r() != var1.r() || var7.V() != var1.V())) {
                  ArrayList var8 = var7.N();
                  if (var8 != null) {
                     for (com.corrodinggames.rts.game.units.a.s var10 : var8) {
                        boolean var11 = false;

                        for (com.corrodinggames.rts.game.units.a.s var13 : this.aq) {
                           if (var13.N().equals(var10.N())) {
                              var11 = true;
                           }
                        }

                        if (!var11) {
                           this.aq.add(var10);
                        }
                     }
                  }
               }
            }
         }

         boolean var16 = false;
         int var17 = 0;

         for (int var19 = var2.size(); var17 < var19; var17++) {
            com.corrodinggames.rts.game.units.am var21 = (com.corrodinggames.rts.game.units.am)var2.get(var17);
            if (this.a.m(var21) && var21 instanceof com.corrodinggames.rts.game.units.y) {
               com.corrodinggames.rts.game.units.y var24 = (com.corrodinggames.rts.game.units.y)var21;
               if (!var24.aS()) {
                  var16 = true;
               }
            }
         }

         com.corrodinggames.rts.game.units.am var18 = this.e();
         if (!var16 && var18 != null && this.a.m(var18)) {
            this.aq.add(var3, this.a.m);
            this.aq.add(var3, this.a.n);
         }

         boolean var20 = false;
         if (com.corrodinggames.rts.gameFramework.f.g.bO && (this.b.bQ.showSelectedUnitsList || var4 == 1)) {
            var20 = true;
         }

         if (com.corrodinggames.rts.gameFramework.l.at() && var4 > 0) {
            var20 = true;
         }

         if (var20 && !(var1 instanceof com.corrodinggames.rts.game.units.h)) {
            if (var4 == 1 && var18 != null) {
               com.corrodinggames.rts.gameFramework.utility.m var22 = var18.e(true);
               if (var22 != null && var22.size() > 0) {
                  for (int var25 = 0; var25 < var22.a; var25++) {
                     com.corrodinggames.rts.game.units.a.s var29 = (com.corrodinggames.rts.game.units.a.s)var22.get(var25);
                     if (var29 instanceof com.corrodinggames.rts.game.units.a.g) {
                        com.corrodinggames.rts.game.units.a.g var33 = (com.corrodinggames.rts.game.units.a.g)var29;

                        for (com.corrodinggames.rts.game.units.a.g var36 : this.aw) {
                           if (var36.a(var33)) {
                              var22.set(var25, var36);
                           }
                        }
                     }
                  }

                  this.aw.clear();

                  for (com.corrodinggames.rts.game.units.a.s var30 : var22) {
                     if (var30 instanceof com.corrodinggames.rts.game.units.a.g) {
                        this.aw.add((com.corrodinggames.rts.game.units.a.g)var30);
                     }

                     this.aq.add(var30);
                  }
               }
            }

            ArrayList var23 = this.d();
            this.av.clear();

            for (com.corrodinggames.rts.game.units.as var31 : var23) {
               com.corrodinggames.rts.game.units.a.z var34 = var31.d();
               var34.K();
               this.av.add(var34);
            }

            Collections.sort(this.av);
            if (com.corrodinggames.rts.gameFramework.f.g.bO) {
               Collections.reverse(this.av);
            }

            for (com.corrodinggames.rts.game.units.a.z var32 : this.av) {
               if (com.corrodinggames.rts.gameFramework.f.g.bO) {
                  this.aq.add(0, var32);
               } else {
                  this.aq.add(var32);
               }
            }
         }

         return this.aq;
      }
   }

   com.corrodinggames.rts.game.units.am e() {
      return this.a.bZ.size() > 0 ? this.a.bZ.a(0) : null;
   }

   com.corrodinggames.rts.game.units.am f() {
      com.corrodinggames.rts.game.units.am var1 = null;
      if (this.a.aX > 0) {
         com.corrodinggames.rts.game.units.am[] var2 = this.a.bZ.a();
         int var3 = 0;

         for (int var4 = this.a.bZ.size(); var3 < var4; var3++) {
            com.corrodinggames.rts.game.units.am var5 = var2[var3];
            if (var5.cG) {
               if (var1 == null) {
                  var1 = var5;
               } else {
                  if (!a(var1, var5)) {
                     var1 = null;
                     break;
                  }

                  if (var1.V() > var5.V()) {
                     var1 = var5;
                  }
               }
            }
         }
      }

      return var1;
   }

   public static boolean a(com.corrodinggames.rts.game.units.am var0, com.corrodinggames.rts.game.units.am var1) {
      com.corrodinggames.rts.game.units.as var2 = var0.r();
      com.corrodinggames.rts.game.units.as var3 = var1.r();
      if (var2 == var3) {
         return true;
      }

      if (var2 instanceof com.corrodinggames.rts.game.units.custom.l && var3 instanceof com.corrodinggames.rts.game.units.custom.l) {
         com.corrodinggames.rts.game.units.custom.l var4 = (com.corrodinggames.rts.game.units.custom.l)var2;
         com.corrodinggames.rts.game.units.custom.l var5 = (com.corrodinggames.rts.game.units.custom.l)var3;
         if (var4.fL.contains(var3)) {
            return true;
         }

         if (var4.fO != null && com.corrodinggames.rts.game.units.custom.g.a(var4.fO, var5.x())) {
            return true;
         }

         if (var5.fO != null && com.corrodinggames.rts.game.units.custom.g.a(var5.fO, var4.x())) {
            return true;
         }
      }

      return false;
   }

   ArrayList g() {
      this.ax.clear();
      com.corrodinggames.rts.game.units.am[] var1 = this.a.bZ.a();
      int var2 = 0;

      for (int var3 = this.a.bZ.size(); var2 < var3; var2++) {
         com.corrodinggames.rts.game.units.am var4 = var1[var2];
         if (var4 instanceof com.corrodinggames.rts.game.units.y) {
            this.ax.add((com.corrodinggames.rts.game.units.y)var4);
         }
      }

      return this.ax;
   }

   float h() {
      float var1 = this.b.cm / 14.0F / this.b.cj;
      return com.corrodinggames.rts.gameFramework.f.b(var1, 25.0F * this.b.cj, 40.0F * this.b.cj);
   }

   private boolean c(com.corrodinggames.rts.game.units.a.s var1) {
      if (var1.s()) {
         return true;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.g) {
         com.corrodinggames.rts.game.units.a.g var7 = (com.corrodinggames.rts.game.units.a.g)var1;
         return this.a.m(var7.b);
      }

      ArrayList var2 = this.g();
      com.corrodinggames.rts.game.units.a.c var3 = var1.N();

      for (com.corrodinggames.rts.game.units.y var5 : var2) {
         com.corrodinggames.rts.game.units.a.s var6 = var5.a(var3);
         if (var6 != null && this.a.m(var5)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(com.corrodinggames.rts.game.units.a.s var1, ArrayList var2) {
      com.corrodinggames.rts.game.units.a.h var3 = null;
      if (var1 instanceof com.corrodinggames.rts.game.units.a.h) {
         var3 = (com.corrodinggames.rts.game.units.a.h)var1;
      }

      if (var3 != null && var3.d == com.corrodinggames.rts.gameFramework.f.g.cd) {
         return var3.e;
      }

      boolean var4 = this.b(var1, var2);
      if (var3 != null) {
         var3.d = com.corrodinggames.rts.gameFramework.f.g.cd;
         var3.e = var4;
      }

      return var4;
   }

   private boolean b(com.corrodinggames.rts.game.units.a.s var1, ArrayList var2) {
      if (var1.s()) {
         return true;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.g) {
         com.corrodinggames.rts.game.units.a.g var7 = (com.corrodinggames.rts.game.units.a.g)var1;
         return !var7.r(var7.b) ? false : this.a.m(var7.b) || var7.a(var7.b, this.b.bs);
      }

      com.corrodinggames.rts.game.units.a.c var3 = var1.N();

      for (com.corrodinggames.rts.game.units.y var5 : var2) {
         com.corrodinggames.rts.game.units.a.s var6 = var5.a(var3);
         if (var6 != null && var6.r(var5) && (this.a.m(var5) || var6.a(var5, this.b.bs))) {
            return true;
         }
      }

      return false;
   }

   private boolean c(com.corrodinggames.rts.game.units.a.s var1, ArrayList var2) {
      if (var1.s()) {
         return true;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.g) {
         com.corrodinggames.rts.game.units.a.g var3 = (com.corrodinggames.rts.game.units.a.g)var1;
         if (var3.a(var3.b, true)) {
            return true;
         }
      }

      for (com.corrodinggames.rts.game.units.y var4 : var2) {
         com.corrodinggames.rts.game.units.a.s var5 = var4.a(var1.N());
         if (var5 != null && var5.a(var4, true)) {
            return true;
         }
      }

      return false;
   }

   private float d(com.corrodinggames.rts.game.units.a.s var1, ArrayList var2) {
      int var3 = 0;
      float var4 = -1.0F;
      if (var1.o_()) {
         return -1.0F;
      }

      for (com.corrodinggames.rts.game.units.y var6 : var2) {
         com.corrodinggames.rts.game.units.a.s var7 = var6.a(var1.N());
         if (var7 != null) {
            float var8 = var7.p(var6);
            if (var8 > var4) {
               var4 = var8;
               var3++;
            }
         }
      }

      return var4;
   }

   private com.corrodinggames.rts.game.units.g.e d(com.corrodinggames.rts.game.units.a.s var1) {
      float var2 = -1.0F;
      com.corrodinggames.rts.game.units.g.e var3 = null;
      if (var1.o_()) {
         return null;
      }

      if (var1 instanceof com.corrodinggames.rts.game.units.a.g) {
         com.corrodinggames.rts.game.units.a.g var4 = (com.corrodinggames.rts.game.units.a.g)var1;
         com.corrodinggames.rts.game.units.g.e var5 = com.corrodinggames.rts.game.units.g.e.b(var4.b, var1.N());
         if (var5 == null) {
            return null;
         }

         if (var2 < var5.a()) {
            var2 = var5.a();
            var3 = var5;
         }
      }

      for (com.corrodinggames.rts.game.units.am var10 : this.a.bZ) {
         if (var10 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var6 = (com.corrodinggames.rts.game.units.y)var10;
            com.corrodinggames.rts.game.units.a.s var7 = var6.a(var1.N());
            if (var7 != null) {
               com.corrodinggames.rts.game.units.g.e var8 = com.corrodinggames.rts.game.units.g.e.b(var6, var1.N());
               if (var8 == null) {
                  return null;
               }

               if (var2 < var8.a()) {
                  var2 = var8.a();
                  var3 = var8;
               }
            }
         }
      }

      return var3 == null ? null : var3;
   }

   private float e(com.corrodinggames.rts.game.units.a.s var1) {
      com.corrodinggames.rts.game.units.g.e var2 = this.d(var1);
      return var2 == null ? 0.0F : var2.c();
   }

   float b(com.corrodinggames.rts.game.units.a.s var1) {
      com.corrodinggames.rts.game.units.g.e var2 = this.d(var1);
      return var2 == null ? 0.0F : var2.d();
   }

   int d(float var1) {
      this.ap = false;
      byte var2 = 1;
      if (com.corrodinggames.rts.gameFramework.f.g.bP) {
         var2 = 2;
      }

      boolean var3 = false;
      int var4 = 0;
      boolean var5 = false;
      com.corrodinggames.rts.gameFramework.f.c.a(var1);
      ArrayList var6 = this.g();
      com.corrodinggames.rts.game.units.am var7 = this.f();
      ArrayList var8 = null;
      if (this.a.ac != null) {
         var8 = this.a.ac.q(var7);
      }

      ArrayList var9;
      if (var8 != null) {
         var9 = var8;
      } else {
         var9 = this.a(var7, var6);
      }

      if (var7 == null && var9.size() > 0) {
         var7 = this.e();
         if (var7 == null && com.corrodinggames.rts.game.units.custom.l.b != null) {
            var7 = com.corrodinggames.rts.game.units.am.c(com.corrodinggames.rts.game.units.custom.l.b);
         }
      }

      this.a.t = false;
      if (var9.contains(this.a.m)) {
         this.a.t = true;
      }

      if (var7 == null) {
         var7 = this.e();
      }

      boolean var10 = true;
      if (var7 == null) {
         this.ad = -1L;
      }

      if (var7 != null) {
         int var11 = var9.size();
         if (var11 > 0) {
            ArrayList var12 = var9;
            float var13 = 2.0F;
            float var14 = this.h();
            float var15 = 2.0F;
            float var16 = var14 + var15;
            boolean var20 = false;
            float var17;
            float var18;
            float var19;
            if (!com.corrodinggames.rts.gameFramework.f.g.bR) {
               var19 = this.b.bW.b() + 2;
               var18 = this.b.cl - this.b.bW.c;
               var17 = this.b.bW.c;
            } else {
               var19 = this.b.bW.b;
               var18 = this.b.bW.c;
               var17 = this.b.bW.c;
               var20 = true;
            }

            if (com.corrodinggames.rts.gameFramework.f.g.bO) {
               var14 += 15.0F * this.b.cj;
               var16 += 15.0F * this.b.cj;
               var13 = 2.0F * this.b.cj;
               if (com.corrodinggames.rts.gameFramework.l.au()) {
                  var13 = 2.0F * this.b.cj;
               }

               var16 += 2.0F;
               var15 += 2.0F;
               var19 += 3.0F;
            }

            if (!com.corrodinggames.rts.gameFramework.f.g.a) {
               boolean var21 = true;
               if (this.a.f != null && this.a.aX == 1 && this.a.f.cG) {
                  var21 = false;
               }

               if (var21) {
                  float var22 = this.i();
                  var19 += var22;
                  var19 += 2.0F;
               }
            }

            int var87 = 0;
            float var88 = 0.0F;
            float var23 = 0.0F;
            float var24 = 0.0F;

            for (com.corrodinggames.rts.game.units.a.s var26 : var12) {
               if (this.a(var26, var6)) {
                  var87++;
                  float var27 = var16 * var26.l();
                  int var28 = var2;
                  if (var26.m() > 0) {
                     var28 = var26.m();
                  }

                  float var29 = var17 / var28;
                  boolean var30 = false;
                  if (var23 + var29 - 0.1F >= var17) {
                     var30 = true;
                  }

                  if (!var30 && var88 > 0.0F && var27 + 0.1F < var88) {
                     var30 = true;
                  }

                  if (var30) {
                     var24 += var88;
                     var88 = 0.0F;
                     var23 = 0.0F;
                  }

                  if (var88 < var27) {
                     var88 = var27;
                  }

                  var23 += var29;
               }
            }

            if (var23 > 0.0F) {
               var24 += var88;
            }

            float var91 = var19 + var24;
            float var92 = var19++;
            float var93;
            if (this.b.bQ.showUnitGroups) {
               var93 = this.b.cH - 34.0F * this.b.cj;
            } else {
               var93 = this.b.cH;
            }

            this.ad = var7.eh;
            var19 -= (int)var7.br;
            float var94 = 0.0F;
            float var95 = 1.0F + var14 * 0.25F;
            boolean var96 = var91 - var7.br > var93 + var95;
            boolean var31 = var7.br > var95;
            this.ap = var96 || var31;
            if (this.b.bQ.mouseSupport && !this.a.a(this.b.af(), this.b.ag())) {
               int var32 = this.b.ai();
               if (var32 != 0) {
                  var94 = -(var32 / 120.0F);
               }
            }

            float var97 = 0.0F;
            if (var94 > 0.0F) {
               this.ao = (float)(this.ao + 0.5 * var16);
            }

            if (var94 < 0.0F) {
               this.ao = (float)(this.ao - 0.5 * var16);
            }

            if (var96) {
               float var33 = 0.4F;
               this.s.a = (int)(var18 + 2.0F);
               this.s.c = (int)(var18 + var17 - 2.0F);
               this.s.b = (int)(var93 - var14 * var33);
               this.s.d = (int)(this.s.b + var14 * var33);
               if (this.a
                     .a(
                        this.s.a,
                        this.s.b,
                        this.s.b(),
                        this.s.c(),
                        "\\/",
                        com.corrodinggames.rts.gameFramework.f.i.a,
                        false,
                        Color.a(80, 100, 150, 100),
                        this.a.aC,
                        null
                     )
                  && this.a.J()) {
                  var97 += 3.0F * var16;
                  this.a.U = false;
               }

               var93 -= var16 * var33 + 2.0F;
            }

            if (var31) {
               float var98 = 0.4F;
               this.s.a = (int)(var18 + 2.0F);
               this.s.c = (int)(var18 + var17 - 2.0F);
               this.s.b = (int)var92;
               this.s.d = (int)(this.s.b + var14 * var98);
               if (this.a
                     .a(
                        this.s.a,
                        this.s.b,
                        this.s.b(),
                        this.s.c(),
                        "/\\",
                        com.corrodinggames.rts.gameFramework.f.i.a,
                        false,
                        Color.a(80, 100, 150, 100),
                        this.a.aC,
                        null
                     )
                  && this.a.J()) {
                  var97 -= 3.0F * var16;
                  this.a.U = false;
               }

               var92 += var16 * var98 + 2.0F;
            }

            this.b.bO.i();
            this.ay.a(0.0F, var92 - 1.0F, this.b.cl, var93 + 1.0F);
            this.b.bO.a(this.ay);
            if (com.corrodinggames.rts.gameFramework.l.au()) {
               if (this.ad != var7.eh) {
                  this.ae = 0.0F;
                  this.af = var7.br;
               } else if (this.ao != 0.0F) {
                  this.ae = this.ao;
               } else {
                  if (!this.a.I) {
                     this.ao = this.ao + this.ae * var1;
                  }

                  this.ae = com.corrodinggames.rts.gameFramework.f.a(this.ae, var1);
               }
            }

            var7.br = var7.br + (this.ao + var97);
            this.ao = 0.0F;
            float var99 = 0.0F;
            int var34 = (int)(var91 - var93);
            if (var34 > 0) {
               if (var7.br > var34 + var99) {
                  var7.br = var34 + var99;
               }

               if (var7.br < 0.0F - var99) {
                  var7.br = 0.0F - var99;
               }
            } else {
               var7.br = 0.0F;
            }

            var3 = true;
            int var35 = -1;
            float var36 = 0.0F;
            var88 = 0.0F;
            var23 = 0.0F;
            this.c();

            for (com.corrodinggames.rts.game.units.a.s var38 : var12) {
               if (this.a(var38, var6)) {
                  var4++;
                  boolean var39 = this.c(var38, var6);
                  var35++;
                  float var40 = var14 * var38.l();
                  int var41 = var2;
                  if (var38.m() > 0) {
                     var41 = var38.m();
                  }

                  float var42 = var17 / var41;
                  float var43;
                  float var44;
                  if (!var20) {
                     var43 = var40;
                     var44 = var42;
                  } else {
                     var43 = var42;
                     var44 = var40;
                  }

                  boolean var45 = false;
                  if (var23 + var44 - 0.1F > var17) {
                     var45 = true;
                  }

                  if (!var45 && var88 > 0.0F && var43 + 0.1F < var88) {
                     var45 = true;
                  }

                  if (var45) {
                     var36 += var88 + var15;
                     var88 = 0.0F;
                     var23 = 0.0F;
                  }

                  if (var88 < var43) {
                     var88 = var43;
                  }

                  if (!var20) {
                     this.s.a = (int)(var18 + var13);
                     this.s.c = (int)(this.s.a + var42 - var13 * 2.0F);
                     this.s.b = (int)(var36 + var19);
                     this.s.d = (int)(this.s.b + var40);
                     this.s.a((int)var23, 0);
                  } else {
                     this.s.a = (int)(var18 + var13 + var36);
                     this.s.c = (int)(this.s.a + var42 - var13 * 2.0F);
                     this.s.b = (int)var19;
                     this.s.d = (int)(this.s.b + var40);
                     this.s.a(0, (int)var23);
                  }

                  boolean var46 = true;
                  this.t.a(this.s);
                  if (!this.t.b(this.ay)) {
                     var46 = false;
                  }

                  var23 += var44;
                  com.corrodinggames.rts.game.units.a.t var47 = var38.f();
                  boolean var48 = false;
                  if (var47 == com.corrodinggames.rts.game.units.a.t.g
                     || var47 == com.corrodinggames.rts.game.units.a.t.h
                     || var47 == com.corrodinggames.rts.game.units.a.t.i) {
                     var48 = true;
                  }

                  boolean var49 = var39;
                  boolean var50 = a(var38);
                  boolean var51 = var38.G();
                  Paint var52 = this.j;
                  boolean var53 = var49;
                  if (var47 == com.corrodinggames.rts.game.units.a.t.i) {
                     var53 = true;
                  }

                  if (var53) {
                     var52.b(Color.a(70, 100, 100, 100));
                  } else {
                     var52.b(Color.a(50, 170, 100, 100));
                  }

                  if (var50) {
                     var52.b(Color.a(100, 180, 100, 100));
                  }

                  boolean var54 = false;
                  boolean var55 = false;
                  if (this.aa == var7 && this.ab == var38) {
                     var54 = true;
                  }

                  if (this.a.ac == var38) {
                     var54 = true;
                     var55 = true;
                  }

                  if (var54) {
                     var52.b(Color.a(80, 100, 100, 200));
                  }

                  if (var55) {
                     var52.b(Color.a(80, 100, 200, 100));
                  }

                  com.corrodinggames.rts.gameFramework.m.ag var56;
                  if (var51) {
                     var52.c((int)(var52.f() * 0.7F));
                     var56 = this.o;
                  } else {
                     var56 = this.n;
                  }

                  float var57 = 0.0F;
                  if (var46) {
                     var57 = com.corrodinggames.rts.gameFramework.f.c.b(var7, var38, false);
                     if (var38.f() != com.corrodinggames.rts.game.units.a.t.h) {
                        boolean var58 = this.a.a(var38);
                        float var59 = 0.0F;
                        if (var58) {
                           float var60 = (float)(com.corrodinggames.rts.gameFramework.l.V() % 1000L) / 1000.0F;
                           var59 = com.corrodinggames.rts.gameFramework.f.c(com.corrodinggames.rts.gameFramework.f.k(var60 * 180.0F));
                        }

                        if (var57 != 0.0F) {
                           float var103 = com.corrodinggames.rts.gameFramework.f.c(var57) * 0.7F - 0.3F;
                           var103 = com.corrodinggames.rts.gameFramework.f.b(var103, 0.0F, 1.0F);
                           int var61;
                           if (var57 > 0.0F) {
                              var61 = Color.a(110, 210, 210, 210);
                           } else {
                              var61 = Color.a(110, 210, 110, 110);
                           }

                           int var62 = com.corrodinggames.rts.gameFramework.f.a(var61, var52.e(), var103);
                           var52 = this.i;
                           var52.b(var62);
                        }

                        this.a.a(this.s, var52, var56);
                        float var105 = this.d(var38, var6);
                        if (var105 >= 0.0F) {
                           this.l.a(80, 0, 0, 100);
                           this.B.a(this.s);
                           this.B.c = (int)(this.B.c - (1.0F - var105) * this.B.b());
                           this.b.bO.b(this.B, this.l);
                           this.m.a(190, 148, 189, 255);
                           this.b.bO.a(this.B.c, this.B.b, this.B.c, this.B.d, this.l);
                        } else {
                           float var108 = this.e(var38);
                           if (var108 > 0.0F) {
                              this.l.a(80, 100, 0, 0);
                              this.B.a(this.s);
                              this.B.c = (int)(this.B.c - (1.0F - var108) * this.B.b());
                              this.b.bO.b(this.B, this.l);
                              this.m.a(190, 148, 189, 255);
                              this.b.bO.a(this.B.c, this.B.b, this.B.c, this.B.d, this.l);
                           }
                        }

                        int var109 = Color.a(255, 0, 0, 0);
                        if (com.corrodinggames.rts.gameFramework.f.g.bO) {
                           var109 = Color.a(100, 0, 0, 0);
                           if (var51) {
                              var109 = Color.a(50, 155, 155, 155);
                           }
                        }

                        boolean var111 = false;
                        if (var58) {
                           var111 = true;
                           var109 = Color.a((int)(100.0F + 150.0F * var59), 255, 255, 255);
                        }

                        this.a.a(this.s, var109, var111);
                     }
                  }

                  com.corrodinggames.rts.gameFramework.ad var100 = this.a(var38, var35, var12);
                  if (var100 != null && var46) {
                     String var101 = var100.c();
                     float var106 = this.b.bO.a("A", this.a.az);
                     this.b.bO.a(var101, this.s.a + 3, this.s.b + var106 + 1.0F, this.a.az);
                  }

                  boolean var102 = false;
                  com.corrodinggames.rts.game.units.as var107 = var38.i();
                  com.corrodinggames.rts.gameFramework.m.e var110 = var38.j();
                  com.corrodinggames.rts.game.units.am var112 = var38.i(var7);
                  if (var112 != null) {
                     var107 = var112.r();
                  }

                  if (var110 == null && var107 != null) {
                     var110 = var107.z();
                  }

                  if (var110 != null) {
                     Rect var113 = var38.v();
                     if (var113 == null) {
                        var113 = this.B;
                        var113.a(0, 0, var110.m(), var110.l());
                     }

                     float var115 = this.s.c() * 0.7F / var113.c();
                     int var119 = (int)(this.s.d() - var113.b() * 0.5F * var115);
                     int var123 = (int)(this.s.e() - var113.c() * 0.5F * var115);
                     this.p.a(100, 255, 255, 255);
                     RectF var129 = this.C;
                     var129.a(var119, var123, var119 + var113.b() * var115, var123 + var113.c() * var115);
                     this.b.bO.a(var110, var113, var129, this.p);
                     var102 = true;
                  } else if (var107 != null) {
                     float var63 = this.s.d();
                     float var64 = this.s.e();
                     if (var57 > 0.5) {
                        var64++;
                     }

                     if (var57 < -0.5) {
                        var64--;
                     }

                     float var65 = this.s.c() * 0.7F;
                     float var66 = this.s.c() * 0.95F;
                     if (com.corrodinggames.rts.gameFramework.f.g.bO) {
                        var65 = this.s.c() * 0.4F;
                        var66 = this.s.c() * 0.85F;
                     }

                     this.x.a(this.s);
                     if (this.x.b(this.ay)) {
                        this.b.bO.i();
                        this.b.bO.a(this.x);
                        com.corrodinggames.rts.game.units.ar.a(var107, var63, var64, 0.0F, 0.0F, var7.bX, var65, var66, false, false, var38.t(), var112);
                        if (var112 != null) {
                           float var67 = var112.x();
                           float var68 = var112.bV();
                           if (var68 != -1.0F && var38.t(var7)) {
                              byte var136 = 120;
                              short var139 = 200;
                              int var142 = com.corrodinggames.rts.gameFramework.f.b(200, 0, 0, 150);
                              int var145 = com.corrodinggames.rts.gameFramework.f.b(120, 0, 0, 230);
                              Paint var147 = com.corrodinggames.rts.gameFramework.utility.y.a(var142, Paint$Style.a);
                              Paint var149 = com.corrodinggames.rts.gameFramework.utility.y.a(var145, Paint$Style.b);
                              byte var150 = 3;
                              int var151 = (int)(this.x.b() / 3.0F) - 3;
                              byte var152 = 0;
                              int var153 = var151 * 2;
                              this.C.a(var63 - var151, var64 + var152, var63 - var151 + var153 * var68, var64 + var152 + var150);
                              this.b.bO.a(this.C, var147);
                              this.C.a(var63 - var151, var64 + var152, var63 - var151 + var153, var64 + var152 + var150);
                              this.b.bO.a(this.C, var149);
                           } else if (var67 != -1.0F && var38.s(var7)) {
                              byte var69 = 120;
                              short var70 = 200;
                              int var71 = com.corrodinggames.rts.gameFramework.f.b(200, 0, 150, 0);
                              int var72 = com.corrodinggames.rts.gameFramework.f.b(120, 0, 230, 0);
                              Paint var73 = com.corrodinggames.rts.gameFramework.utility.y.a(var71, Paint$Style.a);
                              Paint var74 = com.corrodinggames.rts.gameFramework.utility.y.a(var72, Paint$Style.b);
                              byte var75 = 3;
                              int var76 = (int)(this.x.b() / 3.0F) - 3;
                              byte var77 = 0;
                              int var78 = var76 * 2;
                              this.C.a(var63 - var76, var64 + var77, var63 - var76 + var78 * var67, var64 + var77 + var75);
                              this.b.bO.a(this.C, var73);
                              this.C.a(var63 - var76, var64 + var77, var63 - var76 + var78, var64 + var77 + var75);
                              this.b.bO.a(this.C, var74);
                           }
                        }

                        this.b.bO.j();
                     }

                     var102 = true;
                  }

                  com.corrodinggames.rts.gameFramework.m.e var114 = var38.h(var7);
                  if (var114 != null) {
                     Rect var116 = var38.v();
                     if (var116 == null) {
                        var116 = this.B;
                        var116.a(0, 0, var114.m(), var114.l());
                     }

                     float var120 = this.s.c() * 0.7F / var116.c();
                     int var124 = (int)(this.s.d() - var116.b() * 0.5F * var120);
                     int var130 = (int)(this.s.e() - var116.c() * 0.5F * var120);
                     this.p.b(var38.J());
                     RectF var133 = this.C;
                     var133.a(var124, var130, var124 + var116.b() * var120, var130 + var116.c() * var120);
                     this.b.bO.a(var114, var116, var133, this.p);
                     var102 = true;
                  }

                  if (var46) {
                     String var117 = var38.d();
                     if (var50) {
                        this.b.bO.a(this.T, this.s.a + 25, this.s.g(), null);
                     }

                     float var121 = this.b.bO.b(var117, this.a.aC);
                     if (var121 > this.s.b() - 2) {
                        float var125 = this.b.bO.b(var117, this.a.aB);
                        if (var125 > this.s.b() - 2) {
                           this.i.a(this.a.aA);
                        } else {
                           this.i.a(this.a.aB);
                        }
                     } else {
                        this.i.a(this.a.aC);
                     }

                     if (!var53) {
                        this.i.b(Color.a(255, 0, 100, 0));
                     }

                     if (var47 == com.corrodinggames.rts.game.units.a.t.b) {
                        this.i.a(255, 255, 255, 255);
                     } else if (var47 != com.corrodinggames.rts.game.units.a.t.c && var47 != com.corrodinggames.rts.game.units.a.t.f) {
                        if (var47 == com.corrodinggames.rts.game.units.a.t.d) {
                           com.corrodinggames.rts.game.units.as var126 = var38.i();
                           if (var126 != null && var126.g() > 1) {
                              if (!var53) {
                                 this.i.a(255, 117, 120, 15);
                              } else {
                                 this.i.a(255, 235, 240, 30);
                              }
                           }
                        } else if (var48) {
                           this.i.a(155, 255, 255, 255);
                        }
                     } else if (!var53) {
                        this.i.a(255, 19, 101, 94);
                     } else {
                        this.i.a(255, 39, 202, 189);
                     }

                     int var127 = this.b.bO.a(var117, this.i);
                     float var131 = this.s.g() + var127 / 2;
                     if (var48) {
                        var131 = this.s.g();
                     }

                     if (var102 && !var117.contains("\n")) {
                        if (var48) {
                           var131 = this.s.d - var127 / 2 - 1;
                        } else {
                           var131 = this.s.d - 6;
                        }
                     }

                     if (var48) {
                        com.corrodinggames.rts.gameFramework.m.aa.a(var117, this.s.f(), var131, this.i);
                     } else {
                        this.b.bO.a(var117, this.s.f(), var131, this.i);
                     }
                  }

                  boolean var118 = false;
                  boolean var122 = false;
                  boolean var128 = false;
                  if (var100 != null && var100.a()) {
                     var118 = true;
                     var128 = true;
                  }

                  this.u.a(this.s);
                  if (com.corrodinggames.rts.gameFramework.l.au()) {
                     com.corrodinggames.rts.gameFramework.f.b(this.u, 2.0F);
                  }

                  this.a.a(this.u.a, this.u.b, this.u.b(), this.u.c());
                  if (!this.d && this.u.b((int)this.a.z, (int)this.a.A) && this.ay.b((int)this.a.z, (int)this.a.A)) {
                     var5 = true;
                     if (com.corrodinggames.rts.gameFramework.l.av()) {
                        var122 = true;
                     }

                     if ((this.a.U || this.a.I) && this.a.U && this.a.J()) {
                        this.a.U = false;
                        var118 = true;
                     }
                  }

                  if (com.corrodinggames.rts.gameFramework.l.av() && this.a.ac == null) {
                     if (var122) {
                        this.aa = var7;
                        this.ab = var38;
                        this.ac = var36 + var19;
                     } else if (com.corrodinggames.rts.game.units.a.s.a(this.ab, var38)) {
                        this.aa = null;
                        this.ab = null;
                     }
                  }

                  boolean var132 = false;
                  if (var118 && !var128 && this.b.bQ.mouseSupport && this.b.e(2)) {
                     var132 = true;
                  }

                  if (var118) {
                     com.corrodinggames.rts.gameFramework.f.g.K();
                     if (var38.c(var7, var132)) {
                        var118 = false;
                     }

                     if (this.b.cb.j()) {
                        var118 = false;
                     }

                     if (!this.c(var38)) {
                        var118 = false;
                     }
                  }

                  if (var118) {
                     if (var38.e() == com.corrodinggames.rts.game.units.a.u.a || var38.e() == com.corrodinggames.rts.game.units.a.u.c) {
                        this.a.ac = null;
                        boolean var135 = false;
                        if (var128) {
                           var135 = true;
                        } else if (!var38.u()) {
                           var135 = true;
                        } else {
                           if (var38.k(var7)) {
                              var135 = true;
                           } else if (this.aa == var7 && com.corrodinggames.rts.game.units.a.s.a(this.ab, var38)) {
                              var135 = true;
                           }

                           this.aa = var7;
                           this.ab = var38;
                           this.ac = var36 + var19;
                        }

                        if (var135) {
                           byte var138 = 1;
                           if (var38.g()) {
                              if (this.a.a(this.b)) {
                                 var138 = 5;
                              }

                              if (this.a.b(this.b)) {
                                 var138 = 10;
                              }
                           }

                           boolean var141 = false;
                           if (!var128) {
                              boolean var143 = false;
                              if (var7 != null && var38.b(var7, false) != -1) {
                                 var143 = true;
                              }

                              if (var132 && var143) {
                                 var141 = true;
                              }
                           }

                           if (a(var38)) {
                              this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                           } else if (!var49 && !var141) {
                              this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                           } else {
                              boolean var144 = var38.g();
                              if (var144 && !var141 && this.b.bs.x() <= this.b.bs.w()) {
                                 this.a.b(this.al);
                              }

                              if (var144) {
                                 if (!var141) {
                                    this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.h, 0.5F);
                                 } else {
                                    this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.i, 0.5F);
                                 }
                              } else {
                                 this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.g, 0.8F);
                              }

                              com.corrodinggames.rts.gameFramework.f.c.a(var7, var38, var141, false);

                              for (int var146 = 0; var146 < var138; var146++) {
                                 com.corrodinggames.rts.gameFramework.e var148 = this.a.x();
                                 if (!var38.I()) {
                                    this.a.a(var148, var38);
                                 } else {
                                    this.a.a(var148, var38, var141);
                                 }

                                 if (var141) {
                                    var148.g = true;
                                 }

                                 var148.a(var38.z());
                                 if (!var141) {
                                    this.a.a(var38, null, null, var148);
                                 }
                              }
                           }
                        }
                     } else if (var38.e() != com.corrodinggames.rts.game.units.a.u.m
                        && var38.e() != com.corrodinggames.rts.game.units.a.u.l
                        && var38.e() != com.corrodinggames.rts.game.units.a.u.j) {
                        if (var38.e() == com.corrodinggames.rts.game.units.a.u.d
                           || var38.e() == com.corrodinggames.rts.game.units.a.u.e
                           || var38.e() == com.corrodinggames.rts.game.units.a.u.f
                           || var38.e() == com.corrodinggames.rts.game.units.a.u.g) {
                           boolean var134 = false;
                           boolean var137 = false;
                           if (var38.e() == com.corrodinggames.rts.game.units.a.u.g) {
                              var137 = true;
                           }

                           if (var132 && var137) {
                              var134 = true;
                           }

                           if (var134) {
                              com.corrodinggames.rts.gameFramework.e var140 = this.a.x();
                              if (!var38.I()) {
                                 this.a.a(var140, var38);
                              } else {
                                 this.a.a(var140, var38, var134);
                              }

                              var140.g = true;
                              var140.a(var38.z());
                           } else {
                              com.corrodinggames.rts.gameFramework.l.e("Clicked button: actionActive: " + var49);
                              if (!var49) {
                                 this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                              } else {
                                 com.corrodinggames.rts.gameFramework.f.c.a(var7, var38, false, false);
                                 this.aa = null;
                                 this.ab = null;
                                 this.a.ac = var38;
                              }
                           }
                        } else if (var38.e() == com.corrodinggames.rts.game.units.a.u.b) {
                           if (a(var38)) {
                              this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                           } else if (!var49) {
                              this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                           } else {
                              this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.g, 0.8F);
                           }

                           com.corrodinggames.rts.gameFramework.f.c.a(var7, var38, false, false);
                           this.aa = null;
                           this.ab = null;
                           if (this.a.ac == null) {
                              this.a.ai = false;
                           }

                           this.a.aa = var7;
                           this.a.ac = var38;
                           this.a.af = 0.0F;
                           this.a.aq = -99.0F;
                           this.a.ar = -99.0F;
                           if (!this.a.ae) {
                              this.a.ag = this.b.cI * this.b.cX;
                              this.a.ah = this.b.cJ * this.b.cX;
                           }

                           this.a.ae = true;
                           this.b.bL.e();
                        } else if (var38.e() == com.corrodinggames.rts.game.units.a.u.k) {
                           com.corrodinggames.rts.gameFramework.f.c.a(var7, var38, false, false);
                           var38.c(var7);
                        } else {
                           if (var38.e() != com.corrodinggames.rts.game.units.a.u.i) {
                              throw new RuntimeException("unknown gui action:" + var38.e());
                           }

                           if (var38.C()) {
                              this.aa = var7;
                              this.ab = var38;
                              this.ac = var36 + var19;
                              this.a.ac = null;
                           }
                        }
                     } else if (var132) {
                        if (var38 != null && var38.equals(this.a.ac)) {
                           this.a.l();
                        }
                     } else if (!var49) {
                        this.b.bM.b(com.corrodinggames.rts.gameFramework.a.e.l, 0.8F);
                     } else {
                        com.corrodinggames.rts.gameFramework.f.c.a(var7, var38, false, false);
                        this.aa = null;
                        this.ab = null;
                        this.a.ac = var38;
                     }
                  }

                  if (this.ab == var38) {
                     var10 = var39;
                  }
               }
            }

            this.b.bO.j();
            this.ay.f();
         }
      }

      if (var7 == null || var7 != this.aa) {
         this.aa = null;
      } else if (this.ab != null) {
         boolean var80 = true;
         if (com.corrodinggames.rts.gameFramework.l.av()) {
            var80 = false;
         }

         boolean var81 = false;
         if (this.ab.u()) {
            var81 = true;
         }

         if (com.corrodinggames.rts.gameFramework.l.av() && this.ab.h()) {
            var81 = true;
         }

         if (var81) {
            boolean var82 = true;
            if (!var10) {
               var82 = false;
            }

            if (this.a.a(this.ab, var80, this.aa, !var82, true, this.ac, false)) {
               this.aa = null;
            }
         }
      }

      if (com.corrodinggames.rts.gameFramework.l.av() && !var5) {
         this.aa = null;
         this.ab = null;
      }

      return var4;
   }

   float i() {
      float var1 = this.b.cm / 14.0F / this.b.cj;
      var1 = com.corrodinggames.rts.gameFramework.f.b(var1, 25.0F * this.b.cj, 40.0F * this.b.cj);
      return (float)(var1 * 0.9);
   }

   void a(float var1, int var2) {
      boolean var3 = true;
      if (var2 == 0) {
         var3 = true;
      }

      if (com.corrodinggames.rts.gameFramework.f.g.a) {
         var3 = false;
      }

      if (this.a.aX > 0) {
         if (this.a.f != null && this.a.aX == 1 && this.a.f.cG) {
            var3 = false;
         }

         if (var3) {
            float var4 = this.i();
            if (this.a
                  .b(
                     (int)(this.b.cl - this.b.bW.c + 2.0F),
                     this.b.bW.b() + 2,
                     (int)(this.b.bW.c - 4.0F),
                     (int)var4,
                     this.ag,
                     com.corrodinggames.rts.gameFramework.f.i.c,
                     false,
                     Color.a(140, 100, 100, 100)
                  )
               && !this.a.T) {
               this.a.d();
               this.a.l();
               this.a.y();
            }
         }

         com.corrodinggames.rts.game.n var18 = null;
         boolean var5 = false;
         this.az.clear();
         com.corrodinggames.rts.game.units.am var6 = null;
         com.corrodinggames.rts.game.units.am[] var7 = this.a.bZ.a();
         int var8 = 0;

         for (int var9 = this.a.bZ.size(); var8 < var9; var8++) {
            com.corrodinggames.rts.game.units.am var10 = var7[var8];
            if (var10.cG) {
               var6 = var10;
               if (this.a.m(var10)) {
                  com.corrodinggames.rts.game.units.as var11 = var10.r();
                  Integer var12 = (Integer)this.az.get(var11);
                  if (var12 == null) {
                     this.az.put(var11, 1);
                  } else {
                     this.az.put(var11, var12 + 1);
                  }

                  var5 = true;
               } else {
                  var18 = var10.bX;
               }
            }
         }

         boolean var19 = this.b.bv;
         if (var18 != null && this.b.bs != null && var18.b(this.b.bs)) {
            var19 = true;
         }

         int var20 = (int)this.h();
         int var21 = var20 + 2;
         int var22 = (int)(10.0F * this.b.cj);
         float var23 = this.b.bW.b() + var20 + 30;
         float var13 = var23;
         float var14 = this.b.cl - this.b.cq + var22;
         var13 += 5.0F;
         if (var6 != null) {
            var13 += var21;
            var13 += var21 * var2;
            if (this.a.t) {
               var13 -= 2 * var21 * 0.4F;
            }
         }

         this.s.a((int)var14, (int)var13, (int)(var14 + this.b.cq - var22 * 2), (int)(var13 + var20));
         boolean var15 = false;
         if (!com.corrodinggames.rts.gameFramework.f.g.bQ) {
            if (var2 < 3 && !var5 && var18 != null) {
               Paint var16 = this.a.aF;
               if (this.b.bs.d(var18)) {
                  var16 = this.a.aG;
               }

               String var17 = this.a(var18);
               this.a.a(var17, this.s, var16, var16);
               var15 = true;
            }

            if (this.a.q() == 1 && var6 != null && (var6.cq() <= 3 || var18 != null && !var19)) {
               String var26 = this.a(var6, false);
               if (var15) {
                  var26 = "\n" + var26;
                  var26 = "\n" + var26;
                  var26 = "\n" + var26;
               }

               Paint var29 = this.i;
               var29.a();
               var29.b(Color.a(50, 100, 100, 100));
               this.a.a(var26, this.s, this.a.aH, this.a.aH);
            }
         }
      }
   }

   public String a(com.corrodinggames.rts.game.n var1) {
      String var2 = "";
      boolean var3 = false;
      if (this.b.bs.b()) {
         var3 = true;
      } else if (this.b.bs.d(var1)) {
         var2 = var2 + this.ah;
      } else if (this.b.bs.c(var1)) {
         var2 = var2 + this.ai;
      } else {
         var3 = true;
      }

      if (var3) {
         if (var1 == com.corrodinggames.rts.game.n.i) {
            var2 = var2 + this.aj;
         } else {
            var2 = var2 + "Team - " + var1.h();
         }
      }

      var2 = var2 + "\n";
      if (var1.v != null) {
         var2 = var2 + var1.v;
      }

      if (!var1.w && this.b.N() && var1.B()) {
         var2 = var2 + "\n";
         var2 = var2 + "(disconnected)";
      }

      return var2;
   }

   public String a(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      String var3 = "";
      if (var2) {
         var3 = var3 + var1.r().e() + "\n";
      }

      if (var1.g() > 0.0F) {
         com.corrodinggames.rts.game.units.custom.d.b var4 = var1.cM();
         float var5 = var1.cu / var1.cv;
         com.corrodinggames.rts.game.units.custom.d.b var6 = com.corrodinggames.rts.game.units.custom.d.b.a(var4, var5);
         boolean var7 = false;
         String var8 = var6.a(true, true, 3, var7);
         var3 = var3 + var8;
      } else {
         var3 = var3 + (int)Math.ceil(var1.cu) + "/" + (int)var1.cv + "\n";
      }

      if (var1.cA != 0.0F) {
         var3 = var3 + "(" + (int)var1.cx + "/" + (int)var1.cA + ")\n";
      }

      com.corrodinggames.rts.game.units.custom.d.b var10 = var1.dq();
      com.corrodinggames.rts.game.units.custom.e.f var11 = var1.cz();
      if (var10 != null) {
         var11 = com.corrodinggames.rts.game.units.custom.e.f.d(var11);
         var11.a(var10);
      }

      if (!var11.c()) {
         for (com.corrodinggames.rts.game.units.custom.e.e var13 : var11.b) {
            if (var13.b != 0.0 && !var13.a.a()) {
               var3 = var3 + var13.a.a(var13.b, true, false) + "\n";
            }
         }
      }

      return com.corrodinggames.rts.gameFramework.f.j(var3);
   }

   public static String a(com.corrodinggames.rts.game.units.a.s var0, boolean var1) {
      String var2;
      if (var1) {
         var2 = "\n";
      } else {
         var2 = " | ";
      }

      String var3 = "";
      if (var0 instanceof com.corrodinggames.rts.game.units.a.w) {
         com.corrodinggames.rts.game.units.a.w var4 = (com.corrodinggames.rts.game.units.a.w)var0;
         float var5 = var4.K();
         if (var5 < 1.0F) {
            com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
            float var7 = -1.0F;
            com.corrodinggames.rts.game.units.am[] var8 = var6.bS.bZ.a();
            int var9 = 0;

            for (int var10 = var6.bS.bZ.size(); var9 < var10; var9++) {
               com.corrodinggames.rts.game.units.am var11 = var8[var9];
               float var12 = var11.cx();
               if (var7 == -1.0F || var12 < var7) {
                  var7 = var12;
               }
            }

            if (var7 == -1.0F) {
               var7 = 1.0F;
            }

            float var13 = 1.0F / (var4.K() * var7 * 60.0F) + 1.0E-4F;
            var3 = var3 + com.corrodinggames.rts.gameFramework.f.h(var13) + var2;
         }
      }

      return com.corrodinggames.rts.gameFramework.f.a(var3, var2);
   }

   public static String a(com.corrodinggames.rts.game.units.am var0, boolean var1, boolean var2, boolean var3) {
      String var4;
      if (var2) {
         var4 = "\n";
      } else {
         var4 = " | ";
      }

      String var5 = "";
      com.corrodinggames.rts.game.units.custom.j var6 = null;
      com.corrodinggames.rts.game.units.custom.l var7 = null;
      if (var0 instanceof com.corrodinggames.rts.game.units.custom.j) {
         var6 = (com.corrodinggames.rts.game.units.custom.j)var0;
         var7 = var6.x;
      }

      if (var1) {
         var5 = var5 + var0.r().e() + var4;
      }

      if (var7 == null || !var7.aO) {
         if (!var3) {
            var5 = var5 + "HP: " + (int)Math.ceil(var0.cu) + "/" + (int)var0.cv + var4;
         } else {
            var5 = var5 + "HP: " + (int)var0.cv + var4;
         }
      }

      if (var0.cA != 0.0F) {
         if (!var3) {
            var5 = var5 + "Shield: " + (int)var0.cx + "/" + (int)var0.cA + var4;
         } else {
            var5 = var5 + "Shield: " + (int)var0.cA + var4;
         }
      }

      if (var6 != null) {
         float var8 = var6.y.l;
         if (var8 >= 1.0F) {
            var5 = var5 + "Armour: " + (int)var8 + var4;
         }
      }

      com.corrodinggames.rts.game.units.custom.d.b var23 = var0.dq();
      float var9 = var0.cy();
      if (var23 != null) {
         var9 += var23.a();
      }

      if (var9 != 0.0F) {
         if (var9 < 0.0F) {
            var5 = var5 + "Income: -$" + com.corrodinggames.rts.gameFramework.f.a(-var9, 1) + var4;
         } else {
            var5 = var5 + "Income: +$" + com.corrodinggames.rts.gameFramework.f.a(var9, 1) + var4;
         }
      }

      if (var0 instanceof com.corrodinggames.rts.game.units.y) {
         com.corrodinggames.rts.game.units.y var10 = (com.corrodinggames.rts.game.units.y)var0;
         if (var10.bd() != 0.0F && !var3) {
            var5 = var5 + "Energy: " + com.corrodinggames.rts.gameFramework.f.g(var0.cB) + "/" + com.corrodinggames.rts.gameFramework.f.g(var10.bd()) + var4;
         }

         float var11 = var10.z();
         if (!var10.aR()) {
            var11 = 0.0F;
         }

         if (var11 != 0.0F) {
            var5 = var5 + "Speed: " + com.corrodinggames.rts.gameFramework.f.g(var11) + var4;
         }

         if (var10.l()) {
            ArrayList var12 = var10.aX();
            if (var12.size() > 0) {
               var5 = var5 + "Attack: ";
               boolean var13 = true;

               for (com.corrodinggames.rts.game.units.aa var15 : var12) {
                  if (!var13) {
                     var5 = var5 + ", ";
                  }

                  var13 = false;
                  var5 = var5 + com.corrodinggames.rts.gameFramework.f.g(var15.a);
                  if (var15.d > 1) {
                     var5 = var5 + "x" + var15.d;
                  }

                  var5 = var5 + "/" + com.corrodinggames.rts.gameFramework.f.g(var15.a()) + "s";
               }

               var5 = var5 + var4;
            }
         }

         float var27 = var10.m();
         if (!var10.l()) {
            var27 = 0.0F;
         }

         if (var27 != 0.0F) {
            var5 = var5 + "Range: " + com.corrodinggames.rts.gameFramework.f.g(var27) + var4;
         }

         if (var3 && var10.ck()) {
            var5 = var5 + "Upgradable" + var4;
         }
      }

      if (!var3 && var0.cU > 0) {
         var5 = var5 + "Kills: " + var0.cU + var4;
      }

      boolean var24 = false;
      if (com.corrodinggames.rts.gameFramework.l.B().bl) {
         var5 = var5 + "\n";
         var5 = var5 + "--Debug--" + var4;
         com.corrodinggames.rts.game.units.as var25 = var0.r();
         var5 = var5 + "name: " + var25.i() + var4;
         if (var25 instanceof com.corrodinggames.rts.game.units.custom.l) {
            com.corrodinggames.rts.gameFramework.i.b var28 = ((com.corrodinggames.rts.game.units.custom.l)var25).J;
            if (var28 != null) {
               String var32 = var28.a();
               var32 = com.corrodinggames.rts.gameFramework.f.a(var32, 30);
               var5 = var5 + "(mod: " + var32 + ")" + var4;
            }
         }

         if (var0.eh != 0L) {
            var5 = var5 + "id: " + var0.eh + var4;
         }

         if (var0.cF != 0) {
            String var29 = "";

            for (int var34 = 0; var34 < 32; var34++) {
               if (com.corrodinggames.rts.game.units.custom.d.b.a(var0.cF, var34)) {
                  if (var29.length() > 0) {
                     var29 = var29 + ",";
                  }

                  var29 = var29 + var34;
               }
            }

            var5 = var5 + "flags: " + var29 + var4;
         }

         if (var0.cE != 0) {
            var5 = var5 + "ammo: " + var0.cE + var4;
         }

         if (!var0.cp) {
            var5 = var5 + "x: " + com.corrodinggames.rts.gameFramework.f.g(var0.eo) + var4;
            var5 = var5 + "y: " + com.corrodinggames.rts.gameFramework.f.g(var0.ep) + var4;
         }

         if (var0.cc != 0.0F || var0.cd != 0.0F) {
            var5 = var5 + "x/y speed: " + com.corrodinggames.rts.gameFramework.f.g(var0.cc) + ", " + com.corrodinggames.rts.gameFramework.f.g(var0.cd) + var4;
         }

         if (!var0.cp) {
            var5 = var5 + "height: " + com.corrodinggames.rts.gameFramework.f.g(var0.eq) + var4;
            var5 = var5 + "dir: " + com.corrodinggames.rts.gameFramework.f.g(var0.cg) + var4;
         }

         if (var0.cm < 1.0F) {
            var5 = var5 + "built: " + com.corrodinggames.rts.gameFramework.f.g(var0.cm) + var4;
         }

         if (var0 instanceof com.corrodinggames.rts.game.units.custom.j) {
            com.corrodinggames.rts.game.units.custom.j var30 = (com.corrodinggames.rts.game.units.custom.j)var0;
            var5 = var5 + "frame: " + var30.a + var4;
            var5 = var5 + "drawLayer: " + var30.em + var4;
            if (var30.de() != null) {
               var5 = var5 + "tags: " + var30.de() + var4;
            }

            if (var30.cO != null) {
               var5 = var5 + "attachedTo: " + var30.cO.cB() + var4;
            }

            if (var30.bu != null && !var30.bu.bV) {
               var5 = var5 + "customTarget1: " + var30.bu.cB() + var4;
            }

            if (var30.bv != null && !var30.bv.bV) {
               var5 = var5 + "customTarget2: " + var30.bv.cB() + var4;
            }

            if (var30.bA != -9999) {
               var5 = var5 + "customTimer: " + com.corrodinggames.rts.gameFramework.f.h(var30.bA / 1000.0F) + var4;
            }

            if (var30.bw != null && !var30.bw.isEmpty()) {
               var5 = var5 + "-- memory --: " + var4 + var30.bw.debugMemory(true, true) + var4;
            }
         }

         var24 = true;
      }

      com.corrodinggames.rts.game.units.custom.e.f var26 = var0.df();
      if (var26 != null && !var26.c()) {
         String var31 = var26.a(var2, true, 10, var24, false);
         if (!var31.equals("")) {
            var5 = var5 + var31 + var4;
         }
      }

      return com.corrodinggames.rts.gameFramework.f.a(var5, var4);
   }

   void j() {
      for (am var2 : this.aA) {
         var2.h = true;
      }
   }

   void k() {
      for (am var2 : this.aA) {
         var2.b();
      }

      this.am = null;
      this.an = 0.0F;
   }

   void a(int var1, int var2, int var3, String var4, String var5, Paint var6, float var7) {
      int var8 = (int)(var3 * 2.5);
      int var9 = (int)(40.0F * this.b.cj);
      int var10 = var1 + var3 / 2;
      int var11 = (int)(var2 - var9 - 35.0F * this.b.cj);
      this.aB.a(var10 - var8 / 2, var11, var8, var9);
      this.a.a(this.aB.a, this.aB.b, this.aB.c, this.aB.d, "", Color.a(180, 100, 100, 100), this.a.aC, false, null, null);
      this.s.a(this.aB.a, this.aB.b, this.aB.c, this.aB.d);
      this.s.c = (int)(this.s.c * var7);
      this.b.bO.c(this.s, var6);
      this.b.bO.a(var4, var10, var11 + (this.a.aC.k() + 5.0F) * 1.0F, this.a.aC);
      this.b.bO.a(var5, var10, var11 + (this.a.aC.k() + 5.0F) * 2.0F, this.a.aC);
   }

   void a(float var1, boolean var2) {
      float var3 = this.b.cj * 0.7F;
      if (com.corrodinggames.rts.gameFramework.l.au() && var3 < 0.7) {
         var3 = 0.7F;
      }

      int var4 = this.U.m();
      int var5 = (int)(var4 * var3);
      int var6 = 4 + var5 / 2;
      int var7 = 4 + var5 / 2;
      if (this.b.g(111)) {
         boolean var8 = false;
         if (!this.a.u) {
            var8 = this.a.l();
         }

         if (!var8) {
            this.a.u = !this.a.u;
         }
      }

      if (this.a.u) {
         this.aC += 0.008F * var1;
         if (this.aC > 1.0F) {
            this.aC = 0.0F;
         }

         float var31 = com.corrodinggames.rts.gameFramework.f.j(this.aC * 180.0F);
         this.h.c(150 + (int)(100.0F * var31));
      } else {
         this.aC = 0.0F;
         this.h.c(80);
      }

      this.v.a(var6, var7, var6 + var5, var7 + var5);
      this.v.a(-(var5 / 2), -(var5 / 2));
      if (var2) {
         this.b.bO.a(this.U, this.v.a, this.v.b, this.h, 0.0F, var3);
         if (this.b.bQ.newRender) {
            this.B.a(this.v.d() - 4, this.v.e() - 4, this.v.d() + 4, this.v.e() + 4);
            this.p.a(100, 0, 155, 0);
            this.b.bO.b(this.B, this.p);
         }
      }

      if (com.corrodinggames.rts.gameFramework.l.au()) {
         com.corrodinggames.rts.gameFramework.f.a(this.v, 4.0F);
      }

      if (this.a.U && !this.a.T && this.v.b((int)this.a.x, (int)this.a.y)) {
         this.a.U = false;
         this.a.u = !this.a.u;
      }

      this.a.a(this.v);
      if (this.b.cb.j()) {
         this.h.c(80);
         if (this.b.cb.v != 1) {
            this.h.c(200);
         }

         var4 = this.W.q;
         var5 = (int)(var4 * this.b.cj * 1.6F);
         var6 = (int)(this.b.cF / 2.0F);
         var7 = 7 + (int)this.a.aE.k();
         String var32 = com.corrodinggames.rts.gameFramework.f.a((long)(this.b.by / 1000));
         this.b.bO.a(var32, var6, var7, this.a.aE);
         var7 += var5 / 2 + 10;
         var6 += var5 / 2 + 5;
         this.v.a(var6, var7, var6 + var5, var7 + var5);
         this.v.a(-this.v.b() / 2, -this.v.c() / 2);
         if (var2) {
            this.b.bO.a(this.W, this.v.a, this.v.b, this.h, 0.0F, var5 / var4);
         }

         if (this.a.U && !this.a.T && this.v.b((int)this.a.x, (int)this.a.y)) {
            this.a.U = false;
            this.b.cb.b();
         }

         if (this.b.bt != 1.0F && var2) {
            this.b.bO.a("x" + this.b.bt, this.v.d() + var5 / 2, this.v.e(), this.a.aC);
         }

         com.corrodinggames.rts.gameFramework.m.e var9 = this.V;
         var4 = var9.q;
         var5 = (int)(var4 * this.b.cj * 1.6F);
         var6 -= var5 + 5;
         this.v.a(var6, var7, var6 + var5, var7 + var5);
         this.v.a(-this.v.b() / 2, -this.v.c() / 2);
         if (var2) {
            this.b.bO.a(var9, this.v.a, this.v.b, this.h, 0.0F, var5 / var4);
         }

         if (this.a.U && !this.a.T && this.v.b((int)this.a.x, (int)this.a.y)) {
            this.a.U = false;
            this.b.cb.a();
         }

         var9 = this.X;
         var6 = (int)(this.b.cl - this.b.cq - (var5 + 5));
         this.v.a(var6, var7, var6 + var5, var7 + var5);
         this.v.a(-this.v.b() / 2, -this.v.c() / 2);
         if (var2) {
            this.b.bO.a(var9, this.v.a, this.v.b, this.h, 0.0F, var5 / var4);
         }

         if (this.a.U && !this.a.T && this.v.b((int)this.a.x, (int)this.a.y)) {
            com.corrodinggames.rts.gameFramework.g.a var10 = this.b.cg;
            if (var10 != null) {
               var10.c();
            }
         }
      }

      if (this.a.u) {
         this.b.cU = false;
         int var33 = this.b.a(190);
         this.s.a = (int)(this.b.cF / 2.0F - var33 / 2);
         this.s.c = (int)(this.b.cF / 2.0F + var33 / 2);
         int var35 = this.b.a(34);
         int var36 = var35 + this.b.a(15);
         Menu var11 = this.o();
         int var12 = 1 + var11.size();
         int var13 = this.b.a(50) + var36 * var12;
         this.s.b = (int)(this.b.cp - var13 / 2);
         this.s.d = (int)(this.b.cp + var13 / 2);
         if (var2) {
            this.a.bt.c(this.b.bO, this.s);
         }

         int var14 = this.s.b + this.b.a(40);
         int var15 = this.b.a(152);
         int var16 = (int)(this.b.cF / 2.0F - var15 / 2);
         int var17 = var14;
         int var18 = Color.a(140, 100, 100, 100);
         if (this.a
            .a(
               var16,
               var17,
               var15,
               var35,
               com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.resume"),
               com.corrodinggames.rts.gameFramework.f.i.a,
               false,
               var18,
               this.a.aD,
               this.a.br
            )) {
            this.a.U = false;
            this.a.aV = 40.0F;
            this.a.u = false;
         }

         var17 += var36;

         for (int var19 = 0; var19 < var11.size(); var19++) {
            MenuItem var20 = var11.getItem(var19);
            if (this.a
               .a(var16, var17, var15, var35, var20.getTitle().toString(), com.corrodinggames.rts.gameFramework.f.i.a, false, var18, this.a.aD, this.a.br)) {
               this.a(var20.getItemId());
               this.a.U = false;
               this.a.aV = 40.0F;
            }

            var17 += var36;
         }

         this.a.a(this.s);
      }
   }

   public void l() {
      this.a(20);
   }

   public void m() {
      this.a(21);
   }

   public void n() {
      this.a(16);
   }

   void a(int var1) {
      com.corrodinggames.rts.appFramework.f var2 = this.b.ao;
      if (var2 == null) {
         com.corrodinggames.rts.gameFramework.l.b("selectMenuOption: gameView==null");
      } else {
         com.corrodinggames.rts.appFramework.g var3 = var2.i();
         if (var3 == null) {
            com.corrodinggames.rts.gameFramework.l.b("selectMenuOption: inGameActivity==null");
         } else {
            var3.c(var1);
         }
      }
   }

   Menu o() {
      this.aD.clear();
      com.corrodinggames.rts.appFramework.f var1 = this.b.ao;
      if (var1 == null) {
         com.corrodinggames.rts.gameFramework.l.b("selectMenuOption: gameView==null");
         return this.aD;
      } else {
         com.corrodinggames.rts.appFramework.g var2 = var1.i();
         if (var2 == null) {
            com.corrodinggames.rts.gameFramework.l.b("selectMenuOption: inGameActivity==null");
            return this.aD;
         } else {
            var2.a(this.aD);
            return this.aD;
         }
      }
   }

   void e(float var1) {
      float var2 = 30.0F * this.b.cj;
      int var3 = (int)(this.b.cH - var2);
      int var4 = var3;
      int var5 = (int)(this.b.cl - this.b.cq + 10.0F);
      int var6 = (int)(this.b.cq - 20.0F) / 3;
      int var7 = var6 - 5;
      byte var8 = 100;
      byte var9 = 50;

      for (int var10 = 0; var10 < this.aA.size(); var10++) {
         am var11 = (am)this.aA.get(var10);
         if (var11.h) {
            var11.e();
            var11.h = false;
         }

         var11.d();
         if (this.b.bQ.keyboardSupport && var10 < this.b.bT.ai.length) {
            if (this.b.bT.ak[var10].a()) {
               var11.b();
               var11.c();
            }

            if (this.b.bT.aj[var10].a()) {
               this.a.l();
               var11.a();
            }

            if (this.b.bT.ai[var10].a()) {
               this.a.l();
               this.a.y();
               var11.a();
            }
         }

         if (this.b.bQ.showUnitGroups && var10 < 3) {
            String var12;
            if (var11.a.size() == 0) {
               if (this.a.bN) {
                  var12 = "Empty";
               } else {
                  var12 = "(" + (var10 + 1) + ")";
               }
            } else {
               var12 = "" + var11.a.size();
            }

            boolean var13 = false;
            var11.d = com.corrodinggames.rts.gameFramework.f.a(var11.d, 0.01F * var1);
            var11.e = com.corrodinggames.rts.gameFramework.f.a(var11.e, 0.01F * var1);
            var11.f = com.corrodinggames.rts.gameFramework.f.a(var11.f, 0.01F * var1);
            int var14 = Color.a(50, (int)(100.0F + var11.f * 100.0F), (int)(100.0F + var11.e * 100.0F), (int)(100.0F + var11.d * 100.0F));
            if (this.a.a(var5, var4, var7, (int)(31.0F * this.b.cj), var12, com.corrodinggames.rts.gameFramework.f.i.a, true, var14)
               && this.a.ac == null
               && !this.a.T) {
               var13 = true;
               var11.b += var1;
               this.a.d();
               float var15 = 1.0F;
               this.i.a();
               this.i.b(Color.a(120, 200, 0, 0));
               if (var11.b < 50.0F) {
                  var15 = var11.b / 50.0F;
                  this.i.b(Color.a((int)(150.0F + var15 * 40.0F), 0, 200, 0));
                  this.a(var5, var4, var7, "Select Group", "(Hold for more..)", this.i, var15);
               } else if (var11.b < 100.0F) {
                  var15 = (var11.b - 50.0F) / 50.0F;
                  this.i.b(Color.a((int)(150.0F + var15 * 40.0F), 200, 0, 0));
                  this.a(var5, var4, var7, "Add to Group", "(Hold for more..)", this.i, var15);
               } else {
                  this.a(var5, var4, var7, "Replace Group", "", this.i, 0.0F);
               }

               int var16 = (int)(31.0F * this.b.cj);
               this.s.a(var5, (int)(var4 + var16 - var16 * var15), var5 + var7, var4 + var16);
               this.b.bO.b(this.s, this.i);
            }

            if (!var13) {
               if (var11.b != 0.0F && !this.a.I) {
                  if (var11.b > 100.0F) {
                     var11.b();
                     var11.c();
                     var11.f = 1.0F;
                  } else if (var11.b > 50.0F) {
                     var11.c();
                     this.a.l();
                     this.a.y();
                     var11.a();
                     var11.e = 1.0F;
                  } else if (var11.a.size() != 0) {
                     this.a.l();
                     this.a.y();
                     var11.a();
                     var11.d = 1.0F;
                  } else {
                     var11.b();
                     var11.c();
                     var11.e = 1.0F;
                  }
               }

               if (!var13) {
                  var11.b = 0.0F;
               }
            }

            var5 += var6;
         }
      }
   }

   @Override
   public void a(com.corrodinggames.rts.gameFramework.j.as var1) {
      int var2 = this.aA.size();
      var1.a(var2);

      for (am var4 : this.aA) {
         var4.a(var1);
      }

      var1.c(0);
   }

   public void a(com.corrodinggames.rts.gameFramework.j.k var1, boolean var2) {
      if (!var2) {
         this.aA.clear();
      }

      int var3 = var1.f();

      for (int var4 = 0; var4 < var3; var4++) {
         am var5 = new am(this, var4 < 3);
         var5.a(var1);
         if (!var2) {
            this.aA.add(var5);
         }
      }

      var1.d();
   }
}

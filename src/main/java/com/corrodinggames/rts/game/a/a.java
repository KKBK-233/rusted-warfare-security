package com.corrodinggames.rts.game.a;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.graphics.Point;
import android.graphics.PointF;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.aq;
import com.corrodinggames.rts.game.units.au;
import com.corrodinggames.rts.game.units.av;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.d.t;
import com.corrodinggames.rts.gameFramework.j.as;
import com.corrodinggames.rts.gameFramework.utility.u;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class a extends com.corrodinggames.rts.game.n {
   public static boolean as;
   final int at = 3000;
   int au;
   int av;
   int aw;
   int ax;
   int ay;
   int az;
   int aA;
   int aB;
   int aC;
   int aD;
   int aE;
   int aF;
   int aG;
   int aH;
   public int aI;
   int aJ = 0;
   boolean aK;
   float aL;
   float aM;
   float aN;
   float aO;
   float aP;
   float aQ;
   float aR = 0.0F;
   float aS = 0.0F;
   float aT;
   float aU;
   int aV;
   float aW;
   public boolean aX;
   public boolean aY;
   public boolean aZ;
   int ba;
   int bb;
   int bc;
   boolean bd = true;
   boolean be = true;
   boolean bf = false;
   com.corrodinggames.rts.game.units.f bg;
   boolean bh;
   boolean bi;
   boolean bj;
   boolean bk;
   int bl;
   ConcurrentLinkedQueue bm = new ConcurrentLinkedQueue();
   ArrayList bn = new ArrayList();
   PointF bo = new PointF();
   Paint bp;
   ArrayList bq = new ArrayList();
   d br = new a$1(this, "attackingUnitsLand");
   d bs = new a$6(this, "attackingUnitsHover");
   d bt = new a$7(this, "attackingUnitsAir");
   d bu = new a$8(this, "attackingUnitsWater");
   d bv = new a$9(this, "buildingUnits");
   d bw = new a$10(this, "transportUnits");
   d bx = new a$11(this, "transportUnitsFlying");
   d by = new a$12(this, "transportUnitsNonFlying");
   d bz = new a$13(this, "builderUnits");
   d bA = new a$2(this, "harvesterUnits");
   d bB = new a$3(this, "extractorUnits");
   d bC = new a$4(this, "buildingFactories");
   d bD = new a$5(this, "buildingFactoriesForBuilders");
   public c bE = new c();
   int bF;
   public float bG = 0.0F;
   ArrayList bH = new ArrayList();
   private static ArrayList bK = new ArrayList();
   public static final u bI = new u();
   public final com.corrodinggames.rts.gameFramework.utility.m bJ = new com.corrodinggames.rts.gameFramework.utility.m();

   public boolean ac() {
      int var1 = this.ag();
      return this.ag() == 3 || var1 > 300;
   }

   public boolean ad() {
      return this.ag() >= 2;
   }

   public boolean ae() {
      return (1 & this.aJ) == 1;
   }

   public boolean af() {
      return this.ae();
   }

   public int ag() {
      return this.bF;
   }

   public boolean ah() {
      com.corrodinggames.rts.gameFramework.k.l var1 = com.corrodinggames.rts.gameFramework.l.B().bU;
      return var1.A.i > 3000;
   }

   public boolean ai() {
      if (this.ah()) {
         return true;
      } else if (!this.bh || !this.bi) {
         return true;
      } else {
         return !this.bj ? true : !this.bk;
      }
   }

   public boolean aj() {
      return !this.bk ? false : this.ai() && this.bi;
   }

   public boolean a(float var1, float var2, o var3, ao var4) {
      if (this.a(var1, var2, var3.S, var3.T, var4)) {
         return true;
      }

      for (float var5 = -180.0F; var5 < 180.0F; var5 += 90.0F) {
         float var6 = var3.S + com.corrodinggames.rts.gameFramework.f.k(var5) * var3.U * 0.4F;
         float var7 = var3.T + com.corrodinggames.rts.gameFramework.f.j(var5) * var3.U * 0.4F;
         if (this.a(var1, var2, var6, var7, var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean a(float var1, float var2, float var3, float var4, ao var5) {
      if (var5 != com.corrodinggames.rts.game.units.ao.d && var5 != com.corrodinggames.rts.game.units.ao.a) {
         short var6 = com.corrodinggames.rts.gameFramework.utility.y.b(var1, var2, var5);
         short var7 = com.corrodinggames.rts.gameFramework.utility.y.b(var3, var4, var5);
         if (var6 == -3 || var7 == -3) {
            String var8 = "null";
            if (var5 != null) {
               var8 = var5.name();
            }

            this.d("pathPossible: no isolatedGroups found! (" + var8 + ")");
            com.corrodinggames.rts.gameFramework.l.T();
         }

         if (var6 == -1 || var7 == -1) {
            return false;
         } else if (var6 == -2) {
            return false;
         } else {
            return var7 == -2 ? false : var6 == var7;
         }
      } else {
         return true;
      }
   }

   public boolean a(am var1, float var2, float var3) {
      return this.a(var1.eo, var1.ep, var2, var3, var1.h());
   }

   public boolean b(am var1, float var2, float var3) {
      float var4 = 60.0F;
      ao var5 = var1.h();
      if (this.a(var1.eo, var1.ep, var2, var3, var5)) {
         return true;
      } else if (this.a(var1.eo, var1.ep, var2 + var4, var3, var5)) {
         return true;
      } else if (this.a(var1.eo, var1.ep, var2 - var4, var3, var5)) {
         return true;
      } else {
         return this.a(var1.eo, var1.ep, var2, var3 + var4, var5) ? true : this.a(var1.eo, var1.ep, var2, var3 - var4, var5);
      }
   }

   public boolean a(am var1, am var2) {
      return this.b(var1, var2.eo, var2.ep);
   }

   @Override
   public void a(as var1) {
      var1.a(this.aK);
      var1.a(this.aL);
      var1.a(this.aM);
      var1.a(this.aN);
      var1.a(this.aO);
      var1.a(this.aT);
      var1.a(this.aV);
      var1.a(this.aW);
      var1.a(this.aX);
      var1.a(this.ba);
      var1.a(this.bm.size());

      for (o var3 : this.bm) {
         byte var4 = -1;
         if (var3 instanceof i) {
            var4 = 1;
         } else if (var3 instanceof g) {
            var4 = 2;
         } else if (var3 instanceof n) {
            var4 = 3;
         } else if (var3 instanceof m) {
            var4 = 4;
         } else {
            if (!(var3 instanceof l)) {
               throw new RuntimeException("zone not instance not supported:" + var3.getClass().getName());
            }

            var4 = 5;
         }

         var1.c(var4);
         var1.a(var3.Q);
      }

      for (o var7 : this.bm) {
         var1.a(var7.Q);
         var7.a(var1);
      }

      var1.c(9);
      var1.a(this.aI);
      var1.a(this.bd);
      var1.a(this.bh);
      var1.a(this.bi);
      var1.a(this.bj);
      var1.a(this.bk);
      var1.a(this.aU);
      var1.a(this.bl);
      var1.a(this.au);
      var1.a(this.av);
      var1.a(this.aw);
      var1.a(this.aY);
      var1.a(this.aJ);
      var1.e();
      var1.a(this.bJ.a);

      for (int var6 = 0; var6 < this.bJ.a; var6++) {
         com.corrodinggames.rts.game.a.a.a var8 = (com.corrodinggames.rts.game.a.a.a)this.bJ.get(var6);
         var1.a(var8.a());
         var8.a(var1);
      }

      var1.e();
      super.a(var1);
   }

   public o l(int var1) {
      if (var1 == 1) {
         return new i(this, -1.0F, -1.0F);
      } else if (var1 == 2) {
         return new g(this);
      } else if (var1 == 3) {
         return new n(this);
      } else if (var1 == 4) {
         return new m(this);
      } else if (var1 == 5) {
         return new l(this);
      } else if (var1 == 0) {
         com.corrodinggames.rts.gameFramework.l.b("Found zone type 0, loading PlainZone instead");
         return new m(this);
      } else {
         throw new RuntimeException("Unknown zone type:" + var1);
      }
   }

   @Override
   public void c(com.corrodinggames.rts.gameFramework.j.k var1) {
      this.aK = var1.e();
      this.aL = var1.g();
      this.aM = var1.g();
      this.aN = var1.g();
      this.aO = var1.g();
      this.aT = var1.g();
      this.aV = var1.f();
      this.aW = var1.g();
      this.aX = var1.e();
      this.ba = var1.f();
      int var2 = var1.f();
      this.bm.clear();
      boolean var3 = false;
      if (var1.b() >= 20) {
         var3 = true;

         for (int var4 = 0; var4 < var2; var4++) {
            byte var5 = var1.d();
            o var6 = this.l(var5);
            var6.Q = var1.f();
         }
      }

      for (int var9 = 0; var9 < var2; var9++) {
         o var11;
         if (!var3) {
            byte var13 = var1.d();
            var11 = this.l(var13);
         } else {
            var11 = this.m(var1.f());
         }

         var11.a(var1);
      }

      byte var10 = var1.d();
      if (var10 >= 1) {
         this.aI = var1.f();
      }

      this.bn.clear();
      this.bn.addAll(this.bm);
      if (var10 >= 2) {
         this.bd = var1.e();
         this.bh = var1.e();
         this.bi = var1.e();
      }

      if (var10 >= 3) {
         this.bj = var1.e();
         this.bk = var1.e();
      }

      if (var10 >= 4) {
         this.aU = var1.g();
      }

      if (var10 >= 5) {
         this.bl = var1.f();
      }

      if (var10 >= 6) {
         this.au = var1.f();
         this.av = var1.f();
         this.aw = var1.f();
      }

      if (var10 >= 7) {
         this.aY = var1.e();
      }

      if (var10 >= 8) {
         this.aJ = var1.f();
      }

      if (var10 >= 9) {
         var1.a("ai-c s");
         this.bJ.clear();
         int var12 = var1.f();

         for (int var14 = 0; var14 < var12; var14++) {
            com.corrodinggames.rts.game.a.a.b var7 = (com.corrodinggames.rts.game.a.a.b)var1.b(com.corrodinggames.rts.game.a.a.b.class);
            com.corrodinggames.rts.game.a.a.a var8 = var7.a();
            var8.a(var1);
            this.a(var8);
         }

         var1.a("ai-c e");
      }

      super.c(var1);
      this.ak();
   }

   public o m(int var1) {
      for (o var3 : this.bm) {
         if (var3.Q == var1) {
            return var3;
         }
      }

      return null;
   }

   public int a(o var1) {
      return var1 == null ? -1 : var1.Q;
   }

   void ak() {
      this.az = 0;
      this.aC = 0;
      this.aD = 0;
      this.aE = 0;
      this.aA = 0;
      this.aB = 0;
      this.aF = 0;
      this.aG = 0;
      this.ax = 0;
      this.ay = 0;
      this.aH = 0;

      for (o var2 : this.bn) {
         if (var2 instanceof i) {
            i var3 = (i)var2;
            this.ax++;
            if (var3.u() >= 2) {
               this.ay++;
            }

            if (var3.n) {
               this.aH++;
            }
         }

         if (var2 instanceof g) {
            g var4 = (g)var2;
            if (var4.a) {
               continue;
            }

            if (var4.h) {
               this.az++;
               if (!var4.v && !var4.d()) {
                  if (!var4.B) {
                     this.aA++;
                  } else {
                     this.aB++;
                  }
               }
            } else {
               this.aC++;
               if (var4.d()) {
                  this.aD++;
               }

               this.aE = this.aE + var4.l();
            }
         }

         if (var2 instanceof n) {
            h var5 = (h)var2;
            this.aF++;
            if (var5.l() > 0) {
               this.aG++;
            }
         }
      }
   }

   private boolean a(com.corrodinggames.rts.game.units.as var1) {
      am var2 = com.corrodinggames.rts.game.units.am.b(var1);
      if (!var2.bI() && var2 instanceof com.corrodinggames.rts.game.units.y && !this.g(var2) && !var2.aj() && ((com.corrodinggames.rts.game.units.y)var2).l()) {
         if (var1 instanceof com.corrodinggames.rts.game.units.custom.l) {
            com.corrodinggames.rts.game.units.custom.l var3 = (com.corrodinggames.rts.game.units.custom.l)var1;
            if (var3.fw || !var3.fs) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public a(int var1) {
      this(var1, true);
   }

   public a(int var1, boolean var2) {
      super(var1, var2);
      this.av();
   }

   private void av() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.aL = 100 + this.k * 9;
      this.aN = 202 + this.k * 19;
      this.aP = 50 + this.k * 2;
      this.aW = 4200 + this.k * 5;
      this.aT = 3500 + this.k * 5;
      this.aU = 7500 + this.k * 5;
      this.bp = new Paint();
      this.bp.b(Color.a(0, 255, 0));
      this.bp.a(Paint$Style.b);
      this.bp.a(true);
      var1.b(this.bp, 14.0F);
      this.al();
   }

   public void al() {
      for (d var2 : this.bq) {
         var2.b();
      }
   }

   public void d(String var1) {
      com.corrodinggames.rts.gameFramework.l.b("ai_debug(" + this.k + ")", var1);
   }

   public PointF am() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      var1.bL.a(com.corrodinggames.rts.gameFramework.f.a(0, var1.bL.C), com.corrodinggames.rts.gameFramework.f.a(0, var1.bL.D));
      this.bo.a(var1.bL.T, var1.bL.U);
      return this.bo;
   }

   public PointF an() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (var1.bL.A.size() == 0) {
         return null;
      }

      int var2 = com.corrodinggames.rts.gameFramework.f.c(var1.bL.A.size());
      Point var3 = (Point)var1.bL.A.get(var2);
      var1.bL.a(var3.a, var3.b);
      this.bo.a(var1.bL.T, var1.bL.U);
      return this.bo;
   }

   public PointF a(float var1, float var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      float var4 = -1.0F;
      PointF var5 = new PointF();

      for (int var6 = 0; var6 < var3.bL.A.size(); var6++) {
         Point var7 = (Point)var3.bL.A.get(var6);
         var3.bL.a(var7.a, var7.b);
         this.bo.a(var3.bL.T, var3.bL.U);
         PointF var8 = this.bo;
         float var9 = com.corrodinggames.rts.gameFramework.f.a(var8.a, var8.b, var1, var2);
         if (var9 < var4 || var4 == -1.0F) {
            var4 = var9;
            var5.a(var8);
         }
      }

      return var4 == -1.0F ? null : var5;
   }

   i e(am var1) {
      for (o var3 : this.bn) {
         if (var3 instanceof i) {
            i var4 = (i)var3;
            if (var4.b(var1)) {
               return var4;
            }
         }
      }

      return null;
   }

   i b(float var1, float var2) {
      for (o var4 : this.bn) {
         if (var4 instanceof i) {
            i var5 = (i)var4;
            if (var5.c(var1, var2)) {
               return var5;
            }
         }
      }

      return null;
   }

   i f(am var1) {
      return this.c(var1.eo, var1.ep);
   }

   i c(float var1, float var2) {
      float var3 = -1.0F;
      i var4 = null;

      for (o var6 : this.bn) {
         if (var6 instanceof i) {
            i var7 = (i)var6;
            float var8 = var7.d(var1, var2);
            if (var4 == null || var8 < var3) {
               var3 = var8;
               var4 = var7;
            }
         }
      }

      return var4;
   }

   i a(ao var1, float var2, float var3, boolean var4) {
      float var5 = -1.0F;
      i var6 = null;

      for (o var8 : this.bn) {
         if (var8 instanceof i) {
            i var9 = (i)var8;
            float var10 = var9.d(var2, var3);
            if (this.a(var2, var3, var9, var1) && (!var4 || !var9.t) && (var6 == null || var10 < var5)) {
               var5 = var10;
               var6 = var9;
            }
         }
      }

      return var6;
   }

   public static boolean a(am var0, float var1, float var2, float var3) {
      float var4 = com.corrodinggames.rts.gameFramework.f.a(var0.eo, var0.ep, var1, var2);
      float var5 = var3;
      return var4 < var5 * var5;
   }

   private boolean a(PointF var1) {
      if (a(this, var1.a, var1.b, 290.0F) != null) {
         return false;
      }

      i var2 = this.c(var1.a, var1.b);
      if (var2 != null && var2.d(var1.a, var1.b) < 490000.0F) {
         return false;
      }

      PointF var3 = this.a(var1.a, var1.b);
      if (var3 != null) {
         float var4 = com.corrodinggames.rts.gameFramework.f.a(var1.a, var1.b, var3.a, var3.b);
         if (var4 < 160000.0F) {
            return false;
         }
      }

      float var5 = 60.0F;
      return !com.corrodinggames.rts.gameFramework.utility.y.d(var1.a, var1.b)
         && !com.corrodinggames.rts.gameFramework.utility.y.d(var1.a + var5, var1.b)
         && !com.corrodinggames.rts.gameFramework.utility.y.d(var1.a, var1.b + var5)
         && !com.corrodinggames.rts.gameFramework.utility.y.d(var1.a - var5, var1.b)
         && !com.corrodinggames.rts.gameFramework.utility.y.d(var1.a, var1.b + var5);
   }

   private boolean b(PointF var1) {
      for (am var3 : com.corrodinggames.rts.game.units.am.bE) {
         if (var3.bX != this && var3 instanceof com.corrodinggames.rts.game.units.d.e) {
            if (var3.bX.c(this) && a(var3, var1.a, var1.b, 300.0F)) {
               return false;
            }

            if (var3.bX.d(this) && a(var3, var1.a, var1.b, 320.0F)) {
               return false;
            }
         }
      }

      if (b(this, var1.a, var1.b, 360.0F) >= 4) {
         return false;
      }

      boolean var4 = true;
      return a(this, var1.a, var1.b, 360.0F, var4) < 2;
   }

   public int a(d var1, b var2) {
      int var3 = 0;

      for (e var5 : var1.c) {
         var3 += this.a(var5.a, var2);
      }

      return var3;
   }

   public int a(com.corrodinggames.rts.game.units.as var1, b var2) {
      return this.a(var1, true, var2);
   }

   public int a(com.corrodinggames.rts.game.units.as var1, boolean var2, b var3) {
      boolean var4 = var1.j();
      Integer var5 = this.bE.a(var4, var1, var2);
      if (var5 != null) {
         return var5;
      }

      int var6 = 0;
      if (var4) {
         var2 = false;
      }

      am[] var7 = com.corrodinggames.rts.game.units.am.bE.a();
      int var8 = 0;

      for (int var9 = com.corrodinggames.rts.game.units.am.bE.size(); var8 < var9; var8++) {
         am var10 = var7[var8];
         if (var10.bX == this && (var3 == com.corrodinggames.rts.game.a.b.a || !var10.bM)) {
            if (var10.dz == var1) {
               var6++;
            }

            if (var2 && var10 instanceof com.corrodinggames.rts.game.units.d.l) {
               com.corrodinggames.rts.game.units.d.l var11 = (com.corrodinggames.rts.game.units.d.l)var10;
               var6 += var11.h(var1);
            }
         }
      }

      this.bE.a(var4, var1, var2, var6);
      return var6;
   }

   public int ao() {
      int var1 = 0;

      for (o var3 : this.bn) {
         if (var3 instanceof g) {
            g var4 = (g)var3;
            var1 += var4.G.size();
         }
      }

      return var1;
   }

   public boolean g(am var1) {
      if (var1 instanceof com.corrodinggames.rts.game.units.y) {
         com.corrodinggames.rts.game.units.y var2 = (com.corrodinggames.rts.game.units.y)var1;
         if (var2.cr()) {
            com.corrodinggames.rts.game.units.as var3 = var2.r();
            if (var3 instanceof com.corrodinggames.rts.game.units.custom.l) {
               com.corrodinggames.rts.game.units.custom.l var4 = (com.corrodinggames.rts.game.units.custom.l)var3;
               if (!var4.ft) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public boolean h(am var1) {
      if (var1 instanceof com.corrodinggames.rts.game.units.y) {
         com.corrodinggames.rts.game.units.y var2 = (com.corrodinggames.rts.game.units.y)var1;
         if (!var2.bI() && var2.l() && !this.g(var2) && !var2.aj()) {
            com.corrodinggames.rts.game.units.as var3 = var2.r();
            if (var3 instanceof com.corrodinggames.rts.game.units.custom.l) {
               com.corrodinggames.rts.game.units.custom.l var4 = (com.corrodinggames.rts.game.units.custom.l)var3;
               if (!var4.fs) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public boolean b(am var1, am var2) {
      if (this.U) {
         if (var1 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var4 = (com.corrodinggames.rts.game.units.y)var1;
            if (var4.aq() && com.corrodinggames.rts.game.units.aq.a(var4, var2)) {
               return true;
            }
         }

         return false;
      } else {
         if (this.h(var1) && var1 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var3 = (com.corrodinggames.rts.game.units.y)var1;
            if (com.corrodinggames.rts.game.units.aq.a(var3, var2)) {
               return true;
            }
         }

         return false;
      }
   }

   public void i(float var1) {
      if (as && com.corrodinggames.rts.gameFramework.l.B().bl) {
         if (!this.aZ && !this.aX) {
            com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
            am[] var3 = com.corrodinggames.rts.game.units.am.bE.a();
            int var4 = 0;

            for (int var5 = com.corrodinggames.rts.game.units.am.bE.size(); var4 < var5; var4++) {
               am var6 = var3[var4];
               if (var6.bX == this) {
                  float var7 = 200.0F;
                  if (var2.cN.b((int)(var6.eo - var7), (int)(var6.ep - var7), (int)(var6.eo + var7), (int)(var6.ep + var7))) {
                     if (var6 instanceof com.corrodinggames.rts.game.units.y) {
                        com.corrodinggames.rts.game.units.y var8 = (com.corrodinggames.rts.game.units.y)var6;
                     }

                     String var39 = "";
                     float var9 = var6.ep - var2.cx - 60.0F;
                     this.bp.b(Color.a(0, 255, 0));
                     if (var6 instanceof com.corrodinggames.rts.game.units.d.e) {
                        var9 -= 80.0F;
                        var39 = var39 + "Base ( Team:" + this.k + " )";
                        var39 = var39 + "\nuseTransportsOnThisMap: " + this.ai();
                        var39 = var39 + "\nuseHoverTransportsOnThisMap: " + this.aj();
                        var39 = var39 + "\nattackingCount: " + this.ba;
                        var39 = var39 + "\ndefendingCount: " + this.bb;
                        var39 = var39 + "\nnumOfUnitsNeedingTransport: " + this.ao();
                        var39 = var39 + "\ntransport: " + this.aG;
                        if (this.ae()) {
                           var39 = var39 + "\nTurtling: true";
                        }

                        this.bp.b(Color.a(255, 255, 255));
                     }

                     if (var39.length() != 0) {
                        for (String var13 : var39.split("\n")) {
                           float var14 = var6.eo - var2.cw;
                           float var15 = var9;
                           float var16 = -this.bp.l() + this.bp.m();
                           var2.bO.k();
                           if (var2.cX > 1.0F) {
                              var2.S();
                              var14 *= var2.cX;
                              var15 *= var2.cX;
                              var16 /= var2.cX;
                           }

                           var2.bO.a(var13, var14, var15, this.bp);
                           var2.bO.l();
                           var9 += var16;
                        }
                     }
                  }
               }
            }

            for (o var18 : this.bm) {
               if (var2.cN.b((int)(var18.S - var18.U), (int)(var18.T - var18.U), (int)(var18.S + var18.U), (int)(var18.T + var18.U))) {
                  this.bp.b(this.K());
                  var2.bO.a(var18.S - var2.cw, var18.T - var2.cx, var18.U + 2.0F, this.bp);
                  int var19 = Color.a(0, 255, 0);
                  String var20 = "";
                  String var46 = var18.getClass().getSimpleName();
                  var20 = var20 + "\n" + var46 + " ( Team:" + this.k + " )";
                  float var47 = var18.T - var2.cx;
                  if (var18 instanceof i) {
                     var47 -= 50.0F;
                     i var48 = (i)var18;
                     var20 = var20 + "\nState: " + var48.b.name() + "(id:" + var48.Q + ")";
                     var20 = var20 + "\nunsafe: " + var48.f() + " (" + var48.s + ")";
                     var20 = var20 + "\nunsafeBaseTimer: " + var48.v;
                     var20 = var20 + "\nallowedUnits: " + var48.d;
                     if (var48.z != null) {
                        var20 = var20 + "\nlastAttemptedBuilding: " + var48.z.i();
                     }

                     if (var48.A != null) {
                        var20 = var20 + "\nlastAttemptedBuilding-cannotAffordPrice: " + var48.A.a(false, true, 4, true);
                     }

                     if (var48.B != null) {
                        var20 = var20 + "\nlastAttemptedBuilding-cannotAffordBy: " + var48.B.a(false, true, 4, true);
                     }

                     var20 = var20 + "\nlastAttemptedBuildingCount: " + var48.C;
                     var20 = var20 + "\nlastAttemptedBuildingFailed: " + var48.D;
                     var20 = var20 + "\nlastUnitAttempt: " + var48.E + " (" + var48.F + " - " + var48.G + ")";
                     var20 = var20 + "\nbuildBuildingDelay: " + var48.e;
                     var20 = var20
                        + "\ncredits: "
                        + com.corrodinggames.rts.gameFramework.f.c(this.o)
                        + " (x"
                        + com.corrodinggames.rts.gameFramework.f.g(this.E())
                        + ")";
                     if (var48.b == com.corrodinggames.rts.game.a.j.a) {
                        var20 = var20 + "\nclaimedBaseTimer: " + var48.l;
                     }

                     if (var48.k > 100.0F) {
                        var20 = var20 + "\nabandonedTimer: " + var48.k;
                     }

                     if (var48.g > 0.0F) {
                        var20 = var20 + "\nrequestedBuildersDelay: " + var48.g + " (" + var48.h + ")";
                     }

                     var20 = var20 + "\nBuilders: " + var48.J;
                     var20 = var20 + "\nIdle Builders: " + var48.K;
                  }

                  if (var18 instanceof g) {
                     g var49 = (g)var18;
                     if (var49.c) {
                        var20 = var20 + "\nVIP Mode";
                     }

                     var20 = var20 + "\n" + (var49.b() ? "Defensive Type" : "Attack Type");
                     var20 = var20 + "\nUnits: " + var49.F.size() + " / " + var49.A;
                     var20 = var20 + "\nStagingForAttack: " + var49.q;
                     var20 = var20 + "\nAttackDelay: " + var49.l;
                     if (var49.u != 0.0F) {
                        var20 = var20 + "\nStagingTimer: " + var49.u;
                     }

                     var20 = var20 + "\nStagingTargetFound: " + var49.r;
                     if (var49.o != 0.0F) {
                        var20 = var20 + "\nattackingFor: " + var49.o;
                     }

                     var20 = var20 + "\ncommonMovement: " + var49.i().name();
                     if (var49.B) {
                        var20 = var20 + " (seaGroup)";
                     }

                     if (var49.G.size() > 0) {
                        var20 = var20 + "\nunitsNeedingTransport:" + var49.G.size();
                     }

                     if (var49.b != null) {
                        var20 = var20 + "\nlast action:" + var49.b;
                     }

                     if (!var49.v && !var49.q) {
                        var20 = var20 + "\nnext move:" + (int)this.k(var49.n) + "s";
                     }
                  }

                  if (var18 instanceof n) {
                     n var50 = (n)var18;
                     var20 = var20 + "\nUnitsWanted: " + var50.l;
                     var20 = var20 + "\nunits: " + var50.F.size();
                     var20 = var20 + "\nreadyToMoveOut: " + var50.q;
                     if (var50.m != null) {
                        var20 = var20 + "\nCurrentlyHelping: " + var50.m.Q;
                     }
                  }

                  if (var18 instanceof l) {
                     l var51 = (l)var18;
                     var20 = var20 + "\nneedsTransportGroup: " + var51.a;
                  }

                  this.bp.b(this.K());

                  for (String var55 : var20.split("\n")) {
                     if (!var55.trim().equals("")) {
                        float var56 = var18.S - var2.cw;
                        float var57 = var47;
                        float var58 = -this.bp.l() + this.bp.m();
                        var2.bO.k();
                        if (var2.cX > 1.0F) {
                           var2.S();
                           var56 *= var2.cX;
                           var57 *= var2.cX;
                           var58 /= var2.cX;
                        }

                        var2.bO.a(var55, var56, var57, this.bp);
                        var2.bO.l();
                        var47 += var58;
                        this.bp.b(var19);
                     }
                  }
               }
            }
         }
      }
   }

   public am e(com.corrodinggames.rts.game.n var1) {
      for (am var3 : com.corrodinggames.rts.game.units.am.bE) {
         if (var3.bX == var1 && (var3 instanceof com.corrodinggames.rts.game.units.d.e || var3.bP)) {
            return var3;
         }
      }

      for (am var5 : com.corrodinggames.rts.game.units.am.bE) {
         if (var5.bX == var1 && var5.bO) {
            return var5;
         }
      }

      return null;
   }

   @Override
   public void a(float var1) {
      super.a(var1);
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      if (!this.aX && !this.aZ) {
         if (var2.bX.B) {
            if (!var2.bX.C) {
               return;
            }

            if (var2.cb.j()) {
               return;
            }
         }

         if (this.bG > 0.0F) {
            this.bG -= var1;
         } else {
            this.bF = this.C();
            if (this.be && var2.by > 3000) {
               this.be = false;
               am[] var3 = com.corrodinggames.rts.game.units.am.bE.a();
               int var4 = 0;

               for (int var5 = com.corrodinggames.rts.game.units.am.bE.size(); var4 < var5; var4++) {
                  am var6 = var3[var4];
                  if (var6 instanceof com.corrodinggames.rts.game.units.f) {
                     this.d("firstRunDelayed: Found damagingBorder");
                     this.bg = (com.corrodinggames.rts.game.units.f)var6;
                     break;
                  }
               }
            }

            if (this.bd) {
               this.bd = false;
               this.bh = true;
               this.bi = true;
               this.bj = true;
               this.bk = true;
               am var10 = this.e(this);
               if (var10 == null) {
                  this.d("firstRun: no command center found");
               }

               if (var10 != null) {
                  for (int var12 = 0; var12 < com.corrodinggames.rts.game.n.c; var12++) {
                     com.corrodinggames.rts.game.n var15 = com.corrodinggames.rts.game.n.k(var12);
                     if (var15 != null && var15 != this) {
                        am var19 = this.e(var15);
                        if (var19 != null) {
                           if (!this.a(var10.eo, var10.ep, var19.eo, var19.ep, com.corrodinggames.rts.game.units.ao.b)) {
                              this.bh = false;
                           }

                           if (!this.a(var10.eo, var10.ep, var19.eo, var19.ep, com.corrodinggames.rts.game.units.ao.f)) {
                              this.bi = false;
                           }
                        }
                     }
                  }

                  for (Point var16 : var2.bL.A) {
                     PointF var20 = var2.bL.a(var16);
                     if (!this.a(var10.eo, var10.ep, var20.a, var20.b + var2.bL.o, com.corrodinggames.rts.game.units.ao.b)) {
                        this.bj = false;
                     }

                     if (!this.a(var10.eo, var10.ep, var20.a, var20.b + var2.bL.o, com.corrodinggames.rts.game.units.ao.f)) {
                        this.bk = false;
                     }
                  }
               }
            }

            this.aP += var1;
            this.aQ += var1;
            if (this.aP > 25.0F) {
               this.aP -= 25.0F;
               if (this.aP > 25.0F) {
                  this.aP = 25.0F;
               }

               if (this.aP < -1.0F) {
                  this.aP = -1.0F;
               }

               boolean var11 = false;
               boolean var14 = false;

               for (o var21 : this.bm) {
                  if (var21 instanceof i) {
                     i var7 = (i)var21;
                     var7.a = var7.a + this.aQ;
                  }
               }

               for (int var18 = 0; var18 < 2; var18++) {
                  i var22 = null;

                  for (o var8 : this.bm) {
                     if (var8 instanceof i) {
                        i var9 = (i)var8;
                        if (var22 == null || var22.a < var9.a) {
                           var22 = var9;
                        }
                     }
                  }

                  if (var22 == null || var22.a < 50.0F) {
                     break;
                  }

                  i var24 = var22;
                  var24.b(var24.a);
                  var24.d(var24.a);
                  var24.a = 0.0F;
               }

               this.aQ = 0.0F;
            }

            this.aL += var1;
            this.aM += var1;
            if (this.aL > 80.0F) {
               this.n(this.aM);
               this.aL -= 80.0F;
               if (this.aL > 80.0F) {
                  this.aL = 80.0F;
               }

               if (this.aL < -1.0F) {
                  this.aL = -1.0F;
               }

               this.aM = 0.0F;
            }

            this.aN += var1;
            this.aO += var1;
            if (this.aN > 250.0F) {
               this.m(this.aO);
               this.aN -= 250.0F;
               if (this.aN > 250.0F) {
                  this.aN = 250.0F;
               }

               if (this.aN < -1.0F) {
                  this.aN = -1.0F;
               }

               this.aO = 0.0F;
            }
         }
      }
   }

   public float j(float var1) {
      return var1 / 60.0F * 1000.0F;
   }

   public float k(float var1) {
      return var1 / 60.0F;
   }

   public void a(com.corrodinggames.rts.game.units.y var1, com.corrodinggames.rts.game.units.a.c var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.e var4 = var3.cf.a(this);
      var4.a(var1);
      var4.a(var2);
   }

   public void l(float var1) {
      for (am var3 : com.corrodinggames.rts.game.units.am.bE) {
         if (var3.bX == this && var3 instanceof com.corrodinggames.rts.game.units.y && this.i(var3)) {
            com.corrodinggames.rts.game.units.y var4 = (com.corrodinggames.rts.game.units.y)var3;
            if (var4 instanceof com.corrodinggames.rts.game.units.h.e) {
               boolean var5 = false;
               am var6 = var4.ab();
               if (var6 != null && var4.h(var6)) {
                  var5 = !var6.cH();
               }

               boolean var7 = !var4.Q();
               if (var5 && var5 != var7) {
                  this.a(var4, com.corrodinggames.rts.game.units.h.e.j.N());
               }

               if (!var5 && var5 != var7) {
                  this.a(var4, com.corrodinggames.rts.game.units.h.e.k.N());
               }
            }

            if (var4 instanceof com.corrodinggames.rts.game.units.b.c) {
               boolean var8 = true;
               am var10 = var4.ab();
               if (var10 != null && var4.h(var10)) {
                  var8 = !var10.Q();
               }

               boolean var12 = !var4.Q();
               if (var8 && var8 != var12) {
                  this.a(var4, com.corrodinggames.rts.game.units.b.c.y.N());
               }

               if (!var8 && var8 != var12) {
                  this.a(var4, com.corrodinggames.rts.game.units.b.c.z.N());
               }
            }

            if (var4.be() == com.corrodinggames.rts.game.units.b.d && var4.aq() && var4.ab() != null) {
               com.corrodinggames.rts.gameFramework.l var9 = com.corrodinggames.rts.gameFramework.l.B();
               com.corrodinggames.rts.gameFramework.e var11 = var9.cf.a(this);
               var11.a(var4);
               var11.a(var4.ab());
            }
         }
      }
   }

   public com.corrodinggames.rts.game.units.a c(com.corrodinggames.rts.game.units.y var1) {
      if (var1.aS()) {
         boolean var2 = true;
         if (var1.aj()) {
            var2 = false;
         }

         if (this.g(var1)) {
            var2 = false;
         }

         if (var2) {
            if (this.aY) {
               return com.corrodinggames.rts.game.units.a.f;
            }

            return com.corrodinggames.rts.game.units.a.a;
         }
      }

      return com.corrodinggames.rts.game.units.a.b;
   }

   public ArrayList ap() {
      bK.clear();
      return bK;
   }

   public void d(com.corrodinggames.rts.game.units.y var1) {
      for (com.corrodinggames.rts.game.a.a.a var3 : this.bJ) {
         var3.a(this, var1);
      }
   }

   public void e(com.corrodinggames.rts.game.units.y var1) {
      for (com.corrodinggames.rts.game.a.a.a var3 : this.bJ) {
         var3.b(this, var1);
      }
   }

   public void m(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      this.bE.b();

      for (com.corrodinggames.rts.game.a.a.a var4 : this.bJ) {
         var4.b(this.j(var1), this);
      }

      int var23 = 0;
      am[] var24 = com.corrodinggames.rts.game.units.am.bE.a();
      int var5 = 0;

      for (int var6 = com.corrodinggames.rts.game.units.am.bE.size(); var5 < var6; var5++) {
         am var7 = var24[var5];
         if (var7.bX == this && !var7.u()) {
            var23++;
            if (var7 instanceof com.corrodinggames.rts.game.units.y) {
               com.corrodinggames.rts.game.units.y var8 = (com.corrodinggames.rts.game.units.y)var7;
               if (!var8.bD) {
                  var8.bD = true;
                  this.d(var8);
               }

               if (var7.cN == null) {
                  i var9 = var8.aC;
                  var8.aC = this.f(var8);
                  if (var8.aC != null && var9 != var8.aC) {
                     if (var8.bI()) {
                        var8.aD = this.a(var7.eo, var7.ep, var8.aC.S, var8.aC.T, com.corrodinggames.rts.game.units.ao.b);
                        if (!var8.aD && var8.r().p()) {
                           var8.aD = this.a(var7.eo, var7.ep + 15.0F, var8.aC.S, var8.aC.T, com.corrodinggames.rts.game.units.ao.b);
                        }
                     } else {
                        var8.aD = this.a(var7.eo, var7.ep, var8.aC.S, var8.aC.T, com.corrodinggames.rts.game.units.ao.b);
                     }
                  }
               }
            }
         }
      }

      this.l(var1);

      for (am var31 : com.corrodinggames.rts.game.units.am.bE) {
         if (var31.bX == this && var31 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var39 = (com.corrodinggames.rts.game.units.y)var31;
            com.corrodinggames.rts.game.units.a var47 = this.c(var39);
            if (var39.P != var47 && this.i(var39)) {
               com.corrodinggames.rts.gameFramework.e var54 = var2.cf.a(this);
               var54.a(var39);
               var54.a(var47);
            }

            if (var39.aj() && var39.dd() && var39.aB == null && this.i(var39)) {
               com.corrodinggames.rts.game.a.g.a(this, var39);
            }
         }
      }

      if (var23 == 0 && !this.U) {
         this.aZ = true;
      }

      this.aU = com.corrodinggames.rts.gameFramework.f.a(this.aU, var1);
      this.aT = com.corrodinggames.rts.gameFramework.f.a(this.aT, var1);
      if (this.ac()) {
         this.aT = com.corrodinggames.rts.gameFramework.f.a(this.aT, 4.0F * var1);
      }

      if (this.aT == 0.0F) {
         int var26 = 0;

         for (o var40 : this.bn) {
            if (var40 instanceof i) {
               i var48 = (i)var40;
               if (var48.b == com.corrodinggames.rts.game.a.j.a) {
                  var26++;
               }
            }
         }

         boolean var33 = false;
         if (var26 > 2) {
            var33 = true;
         }

         if (var33) {
            this.aT = 300.0F;
         } else {
            PointF var41 = this.an();
            if (var41 != null) {
               var41.b = var41.b + var2.bL.o;
               if (this.b(var41.a, var41.b) == null && this.b(var41)) {
                  this.aT = 2000.0F;
                  i var49 = new i(this, var41.a, var41.b);
                  var49.U = 360.0F;
                  var49.b = com.corrodinggames.rts.game.a.j.a;
                  var49.c = com.corrodinggames.rts.game.a.k.b;
                  this.aw++;
               }
            }
         }
      }

      if (this.aU == 0.0F) {
         this.aU = 100.0F;
         int var27 = 0;

         for (o var42 : this.bn) {
            if (var42 instanceof i) {
               i var50 = (i)var42;
               if (var50.c == com.corrodinggames.rts.game.a.k.c) {
                  var27++;
               }
            }
         }

         if (var27 < 3) {
            am var35 = this.ar();
            if (var35 != null) {
               PointF var43 = new PointF();
               var43.a = var35.eo;
               var43.b = var35.ep;
               if (var43 != null && this.b(var43.a, var43.b) == null && this.a(var43)) {
                  this.aU = 5000.0F;
                  i var51 = new i(this, var43.a, var43.b);
                  var51.U = 310.0F;
                  var51.b = com.corrodinggames.rts.game.a.j.a;
                  var51.c = com.corrodinggames.rts.game.a.k.c;
                  this.aw++;
               }
            }
         }
      }

      this.bc = 0;
      this.ba = 0;
      this.bb = 0;
      var24 = com.corrodinggames.rts.game.units.am.bE.a();
      var5 = 0;

      for (int var44 = com.corrodinggames.rts.game.units.am.bE.size(); var5 < var44; var5++) {
         am var52 = var24[var5];
         if (var52.bX == this && var52 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var55 = (com.corrodinggames.rts.game.units.y)var52;
            if (!var52.bI()) {
               if (var55.aB != null && var55.aB.b()) {
                  this.bb++;
               } else if (this.h(var55) && !var55.bM) {
                  if (var55.h() == com.corrodinggames.rts.game.units.ao.e) {
                     this.bc++;
                  } else {
                     this.ba++;
                  }
               }
            }
         }
      }

      this.aR = com.corrodinggames.rts.gameFramework.f.a(this.aR, var1);
      this.aS += var1;
      if (this.aR == 0.0F) {
         int var29 = 0;
         var5 = 0;
         int var45 = 0;
         int var53 = 0;

         for (am var59 : com.corrodinggames.rts.game.units.am.bE) {
            if (var59.bX == this && var59.bT()) {
               if ((var59 instanceof com.corrodinggames.rts.game.units.d.m || var59 instanceof com.corrodinggames.rts.game.units.d.a || var59 instanceof t)
                  && var59 instanceof com.corrodinggames.rts.game.units.d.a) {
                  var5++;
                  com.corrodinggames.rts.game.units.d.a var10 = (com.corrodinggames.rts.game.units.d.a)var59;
                  if (var10.V() > 1) {
                     var29++;
                  }
               }

               if (var59.r().p()) {
                  var45++;
                  com.corrodinggames.rts.game.units.a.c var62 = var59.cm();
                  if (com.corrodinggames.rts.game.units.a.s.c(var62)) {
                     var53++;
                  }
               }
            }
         }

         if (this.a(4100.0) || this.aS > 2400.0F || this.aH == 0) {
            for (am var60 : com.corrodinggames.rts.game.units.am.bE) {
               if (var60.bX == this && var60 instanceof com.corrodinggames.rts.game.units.y) {
                  com.corrodinggames.rts.game.units.y var63 = (com.corrodinggames.rts.game.units.y)var60;
                  if (var63.cl()) {
                     ArrayList var11 = var63.N();
                     ArrayList var12 = this.ap();

                     for (s var14 : var11) {
                        if (var14.n(var63)) {
                           var12.add(var14);
                        }
                     }

                     if (var12.size() > 0) {
                        this.a(var63, (s)com.corrodinggames.rts.game.a.f.a(var12));
                     }
                  }
               }
            }

            boolean var58 = false;
            if (this.a(30000.0)) {
               var58 = true;
            }

            for (am var64 : com.corrodinggames.rts.game.units.am.bE) {
               if (var64.bX == this && var64 instanceof com.corrodinggames.rts.game.units.y) {
                  com.corrodinggames.rts.game.units.y var65 = (com.corrodinggames.rts.game.units.y)var64;
                  com.corrodinggames.rts.game.units.a.c var66 = var65.cm();
                  if (com.corrodinggames.rts.game.units.a.s.c(var66)) {
                     float var68 = var65.cn();
                     boolean var67;
                     if (var68 < 0.0F) {
                        var68 = 6.0F;
                        var67 = false;
                     } else {
                        var67 = true;
                     }

                     if (var68 != 0.0F) {
                        boolean var15 = false;
                        int var16 = com.corrodinggames.rts.gameFramework.f.c(100);
                        float var17 = 100.0F - var68;
                        if (var58) {
                           var17 -= 4.0F;
                        }

                        if (!var67) {
                           if (var64.r().p() && var53 > 0) {
                              var17 = 50.0F;
                           }

                           if (var5 > 0 && var29 == 0) {
                              var17 = 99.0F;
                              if (var64 instanceof com.corrodinggames.rts.game.units.d.a) {
                                 var17 = 40.0F;
                              }
                           }
                        }

                        if (var17 < 10.0F) {
                           var17 = 10.0F;
                        }

                        var15 = var16 > var17;
                        if (var15) {
                           boolean var18 = var65.co();
                           if (var18) {
                           }

                           if (com.corrodinggames.rts.gameFramework.f.c(100) > 50) {
                              var65.a(this.bH);
                              if (this.bH.size() != 0) {
                                 var66 = (com.corrodinggames.rts.game.units.a.c)this.bH.get(new Random().nextInt(this.bH.size()));
                              }
                           }

                           boolean var19 = false;
                           s var20 = var65.a(var66);
                           if (var20 != null) {
                              if (var20.m(var65)) {
                                 var19 = true;
                              }

                              if (var20.e() == com.corrodinggames.rts.game.units.a.u.g) {
                                 var19 = true;
                              }

                              if (!var20.b(var65)) {
                                 var19 = true;
                              }

                              if (!var20.a(var65, false)) {
                                 var19 = true;
                              }
                           } else {
                              var19 = true;
                           }

                           if (!var19) {
                              this.a(var65, var66);
                              com.corrodinggames.rts.game.units.custom.d.b var21 = var20.B();
                              boolean var22 = true;
                              this.a(var65, var21, var22);
                              this.aR = 900.0F;
                              this.aS = 0.0F;
                              if (!var58
                                 || (this.a(40000.0) ? com.corrodinggames.rts.gameFramework.f.c(100) > 95 : com.corrodinggames.rts.gameFramework.f.c(100) > 80)
                                 )
                               {
                                 break;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      for (o var38 : this.bm) {
         if (var38 instanceof h) {
            h var46 = (h)var38;
            var46.b(var1);
         }
      }
   }

   public boolean a(com.corrodinggames.rts.game.units.y var1, s var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (var2.b(var1) && var2.a(var1, false)) {
         com.corrodinggames.rts.gameFramework.e var4 = var3.cf.a(this);
         var4.a(var1);
         var4.a(var2.z());
         return true;
      } else {
         return false;
      }
   }

   public boolean a(com.corrodinggames.rts.game.units.y var1, s var2, PointF var3, am var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      if (var2.b(var1) && var2.a(var1, false)) {
         com.corrodinggames.rts.gameFramework.e var6 = var5.cf.a(this);
         var6.a(var1);
         var6.a(var2.z(), var3, var4);
         return true;
      } else {
         return false;
      }
   }

   public void aq() {
      for (o var2 : this.bm) {
         if (var2 instanceof i) {
            ((i)var2).t();
         }
      }

      for (o var10 : this.bm) {
         for (o var4 : this.bm) {
            if (var10 != var4 && var10.Q == var4.Q) {
               com.corrodinggames.rts.gameFramework.l.a("Id overlap on:" + var10.Q);
               com.corrodinggames.rts.gameFramework.l.a("zone x:" + var10.S);
               com.corrodinggames.rts.gameFramework.l.a("zone y:" + var10.T);
               com.corrodinggames.rts.gameFramework.l.a("zone radius:" + var10.U);
               com.corrodinggames.rts.gameFramework.l.a("zone type:" + var10.getClass().getName());
            }
         }
      }

      int var9 = 0;

      for (o var13 : this.bm) {
         if (var13 instanceof i) {
            var9++;
         }
      }

      int var12 = 0;

      for (o var15 : this.bm) {
         if (var15 instanceof i) {
            for (o var6 : this.bm) {
               if (var6 instanceof i && var15 != var6) {
                  float var7 = com.corrodinggames.rts.gameFramework.f.a(var15.S, var15.T, var6.S, var6.T);
                  if (var7 < 400.0F) {
                     var12++;
                  }
               }
            }
         }
      }

      if (var12 > 0) {
         this.d("baseOverlapCount:" + var12);
      }
   }

   @Override
   public void a(com.corrodinggames.rts.game.units.y var1) {
      if (var1.bX == this) {
         this.bE.a(var1);
      }
   }

   public void n(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      this.bE.a();

      for (com.corrodinggames.rts.game.a.a.a var4 : this.bJ) {
         var4.a(this.j(var1), this);
      }

      for (o var19 : this.bm) {
         if (var19 instanceof h) {
            h var5 = (h)var19;
            var5.c(var1);
         }
      }

      if (this.bg != null) {
         for (o var20 : this.bm) {
            if (this.bg.a(var20.S, var20.T)) {
               if (var20 instanceof i) {
                  var20.p();
                  break;
               }

               if (var20 instanceof g) {
                  PointF var28 = this.bg.a(var20.S, var20.T, var20.U + 20.0F);
                  var20.S = var28.a;
                  var20.T = var28.b;
               }
            }
         }
      }

      this.aW = com.corrodinggames.rts.gameFramework.f.a(this.aW, var1);
      int var17 = 0;

      for (o var29 : this.bn) {
         if (var29 instanceof i) {
            var17++;
         }
      }

      if (var17 < 1) {
         for (am var30 : com.corrodinggames.rts.game.units.am.bE) {
            if (var30.bX == this && var30 instanceof com.corrodinggames.rts.game.units.d.e) {
               i var6 = new i(this, var30.eo, var30.ep);
               var6.U = 420.0F;
               var6.b = com.corrodinggames.rts.game.a.j.c;
               var6.c = com.corrodinggames.rts.game.a.k.a;
               var17++;
               break;
            }
         }

         if (var17 < 1) {
            for (am var31 : com.corrodinggames.rts.game.units.am.bE) {
               if (var31.bX == this && this.bz.b(var31.r())) {
                  i var36 = new i(this, var31.eo, var31.ep);
                  var36.U = 420.0F;
                  var36.b = com.corrodinggames.rts.game.a.j.c;
                  var36.c = com.corrodinggames.rts.game.a.k.a;
                  var17++;
                  break;
               }
            }
         }

         if (var17 < 1) {
            for (am var32 : com.corrodinggames.rts.game.units.am.bE) {
               if (var32.bX == this && var32 instanceof com.corrodinggames.rts.game.units.y) {
                  com.corrodinggames.rts.game.units.y var37 = (com.corrodinggames.rts.game.units.y)var32;
                  boolean var7 = false;

                  for (e var9 : this.bz.c) {
                     if (var37.b(var9.a, true)) {
                        var7 = true;
                        break;
                     }
                  }

                  if (var7) {
                     i var47 = new i(this, var32.eo, var32.ep);
                     var47.U = 420.0F;
                     var47.b = com.corrodinggames.rts.game.a.j.c;
                     var47.c = com.corrodinggames.rts.game.a.k.a;
                     var17++;
                     break;
                  }
               }
            }
         }

         if (var17 < 1) {
            for (am var33 : com.corrodinggames.rts.game.units.am.bE) {
               if (var33.bX == this && var33 instanceof com.corrodinggames.rts.game.units.y) {
                  com.corrodinggames.rts.game.units.y var38 = (com.corrodinggames.rts.game.units.y)var33;
                  if (var38.ai()) {
                     i var41 = new i(this, var33.eo, var33.ep);
                     var41.U = 420.0F;
                     var41.b = com.corrodinggames.rts.game.a.j.c;
                     var41.c = com.corrodinggames.rts.game.a.k.a;
                     var17++;
                     break;
                  }
               }
            }
         }

         if (!this.bf) {
            this.bf = true;
            int var26 = this.a(this.bB, com.corrodinggames.rts.game.a.b.a);
            if (var26 >= 1) {
               for (int var34 = 0; var34 < var2.bL.A.size(); var34++) {
                  Point var39 = (Point)var2.bL.A.get(var34);
                  var2.bL.a(var39.a, var39.b);
                  this.bo.a(var2.bL.T, var2.bL.U);
                  PointF var42 = this.bo;
                  var42.b = var42.b + var2.bL.o;
                  if (this.b(var42.a, var42.b) == null && this.a(this.bB, var42.a, var42.b, 200) >= 1 && this.b(var42)) {
                     i var48 = new i(this, var42.a, var42.b);
                     var48.U = 360.0F;
                     var48.b = com.corrodinggames.rts.game.a.j.a;
                     var48.c = com.corrodinggames.rts.game.a.k.b;
                  }
               }
            }
         }
      }

      Object var27 = null;
      Object var35 = null;
      am[] var40 = com.corrodinggames.rts.game.units.am.bE.a();
      int var43 = 0;

      for (int var49 = com.corrodinggames.rts.game.units.am.bE.size(); var43 < var49; var43++) {
         am var53 = var40[var43];
         if (var53.bX == this && var53.cN == null && var53 instanceof com.corrodinggames.rts.game.units.y && var53.aj() && this.i(var53)) {
            com.corrodinggames.rts.game.units.y var10 = (com.corrodinggames.rts.game.units.y)var53;
            i var11 = this.e((am)var10);
            if (var11 != null) {
               if (var10.aq()) {
                  ;
               }
            } else if (var10.aq()) {
               i var12 = this.f(var10);
               if (var12 != null) {
                  PointF var13 = var12.w();
                  com.corrodinggames.rts.gameFramework.e var14 = var2.cf.a(this);
                  var14.a(var10);
                  var14.a(var13.a, var13.b);
               }
            }
         }
      }

      var43 = 0;

      for (int var50 = com.corrodinggames.rts.game.units.am.bE.size(); var43 < var50; var43++) {
         am var54 = var40[var43];
         if (var54.bX == this && var54 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var57 = (com.corrodinggames.rts.game.units.y)var54;
            if (var57.V > 2400.0F && this.i(var57)) {
               if (var57.aN && var57.V < 24000.0F) {
                  continue;
               }

               com.corrodinggames.rts.gameFramework.e var63 = var2.cf.a(this);
               var63.a(var57);
               var63.h();
            }

            if (var57.aj() && this.i(var57)) {
               au var64 = var57.ar();
               if (var64 != null && var64.d() == com.corrodinggames.rts.game.units.av.c && var57.V > 700.0F) {
                  com.corrodinggames.rts.gameFramework.e var66 = var2.cf.a(this);
                  var66.a(var57);
                  var66.h();
               }
            }
         }
      }

      if (!this.U) {
         this.ak();
         var43 = 1;
         boolean var51 = this.af();
         boolean var55 = true;
         if (var51) {
            var43++;
            var55 = false;
         }

         if (this.ay > 6) {
            var43 = 2;
         }

         if (this.ay > 11) {
            var43 = 3;
         }

         if (this.aC < var43) {
            g var58 = new g(this, false);
            var58.A = 8;
            if (this.ac()) {
               var58.A = 10;
            }

            var58.k();
            this.av++;
         }

         if ((this.aD >= var43 || this.aE > 6) && this.aA < 1 && var55) {
            g var59 = new g(this, true);
            if (this.au < 2) {
               var59.A = 3;
            } else if (this.au < 5) {
               var59.A = 5;
            } else {
               var59.A = 7;
               if (this.ac()) {
                  if (this.au < 25) {
                     var59.A = 14;
                  } else {
                     var59.A = 18;
                  }
               }
            }

            var59.k();
            this.au++;
         }

         if (this.ah() && this.aB < 1 && var55) {
            g var60 = new g(this, true);
            var60.B = true;
            var60.A = 5;
            if (this.ac()) {
               var60.A = 10;
            }

            var60.k();
         }

         if (this.ai() && this.aF < 3) {
            n var61 = new n(this);
            var61.l = 1;
            var61.f();
         }
      }

      if (this.U) {
         if (this.aW > 30.0F) {
            this.aW = 30.0F;
         }

         if (this.aW == 0.0F) {
            this.aV++;
            if (this.aV == 1) {
               this.aW = 1000.0F;
            } else if (this.aV == 2) {
               this.aW = 3000.0F;
               am var46 = this.as();
               if (var46 != null) {
                  int var52;
                  if (this.U) {
                     var52 = 0;
                  } else {
                     var52 = 2;
                     if (this.ba < 4) {
                        var52 = 5;
                     }
                  }

                  com.corrodinggames.rts.gameFramework.e var56 = var2.cf.a(this);
                  int var62 = 0;

                  for (int var65 = com.corrodinggames.rts.game.units.am.bE.size(); var62 < var65; var62++) {
                     am var67 = var40[var62];
                     if (var67.bX == this && var67 instanceof com.corrodinggames.rts.game.units.y) {
                        com.corrodinggames.rts.game.units.y var68 = (com.corrodinggames.rts.game.units.y)var67;
                        if (!var68.bM && this.b(var68, var46)) {
                           if (var52 <= 0) {
                              var56.a(var68);
                           } else {
                              var52--;
                           }
                        }
                     }
                  }

                  var56.b(var46.eo, var46.ep);
               }
            } else {
               this.aV = 0;
            }
         }
      }
   }

   public boolean i(am var1) {
      if (var1.u() || var1.t()) {
         return false;
      } else {
         return var1.cW() ? false : !var1.bN;
      }
   }

   public am ar() {
      am var1 = null;
      int var2 = 0;
      am[] var3 = com.corrodinggames.rts.game.units.am.bE.a();
      int var4 = 0;

      for (int var5 = com.corrodinggames.rts.game.units.am.bE.size(); var4 < var5; var4++) {
         am var6 = var3[var4];
         if (!var6.bV && var6.cN == null && this == var6.bX && this.h(var6)) {
            var2++;
         }
      }

      var4 = (int)(Math.random() * var2);
      int var9 = 0;

      for (am var7 : com.corrodinggames.rts.game.units.am.bE) {
         if (!var7.bV && var7.cN == null && this == var7.bX && this.h(var7)) {
            if (var9 == var4) {
               var1 = var7;
               break;
            }

            var9++;
         }
      }

      return var1;
   }

   public am as() {
      am var1 = null;
      int var2 = 0;
      am[] var3 = com.corrodinggames.rts.game.units.am.bE.a();
      int var4 = 0;

      for (int var5 = com.corrodinggames.rts.game.units.am.bE.size(); var4 < var5; var4++) {
         am var6 = var3[var4];
         if (!var6.bV && var6.cN == null && !var6.u() && this.c(var6.bX) && this.j(var6)) {
            var2++;
         }
      }

      var4 = (int)(Math.random() * var2);
      int var9 = 0;

      for (am var7 : com.corrodinggames.rts.game.units.am.bE) {
         if (!var7.bV && var7.cN == null && !var7.u() && this.c(var7.bX) && this.j(var7)) {
            if (var9 == var4) {
               var1 = var7;
               break;
            }

            var9++;
         }
      }

      return var1;
   }

   public PointF at() {
      am var1 = null;
      int var2 = 0;
      am[] var3 = com.corrodinggames.rts.game.units.am.bE.a();
      int var4 = 0;

      for (int var5 = com.corrodinggames.rts.game.units.am.bE.size(); var4 < var5; var4++) {
         am var6 = var3[var4];
         if (!var6.bV && var6.cN == null && !var6.u() && this.c(var6.bX) && this.j(var6)) {
            var2++;
         }
      }

      var4 = (int)(Math.random() * var2);
      int var9 = 0;

      for (am var7 : com.corrodinggames.rts.game.units.am.bE) {
         if (!var7.bV && var7.cN == null && !var7.u() && this.c(var7.bX) && this.j(var7)) {
            if (var9 == var4) {
               var1 = var7;
               break;
            }

            var9++;
         }
      }

      return var1 != null ? new PointF(var1.eo, var1.ep) : null;
   }

   public static am a(com.corrodinggames.rts.game.n var0, float var1, float var2, float var3) {
      float var4 = var3;
      am[] var5 = com.corrodinggames.rts.game.units.am.bE.a();
      int var6 = 0;

      for (int var7 = com.corrodinggames.rts.game.units.am.bE.size(); var6 < var7; var6++) {
         am var8 = var5[var6];
         if (var8.eo + var4 > var1
            && var8.eo - var4 < var1
            && var8.ep + var4 > var2
            && var8.ep - var4 < var2
            && var8.bX != var0
            && a(var8, var1, var2, var3)
            && var8.bX.c(var0)) {
            return var8;
         }
      }

      return null;
   }

   public static int a(com.corrodinggames.rts.game.n var0, float var1, float var2, float var3, boolean var4) {
      int var5 = 0;
      float var6 = var3;
      am[] var7 = com.corrodinggames.rts.game.units.am.bE.a();
      int var8 = 0;

      for (int var9 = com.corrodinggames.rts.game.units.am.bE.size(); var8 < var9; var8++) {
         am var10 = var7[var8];
         if (var10.eo + var6 > var1
            && var10.eo - var6 < var1
            && var10.ep + var6 > var2
            && var10.ep - var6 < var2
            && var10.bX != var0
            && a(var10, var1, var2, var3)
            && var10.bX.d(var0)
            && (!var4 || var10.bI())) {
            var5++;
         }
      }

      return var5;
   }

   public static int b(com.corrodinggames.rts.game.n var0, float var1, float var2, float var3) {
      int var4 = 0;
      float var5 = var3;
      am[] var6 = com.corrodinggames.rts.game.units.am.bE.a();
      int var7 = 0;

      for (int var8 = com.corrodinggames.rts.game.units.am.bE.size(); var7 < var8; var7++) {
         am var9 = var6[var7];
         if (var9.eo + var5 > var1
            && var9.eo - var5 < var1
            && var9.ep + var5 > var2
            && var9.ep - var5 < var2
            && var9.bX != var0
            && a(var9, var1, var2, var3)
            && var9.bX.c(var0)) {
            var4++;
         }
      }

      return var4;
   }

   public int a(d var1, float var2, float var3, int var4) {
      int var5 = 0;

      for (e var7 : var1.c) {
         var5 += this.a(var7.a, var2, var3, var4);
      }

      return var5;
   }

   public int a(com.corrodinggames.rts.game.units.as var1, float var2, float var3, int var4) {
      int var5 = 0;
      com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
      bI.clear();
      var6.cc.a(this, var2, var3, var4, bI);
      am[] var7 = bI.a();
      int var8 = 0;

      for (int var9 = bI.size(); var8 < var9; var8++) {
         am var10 = var7[var8];
         if (var10.bX == this && var10.dz == var1 && a(var10, var2, var3, var4)) {
            var5++;
         }
      }

      return var5;
   }

   public int au() {
      int var1 = 0;
      am[] var2 = com.corrodinggames.rts.game.units.am.bE.a();
      int var3 = 0;

      for (int var4 = com.corrodinggames.rts.game.units.am.bE.size(); var3 < var4; var3++) {
         am var5 = var2[var3];
         var1++;
      }

      return var1;
   }

   @Override
   public void T() {
      if (this.aZ && this.au() != 0) {
         com.corrodinggames.rts.gameFramework.l.e("waking up AI");
         this.aZ = false;
      }
   }

   @Override
   public void d(am var1) {
      if (var1 instanceof com.corrodinggames.rts.game.units.y) {
         com.corrodinggames.rts.game.units.y var2 = (com.corrodinggames.rts.game.units.y)var1;
         var2.bD = false;
         if (var2.aC != null) {
            var2.aC.a(var2);
            var2.aC = null;
         }

         if (var2.aB != null) {
            var2.aB.b(var2);
            var2.aB = null;
         }

         this.e(var2);
      }
   }

   public void a(com.corrodinggames.rts.game.units.y var1, com.corrodinggames.rts.game.units.custom.d.b var2, boolean var3) {
      if (var1.aC != null) {
         var1.aC.a(var1, var2, var3);
      }
   }

   public boolean j(am var1) {
      return var1.cg() || !this.c(var1.bX);
   }

   public boolean a(com.corrodinggames.rts.game.units.custom.d.b var1, am var2) {
      return this.a(var1, var2, false);
   }

   public boolean a(com.corrodinggames.rts.game.units.custom.d.b var1, am var2, boolean var3) {
      return var1.b(var2);
   }

   public void a(com.corrodinggames.rts.game.a.a.a var1) {
      if (!this.bJ.contains(var1)) {
         this.bJ.add(var1);
      } else {
         this.c("Skipping add of component: " + var1.a().name());
      }
   }
}

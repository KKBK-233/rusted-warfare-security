package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import java.util.ArrayList;
import java.util.HashMap;

public class j
   extends com.corrodinggames.rts.game.units.w
   implements com.corrodinggames.rts.game.units.ak,
   com.corrodinggames.rts.game.units.d,
   com.corrodinggames.rts.game.units.d.l {
   public int a;
   public final e b = new e(this);
   float c = 1.0F;
   float d;
   float e;
   public float f;
   boolean g;
   public boolean h = true;
   public boolean i = true;
   float j = 1.0F;
   boolean k = false;
   boolean l;
   float m;
   boolean n;
   float o;
   public boolean p = true;
   float q;
   boolean r;
   float s;
   float t;
   public float u;
   public boolean v;
   float w;
   public l x;
   public as y;
   public l z;
   public at[] A;
   public final com.corrodinggames.rts.gameFramework.utility.m B = new com.corrodinggames.rts.gameFramework.utility.m();
   public com.corrodinggames.rts.gameFramework.utility.m C = null;
   public float D;
   PointF[] E = null;
   PointF[] F = null;
   com.corrodinggames.rts.game.f[] G;
   static final PointF H = new PointF();
   static final PointF I = new PointF();
   Paint J;
   protected static final PointF K = new PointF();
   protected static final com.corrodinggames.rts.gameFramework.utility.ai dK = new com.corrodinggames.rts.gameFramework.utility.ai();
   final com.corrodinggames.rts.game.units.d.k dL = new com.corrodinggames.rts.game.units.d.k(this);
   public static PointF dM;
   public static com.corrodinggames.rts.game.units.am dN;
   public static int dO;
   public float dP;
   public float dQ;
   public float dR;
   public float dS;
   public com.corrodinggames.rts.game.units.custom.b.i[] dT = null;
   static ArrayList dU = new ArrayList();
   public static com.corrodinggames.rts.gameFramework.utility.m dV = new com.corrodinggames.rts.gameFramework.utility.m();
   public static com.corrodinggames.rts.gameFramework.utility.m dW = new com.corrodinggames.rts.gameFramework.utility.m();
   public static com.corrodinggames.rts.gameFramework.utility.m dX = new com.corrodinggames.rts.gameFramework.utility.m();
   static boolean dY;
   static final HashMap dZ;
   static int ea;
   static String eb;
   static final PointF ec;
   h ed;
   protected static final com.corrodinggames.rts.gameFramework.utility.ai ee;
   protected static final PointF ef;
   com.corrodinggames.rts.gameFramework.utility.m eg = new com.corrodinggames.rts.gameFramework.utility.m();

   public strictfp void K() {
      this.E = new PointF[6];
      this.F = new PointF[this.E.length];

      for (int var1 = 0; var1 < this.E.length; var1++) {
         this.E[var1] = new PointF();
         this.F[var1] = new PointF();
      }
   }

   @Override
   public strictfp PointF[] b() {
      if (this.E == null) {
         this.K();
      }

      return this.E;
   }

   @Override
   public strictfp PointF[] e_() {
      if (this.E == null) {
         this.K();
      }

      return this.F;
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.gameFramework.j.as var1) {
      var1.a(11);
      var1.a(this.e);
      var1.a(this.m);
      var1.a(this.n);
      var1.a(this.B.size());

      for (com.corrodinggames.rts.game.units.am var3 : this.B) {
         var1.a(var3);
      }

      var1.a(this.r);
      var1.a(this.o);
      var1.a(this.f);
      var1.a(this.s);
      var1.a(this.v);
      byte var5 = 0;
      if (this.dT != null) {
         var5 = (byte)this.dT.length;
      }

      var1.c(var5);
      if (this.dT != null) {
         for (int var6 = 0; var6 < var5; var6++) {
            com.corrodinggames.rts.game.units.custom.b.i var4 = this.dT[var6];
            var1.a(var4.b);
            var1.a(var4.c);
            var1.a(var4.d);
            var1.a(var4.i);
            var1.a(var4.k);
            var1.a(var4.j);
            var1.a(var4.m);
            var1.a(var4.n);
         }
      }

      this.dL.a(var1);
      var1.a(this.z);
      var1.a(this.i);
      var1.a(this.h);
      boolean var7 = this.ed != this.x.O;
      var1.a(var7);
      if (var7) {
         com.corrodinggames.rts.game.units.custom.g.a(this.ed, var1);
      }

      com.corrodinggames.rts.game.units.custom.as.a(this.y, this, var1);
      var1.a(this.q);
      super.a(var1);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.gameFramework.j.k var1) {
      if (var1.b() >= 32) {
         int var2 = var1.f();
         this.e = var1.g();
         this.m = var1.g();
         this.n = var1.e();
         this.B.clear();
         int var3 = var1.f();

         for (int var4 = 0; var4 < var3; var4++) {
            com.corrodinggames.rts.game.units.am var5 = var1.o();
            if (var5 != null) {
               this.B.add(var5);
            }
         }

         if (var2 >= 1) {
            this.r = var1.e();
         }

         if (var2 >= 2) {
            this.o = var1.g();
         }

         if (var2 >= 3) {
            this.f = var1.g();
            this.s = var1.g();
         }

         if (var2 >= 4) {
            this.v = var1.e();
         }

         if (var2 >= 5) {
            byte var7 = var1.d();
            if (var7 != 0) {
               this.du();
               if (this.dT == null) {
                  com.corrodinggames.rts.gameFramework.l.e("readIn: legs==null but leg data found in save, this might be due to missing or changed mods");
               }

               for (int var10 = 0; var10 < var7; var10++) {
                  com.corrodinggames.rts.game.units.custom.b.i var6;
                  if (this.dT == null) {
                     var6 = new com.corrodinggames.rts.game.units.custom.b.i();
                  } else if (var10 >= this.dT.length) {
                     com.corrodinggames.rts.gameFramework.l.e("readIn: legs " + var10 + ">=" + this.dT.length);
                     var6 = new com.corrodinggames.rts.game.units.custom.b.i();
                  } else {
                     var6 = this.dT[var10];
                  }

                  var6.b = var1.g();
                  var6.c = var1.g();
                  var6.d = var1.g();
                  var6.i = var1.g();
                  var6.k = var1.e();
                  var6.o = true;
                  var6.j = var1.e();
                  var6.m = var1.e();
                  var6.n = var1.e();
               }
            }
         }

         if (var2 >= 6) {
            this.dL.a(var1);
         }

         if (var2 >= 7) {
            com.corrodinggames.rts.game.units.as var8 = var1.q();
            if (var8 != null) {
               if (var8 instanceof l) {
                  this.z = (l)var8;
               } else {
                  com.corrodinggames.rts.gameFramework.l.b("Got non CustomUnitMetadata object of:" + var8.i() + " loading real_meta");
                  this.z = com.corrodinggames.rts.game.units.custom.l.b;
               }
            }
         }

         if (var2 >= 8) {
            this.i = var1.e();
            this.h = var1.e();
         }

         if (var2 >= 9) {
            boolean var9 = var1.e();
            if (var9) {
               this.a(com.corrodinggames.rts.game.units.custom.g.a(var1), true);
            }
         }

         if (var2 >= 10) {
            com.corrodinggames.rts.game.units.custom.as.a(this, var1, var2);
         }

         if (var2 >= 11) {
            this.q = var1.g();
         }
      }

      super.a(var1);
      if (this.dT != null) {
         this.dP = this.eo;
         this.dQ = this.ep;
         this.dR = this.eq;
         this.dS = this.cg;
      }
   }

   @Override
   public strictfp boolean cr() {
      return this.x.eM > 0;
   }

   @Override
   public strictfp int bB() {
      return this.B.size();
   }

   @Override
   public strictfp boolean bA() {
      return this.n;
   }

   @Override
   public strictfp boolean d(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      if (this.x.eM == 0) {
         return false;
      }

      if (this.n) {
         return false;
      }

      if (this.cm < 1.0F) {
         return false;
      }

      if (!this.G(var1)) {
         return false;
      }

      if (var1 == this) {
         return false;
      }

      if (this.bX == var1.bX || var2 || this.x.cB && this.bX == com.corrodinggames.rts.game.n.i) {
         if (this.x.eP != null && !this.x.eP.a() && !com.corrodinggames.rts.game.units.custom.g.a(this.x.eP, var1.de())) {
            return false;
         }

         if (this.x.eQ.size() > 0) {
            boolean var3 = false;

            for (com.corrodinggames.rts.game.units.ao var5 : this.x.eQ) {
               if (var5 == var1.h()) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               return false;
            }
         }

         boolean var6 = this.x.eR;
         return com.corrodinggames.rts.gameFramework.utility.y.a(var1, var6, this.x.eS);
      } else {
         return false;
      }
   }

   @Override
   public strictfp boolean e(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      if (!this.d(var1, var2)) {
         return false;
      }

      this.C(var1);
      return true;
   }

   public strictfp void C(com.corrodinggames.rts.game.units.am var1) {
      var1.cN = this;
      this.B.add(var1);
      if (this.x.cC && this.bX == com.corrodinggames.rts.game.n.i) {
         this.e(var1.bX);
      }

      this.a(com.corrodinggames.rts.game.units.custom.af.l, var1);
      var1.a(com.corrodinggames.rts.game.units.custom.af.o, this);
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      var2.bS.l(var1);
   }

   public strictfp void D(com.corrodinggames.rts.game.units.am var1) {
      this.a(com.corrodinggames.rts.game.units.custom.af.m, var1);
      var1.a(com.corrodinggames.rts.game.units.custom.af.p, this);
      if (this.x.cD && this.B.size() == 0) {
         this.e(com.corrodinggames.rts.game.n.i);
      }
   }

   @Override
   public strictfp void e(com.corrodinggames.rts.game.units.am var1) {
      if (var1.cN == this) {
         this.B.remove(var1);
         var1.cN = null;
         this.D(var1);
      } else {
         com.corrodinggames.rts.gameFramework.l.g("Unit is not being transported");
      }
   }

   public strictfp void L() {
      if (this.x.eM != 0) {
         this.n = true;
         this.m = 30.0F;
      }
   }

   public strictfp void M() {
      if (this.x.eM != 0) {
         this.n = false;
      }
   }

   public strictfp boolean g(boolean var1) {
      if (this.B.size() == 0) {
         return false;
      }

      boolean var2 = this.B.size() % 2 == 0;
      com.corrodinggames.rts.game.units.am var3 = (com.corrodinggames.rts.game.units.am)this.B.remove(this.B.size() - 1);
      return this.b(var3, var1, var2);
   }

   public strictfp boolean a(com.corrodinggames.rts.game.units.am var1, boolean var2, boolean var3) {
      this.B.remove(var1);
      return this.b(var1, var2, var3);
   }

   private strictfp boolean b(com.corrodinggames.rts.game.units.am var1, boolean var2, boolean var3) {
      float var4 = 180.0F;
      if (this.x.dk != null) {
         var4 = this.x.dk;
      }

      float var5 = 70.0F;
      if (this.x.dn != null) {
         var5 = this.x.dn;
      }

      float var6 = 7.0F;
      float var7 = this.x.di;
      float var8 = this.x.dj;
      float var9 = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.cg + var4) * var8 - com.corrodinggames.rts.gameFramework.f.j(this.cg + var4) * var7;
      float var10 = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.cg + var4) * var8 + com.corrodinggames.rts.gameFramework.f.k(this.cg + var4) * var7;
      var9 += com.corrodinggames.rts.gameFramework.f.k(this.cg + 90.0F) * (var3 ? -var6 : var6);
      var10 += com.corrodinggames.rts.gameFramework.f.j(this.cg + 90.0F) * (var3 ? -var6 : var6);
      if (!var2 && !this.bI()) {
         if (!com.corrodinggames.rts.gameFramework.utility.y.a(var1, var9, var10)) {
            var9 += 10.0F;
         }

         if (!com.corrodinggames.rts.gameFramework.utility.y.a(var1, var9, var10)) {
            var9 -= 20.0F;
         }

         if (!com.corrodinggames.rts.gameFramework.utility.y.a(var1, var9, var10)) {
            var9 -= 10.0F;
            var10 += 10.0F;
         }

         if (!com.corrodinggames.rts.gameFramework.utility.y.a(var1, var9, var10)) {
            var10 -= 20.0F;
         }
      }

      boolean var11;
      if (!var2 && !com.corrodinggames.rts.gameFramework.utility.y.a(var1, var9, var10) && !this.bI()) {
         var11 = false;
      } else {
         var11 = true;
         boolean var12 = false;
         com.corrodinggames.rts.game.units.custom.b.n var13 = null;
         if (var1 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var14 = (com.corrodinggames.rts.game.units.y)var1;
            if (var14.cO == this) {
               var13 = var14.dn();
               if (var13 == null) {
                  com.corrodinggames.rts.gameFramework.l.e("Unload, attachment data is null");
               }

               if (var13 != null) {
                  var12 = var13.E;
               }
            }
         }

         com.corrodinggames.rts.gameFramework.utility.y.a(var1, this);
         float var19 = this.cg + var4;
         if (!var12) {
            var1.eo = var9;
            var1.ep = var10;
            var1.cg = var19;
            var1.cd = 0.0F;
            var1.cc = 0.0F;
            var1.bZ = 0.0F;
            var1.ca = 0.0F;
            var1.bZ += 0.1F;
         }

         var1.bR = this;
         var1.bS = 45.0F;
         if (var12) {
            var1.bS = 85.0F;
         }

         if (var1 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var15 = (com.corrodinggames.rts.game.units.y)var1;
            if (!var12) {
               var15.j(var1.cg);
            }

            if (!this.x.eW.read(this)) {
               var15.az();
               if (var5 != 0.0F) {
                  var15.d(
                     var1.eo + com.corrodinggames.rts.gameFramework.f.k(var19 + (var3 ? -var6 : var6)) * var5,
                     var1.ep + com.corrodinggames.rts.gameFramework.f.j(var19 + (var3 ? -var6 : var6)) * var5
                  );
               }

               var15.ac = 0;
            } else {
               var15.aH();
            }
         }

         if (!var12) {
            if (!this.x.dm) {
               var1.eq = this.eq;
            }

            var1.eq = var1.eq + this.x.dl;
         }

         if (var1 instanceof j) {
            ((j)var1).dF();
         }
      }

      if (!var11) {
         this.B.add(var1);
      } else {
         this.D(var1);
      }

      return var11;
   }

   @Override
   public strictfp int bY() {
      return this.x.eM != 0 && this.x.x ? this.dI() : -1;
   }

   @Override
   public strictfp int bZ() {
      return this.x.eM != 0 && this.x.x ? this.x.eM : -1;
   }

   public strictfp void ds() {
      if (this.B.a > 0) {
         boolean var1 = this.x.eV.read(this);
         this.h(var1);
      }
   }

   public strictfp void h(boolean var1) {
      for (com.corrodinggames.rts.game.units.am var3 : this.B) {
         var3.cN = null;
         var3.eo = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.cg) * -9.0F;
         var3.ep = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.cg) * -9.0F;
         if (var1) {
            var3.cj();
         }
      }

      this.B.clear();
   }

   @Override
   public strictfp void bu() {
      if (!this.bV) {
         this.a(com.corrodinggames.rts.game.units.custom.af.c);
      }

      Object[] var1 = this.x.h.a();

      for (int var2 = this.x.h.a - 1; var2 >= 0; var2--) {
         com.corrodinggames.rts.game.units.custom.b.a var3 = (com.corrodinggames.rts.game.units.custom.b.a)var1[var2];
         var3.b(this);
      }

      super.bu();
   }

   @Override
   public strictfp void a() {
      this.ds();
      Object[] var1 = this.x.h.a();

      for (int var2 = this.x.h.a - 1; var2 >= 0; var2--) {
         com.corrodinggames.rts.game.units.custom.b.a var3 = (com.corrodinggames.rts.game.units.custom.b.a)var1[var2];
         var3.c(this);
      }

      com.corrodinggames.rts.game.n.a(this);
      this.dL.a(true);
      super.a();
   }

   public strictfp l dt() {
      return this.x;
   }

   @Override
   public strictfp boolean I() {
      if (this.x.aH) {
         return false;
      } else {
         return this.g ? false : this.cO == null;
      }
   }

   @Override
   public strictfp boolean aR() {
      if (this.x.dP) {
         return false;
      }

      com.corrodinggames.rts.game.units.custom.b.n var1 = this.dn();
      return var1 == null || var1.O;
   }

   @Override
   public strictfp boolean aS() {
      if (this.x.aH) {
         return false;
      }

      com.corrodinggames.rts.game.units.custom.b.n var1 = this.dn();
      return var1 == null || var1.H;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.ao h() {
      return this.x.fh;
   }

   @Override
   public strictfp boolean i() {
      return this.x.fh == com.corrodinggames.rts.game.units.ao.d ? this.eq >= 4.0F : false;
   }

   @Override
   public strictfp boolean Q() {
      return this.eq <= -1.0F;
   }

   @Override
   public strictfp boolean cv() {
      return this.h() == com.corrodinggames.rts.game.units.ao.e;
   }

   @Override
   public strictfp boolean ct() {
      return this.h() == com.corrodinggames.rts.game.units.ao.d;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e v() {
      return this.bX.k != -1 && this.x.as != null ? this.x.as[this.bX.R()] : null;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d() {
      return this.bV && this.x.an != null ? this.x.an : this.x.ar[this.bX.R()];
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e k() {
      return this.x.ap;
   }

   @Override
   public strictfp boolean F() {
      return com.corrodinggames.rts.gameFramework.l.B().bQ.renderExtraShadows && (!this.bV || this.eq >= 1.0F) && this.eq >= -1.0F;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d(int var1) {
      bn var2 = this.x.fQ[var1];
      if (var2.C != null && var2.C.read(this)) {
         return null;
      } else if (var2.aE != null) {
         return var2.aE[this.bX.R()];
      } else if (var2.aD != null) {
         return var2.aD;
      } else {
         return this.x.at != null ? this.x.at[this.bX.R()] : this.x.ao;
      }
   }

   @Override
   public strictfp float h(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.aG;
   }

   @Override
   public strictfp float i(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.aH;
   }

   @Override
   public strictfp boolean e() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.bI()) {
         var1.bU.a(this);
      }

      if (this.cm < 1.0F) {
         if (this.x.bx != null && this.x.bx.b()) {
            this.x.bx.a(this.eo, this.ep, this.eq, this.cg, null);
            return false;
         } else if (this.x.by != null && this.x.by.b()) {
            this.x.by.a(this.eo, this.ep, this.eq, this.cg, null);
            return false;
         } else {
            this.a(com.corrodinggames.rts.game.units.ab.a);
            return false;
         }
      } else {
         if (!this.x.fi) {
            this.S(0);
         }

         if (this.x.by != null && this.x.by.b()) {
            this.x.by.a(this.eo, this.ep, this.eq, this.cg, null);
         }

         if (this.x.bB != -1) {
            this.a(null, this.eo, this.ep, this.x.bB, null, 0);
         }

         if (this.x.bC != null) {
            com.corrodinggames.rts.game.n var2;
            if (this.x.bD && this.bt != null && this.bt.bX != null) {
               var2 = this.bt.bX;
            } else {
               var2 = this.bX;
            }

            if (!var2.E) {
               this.x.bC.a(this.eo, this.ep, this.eq, this.cg, var2, this.cG, this);
            }
         }

         this.bT = false;
         if (!this.x.fi) {
            this.ds();
         }

         if (this.x.bn) {
            boolean var7 = false;
            if (this.x.br && var1.O() && var1.bX.ay.i) {
               var7 = true;
            }

            if (!var7) {
               com.corrodinggames.rts.game.f var3 = com.corrodinggames.rts.game.units.d.q.a(this, this.eo, this.ep, this.eo, this.ep);
               var3.aH = false;
               var3.Z = this.x.bo;
               var3.Y = this.x.bp;
            }
         }

         if (this.x.bm != 0) {
            com.corrodinggames.rts.game.units.ai var8 = new com.corrodinggames.rts.game.units.ai(false);
            var8.eo = this.eo;
            var8.ep = this.ep;
            var8.b(com.corrodinggames.rts.game.n.h);
            com.corrodinggames.rts.game.n.c(var8);
         }

         if (this.x.bz != null) {
            this.x.bz.a(this.eo, this.ep, 1.0F);
         }

         if (this.x.eD) {
            if (this.x.bz == null) {
               var1.bM.a(com.corrodinggames.rts.gameFramework.a.e.A, 0.8F, this.eo, this.ep);
            }

            if (this.x.bu) {
               if (!this.i() && !this.x.eJ) {
                  com.corrodinggames.rts.game.l.a(this, 1);
               }

               if (this.x.bt != null) {
                  this.a(this.x.bt, true);
               } else if (this.x.bj) {
                  this.a(com.corrodinggames.rts.game.units.ab.d);
               }
            }

            if (this.x.eE) {
               for (int var9 = 0; var9 < this.bp(); var9++) {
                  var1.bR.d(this.eo, this.ep, this.eq);
               }
            }
         } else {
            if (this.dT != null) {
               this.dv();

               for (int var10 = 0; var10 < this.dT.length; var10++) {
                  com.corrodinggames.rts.game.units.custom.b.i var12 = this.dT[var10];
                  ba var4 = this.x.ax[var10];
                  float var5 = this.eo + var12.b;
                  float var6 = this.ep + var12.c;
                  if (var4.J && !var4.p && (var4.q == null || !var4.q.read(this))) {
                     if (!com.corrodinggames.rts.gameFramework.utility.y.d(var5, var6) && !this.x.eJ) {
                        com.corrodinggames.rts.game.l.a(var5, var6);
                     }

                     var1.bR.b(var5, var6, 0.0F);
                  }
               }
            }

            if (!this.i()) {
               if (this.x.bu) {
                  if (this.x.bt != null) {
                     this.a(this.x.bt, true);
                  } else {
                     this.a(com.corrodinggames.rts.game.units.ab.b);
                  }
               }
            } else {
               if (this.x.bu) {
                  if (this.x.bt != null) {
                     this.a(this.x.bt, false);
                  } else {
                     var1.bR.b(this.eo, this.ep, this.eq);
                  }
               }

               for (int var11 = 0; var11 < this.bp(); var11++) {
                  var1.bR.e(this.eo, this.ep, this.eq);
               }
            }
         }

         if (this.x.fi) {
            return true;
         } else if (this.x.an != null) {
            this.M = this.x.an;
            this.a = 0;
            this.ew = true;
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public strictfp void bq() {
      if (!this.x.eJ) {
         super.bq();
      }
   }

   @Override
   public strictfp void U() {
      super.U();

      for (int var1 = 0; var1 < this.x.fQ.length; var1++) {
         com.corrodinggames.rts.game.units.ap var2 = this.cL[var1];
         com.corrodinggames.rts.gameFramework.l.e("Dir was:" + var2.a + " for name:" + this.x.fQ[var1].a);
         com.corrodinggames.rts.gameFramework.l.e("lockDelay:" + var2.d + " shootCooldown:" + var2.e);
         com.corrodinggames.rts.gameFramework.l.e("updateAndShouldResetTurret:" + this.b(var1, 0.0F));
         float var3 = this.C(var1);
         com.corrodinggames.rts.gameFramework.l.e("idleDir:" + var3);
         float var4 = com.corrodinggames.rts.gameFramework.f.c(var2.a, var3, 360.0F);
         com.corrodinggames.rts.gameFramework.l.e("diffDir:" + var4);
      }
   }

   public strictfp void a(l var1, boolean var2, boolean var3) {
      this.a(var1, var2, var3, null);
   }

   public strictfp void a(l var1, boolean var2, boolean var3, at[] var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      l var6 = this.x;
      as var7 = this.y;
      this.x = var1;
      this.dz = this.x;
      this.y = var1.cL;
      if (var3) {
         com.corrodinggames.rts.game.units.custom.as.a(this, var7, var6);
      } else if (var4 != null) {
         com.corrodinggames.rts.game.units.custom.as.a(this, var7, var4);
      }

      this.bS();
      if (!var3) {
         this.j(true);
      }

      if (!var2) {
         if (var1.fQ.length > 1) {
            boolean var8 = true;
            if (var1.fQ.length != var6.fQ.length) {
               var8 = false;
            } else {
               for (int var9 = 0; var9 < var1.fQ.length; var9++) {
                  bn var10 = var1.fQ[var9];
                  bn var11 = var6.fQ[var9];
                  if (!var10.a.equalsIgnoreCase(var11.a)) {
                     var8 = false;
                     break;
                  }
               }
            }

            if (!var8) {
               com.corrodinggames.rts.game.units.ap[] var16 = new com.corrodinggames.rts.game.units.ap[var1.fQ.length];

               for (int var19 = 0; var19 < var1.fQ.length; var19++) {
                  bn var24 = var1.fQ[var19];
                  bn var12 = var6.e(var24.a);
                  if (var12 != null) {
                     var16[var24.e] = this.cL[var12.e];
                     this.cL[var12.e] = null;
                  }
               }

               for (int var20 = 0; var20 < var1.fQ.length; var20++) {
                  if (var16[var20] == null) {
                     for (int var25 = 0; var25 < var1.fQ.length; var25++) {
                        if (this.cL[var25] != null) {
                           var16[var20] = this.cL[var25];
                           this.cL[var25] = null;
                           break;
                        }
                     }

                     if (var16[var20] == null) {
                        var16[var20] = new com.corrodinggames.rts.game.units.ap();
                     }

                     var16[var20].a(this.cg);
                  }
               }

               this.cL = var16;
            }
         }
      } else {
         for (int var14 = 0; var14 < var1.fQ.length; var14++) {
            float var17 = this.cg + this.B(var14);
            this.cL[var14].a(var17);
         }
      }

      if (this.x.ae) {
         this.V(this.x.af);
         this.W(this.x.ag);
      } else {
         this.T(this.x.af);
         this.U(this.x.ag);
      }

      this.ew = false;
      this.cj = this.x.cW;
      this.ck = this.x.dd;
      if (this.bV) {
         this.a = 0;
      } else {
         this.a = this.x.Y;
      }

      this.g = false;
      if (var2) {
         this.eq = this.eq + this.x.dS;
      }

      float var15 = this.cv;
      this.cv = this.y.c;
      if (var2) {
         this.o(this.cv);
      } else if (var15 == 0.0F) {
         this.o(this.cv);
      } else {
         this.o(this.cu / var15 * this.cv);
      }

      float var18 = this.cA;
      this.cA = this.y.g;
      if (this.x.cM) {
         if (this.cx > this.cA) {
            this.cx = this.cA;
         }
      } else if (var2) {
         this.cx = this.cA;
      } else if (var18 == 0.0F) {
         this.cx = this.cA;
      } else {
         this.cx = this.cx / var18 * this.cA;
      }

      if (this.x.cO) {
         if (this.cB > this.y.d) {
            this.cB = this.y.d;
         }
      } else if (var2) {
         this.cB = this.y.d * this.x.cS;
      } else if (var7.d == 0.0F) {
         this.cB = this.y.d;
      } else {
         this.cB = this.cB / var7.d * this.y.d;
      }

      if (this.bX == null) {
         this.M = this.x.ad;
      } else {
         this.S();
      }

      if (this.x.aH && var2) {
         this.cg = -90.0F;
      }

      this.f_();
      if (!var2
         && (this.bx != null || this.by != null)
         && (!com.corrodinggames.rts.game.units.custom.d.b.b(this.x.ch, var6.ch) || !com.corrodinggames.rts.game.units.custom.d.b.b(this.x.cj, var6.cj))) {
         this.bx = null;
         this.by = null;
      }

      if (!var2) {
         boolean var21 = this.x.j() != var6.j();
         if (this.x.j()) {
            this.cd = 0.0F;
            this.cc = 0.0F;
            if (var6.j() && !this.x.cX.equals(var6.cX)) {
               var21 = true;
            }
         }

         if (var21) {
            var5.bU.a(this);
         }
      }

      this.j = 1.0F;
      if (this.x.cI != -2) {
      }

      if (!this.bV) {
         this.dF();
      }

      if (this.x.eF) {
      }

      this.du();
      this.dg().a(this.x);
      if (!var2) {
         int var22 = this.bl();

         for (int var26 = 0; var26 < var22; var26++) {
            com.corrodinggames.rts.game.units.ap var29 = this.cL[var26];
            bn var13 = this.x.fQ[var26];
            if (var13 != null) {
               if (var29.e > var13.m) {
                  var29.e = var13.m;
               }

               if (var29.f > var13.n) {
                  var29.f = var13.n;
               }
            }
         }
      }

      if (!var2) {
         if (!this.x.dc) {
            this.dL.b = null;
         }

         if (this.x.fg != var6.fg) {
            this.aH();
         }
      }

      if (this.x.cD && this.B.size() == 0) {
         this.b(com.corrodinggames.rts.game.n.i);
      }

      if (this.cG && !var5.bS.i(this)) {
         var5.bS.l(this);
      }

      if (!var2) {
         Object[] var23 = this.x.h.a();

         for (int var27 = this.x.h.a - 1; var27 >= 0; var27--) {
            com.corrodinggames.rts.game.units.custom.b.a var30 = (com.corrodinggames.rts.game.units.custom.b.a)var23[var27];
            var30.a(this, var6);
         }

         if (this.cm >= 1.0F) {
            if (this.y.n > var7.n) {
               this.c(false);
            }
         } else {
            int var28 = var6.dh != -1 ? var6.dh : var7.n;
            int var31 = this.x.dh != -1 ? this.x.dh : this.y.n;
            if (var31 > var28) {
               this.c(false);
            }
         }
      }

      if (this.i && this.x.dv != null) {
         this.b.a(this.x.dv, 7, true);
      }
   }

   @Override
   public strictfp void f_() {
      if (this.x.aH) {
         this.bT = false;
      } else if (!this.bV) {
         this.bT = true;
         if (this.x.eC) {
            this.bT = false;
         }
      } else {
         this.bT = false;
      }

      if (this.cO != null) {
         this.bT = false;
      }
   }

   public strictfp j(boolean var1, l var2) {
      super(var1);
      this.a(var2, true, false);
   }

   @Override
   public strictfp void a(float var1) {
      boolean var2 = this.i;
      if (var2) {
         this.i = false;
         Object[] var3 = this.x.h.a();

         for (int var4 = this.x.h.a - 1; var4 >= 0; var4--) {
            com.corrodinggames.rts.game.units.custom.b.a var5 = (com.corrodinggames.rts.game.units.custom.b.a)var3[var4];
            var5.a(this);
         }

         this.b(com.corrodinggames.rts.game.units.custom.af.a);
      }

      l var21 = this.x;
      super.a(var1);
      if (this.bV && !this.l) {
         if (this.eq > 0.0F) {
            if (var21.fi && (this.cf != 0.0F || this.cc != 0.0F || this.cd != 0.0F)) {
               this.f += 0.017F * var1;
               this.eq = this.eq - this.f * var1;
               PointF var26 = this.n(var1);
               this.eo = this.eo + var26.a;
               this.ep = this.ep + var26.b;
               if (var21.fg == com.corrodinggames.rts.game.units.ao.d) {
                  com.corrodinggames.rts.gameFramework.l var29 = com.corrodinggames.rts.gameFramework.l.B();
                  this.dq += var1;
                  this.do += var1;
                  if (var21.fj && this.dq > 9.0F) {
                     this.dq = com.corrodinggames.rts.gameFramework.f.c(1.0F, 3.0F);
                     com.corrodinggames.rts.gameFramework.d.e var6 = var29.bR
                        .b(this.eo, this.ep, this.eq, com.corrodinggames.rts.gameFramework.d.d.a, false, com.corrodinggames.rts.gameFramework.d.h.b);
                     if (var6 != null) {
                        var6.aq = 0;
                        var6.ap = 0;
                        var6.ar = 2;
                        var6.r = true;
                        var6.E = 0.5F;
                        var6.W = 60.0F;
                        var6.V = 60.0F;
                        var6.G = 0.9F;
                        var6.F = 1.2F;
                        var6.as = false;
                        var6.P = 0.0F;
                        var6.Q = 0.0F;
                     }
                  }

                  if (this.do > 7.0F) {
                     this.do = 0.0F;
                     com.corrodinggames.rts.gameFramework.d.e var34 = var29.bR
                        .b(this.eo, this.ep, this.eq, com.corrodinggames.rts.gameFramework.d.d.a, false, com.corrodinggames.rts.gameFramework.d.h.a);
                     if (var34 != null) {
                        com.corrodinggames.rts.gameFramework.d.f.b(var34, true);
                        var34.I = this.eo;
                        var34.J = this.ep;
                        var34.K = this.eq;
                        var34.P = var34.P + (com.corrodinggames.rts.gameFramework.f.c(-0.1F, 0.1F) + this.cc);
                        var34.Q = var34.Q + (com.corrodinggames.rts.gameFramework.f.c(-0.1F, 0.1F) + this.cd);
                        var34.I = var34.I + com.corrodinggames.rts.gameFramework.f.c(-4.0F, 4.0F);
                        var34.J = var34.J + com.corrodinggames.rts.gameFramework.f.c(-4.0F, 4.0F);
                     }
                  }
               }
            } else {
               this.f = this.f + var21.dW * var1;
               this.eq = this.eq - this.f * var1;
            }
         } else if (!this.k) {
            this.k = true;
            if (var21.fi) {
               this.ds();
               this.S(0);
               if (var21.an != null) {
                  this.M = var21.an;
                  this.a = 0;
                  this.ew = true;
               } else {
                  this.ci();
               }
            }

            if (this.f > 0.5) {
               if (var21.bw != null && var21.bw.a()) {
                  var21.bw.a(this.eo, this.ep, this.eq, this.cg, null);
               }

               if (this.cK()) {
                  if (var21.bv) {
                     this.a(com.corrodinggames.rts.game.units.ab.a);
                  }

                  if (this.cJ()) {
                     com.corrodinggames.rts.gameFramework.l.B().bR.a(this.eo, this.ep, 0.0F, 0, 0.0F, 0.0F, this.cg);
                  }
               } else if (var21.bv) {
                  this.a(com.corrodinggames.rts.game.units.ab.b);
               }
            }

            this.f = 0.0F;
         } else if (this.cK()) {
            if (this.eq > -10.0F) {
               this.f += 8.0E-4F * var1;
               this.eq = this.eq - this.f * var1;
               if (this.cJ()) {
                  this.t += var1;
                  if (this.t > 30.0F) {
                     this.t = 0.0F;
                     if (this.s_()) {
                        com.corrodinggames.rts.gameFramework.l var27 = com.corrodinggames.rts.gameFramework.l.B();
                        com.corrodinggames.rts.gameFramework.d.e var30 = var27.bR.b(this.eo, this.ep, this.eq, this.cg);
                        if (var30 != null) {
                           var30.P = 0.0F;
                           var30.Q = -0.1F;
                        }
                     }
                  }
               }
            } else {
               this.l = true;
            }
         } else {
            this.eq = 0.0F;
            this.l = true;
         }
      }

      if (!this.bV) {
         com.corrodinggames.rts.gameFramework.l var28 = com.corrodinggames.rts.gameFramework.l.B();
         if (var21.bh != 0.0F && this.cm < 1.0F) {
            float var31 = this.cm + var21.bh * var1;
            if (var31 >= 1.0F) {
               com.corrodinggames.rts.game.n.b(this);
               this.cm = 1.0F;
               this.cn = 1.0F;
               com.corrodinggames.rts.game.n.c(this);
            } else {
               this.cm = var31;
               this.cn = var31;
            }
         }

         if (!this.bT()) {
            if (this.cm < 1.0F) {
               if (var21.dw != null) {
                  this.b.a(var21.dw, 8);
                  this.b.a(var1);
               } else if (var21.dx != null) {
                  this.b.a(var21.dx, 99);
                  this.b.b = this.cm;
                  this.b.d = 0.0F;
                  this.b.a(var1);
               }
            }

            Object[] var33 = var21.h.a();

            for (int var37 = var21.h.a - 1; var37 >= 0; var37--) {
               com.corrodinggames.rts.game.units.custom.b.a var48 = (com.corrodinggames.rts.game.units.custom.b.a)var33[var37];
               var48.a(this, var1);
            }

            boolean var38 = true;
            if (this.cm < 1.0F && !var21.cd || this.cN != null && !var21.cc) {
               var38 = false;
            }

            if (var38) {
               this.b(var1, var2);
               var21 = this.x;
            }
         } else {
            Object[] var32 = var21.h.a();

            for (int var35 = var21.h.a - 1; var35 >= 0; var35--) {
               com.corrodinggames.rts.game.units.custom.b.a var7 = (com.corrodinggames.rts.game.units.custom.b.a)var32[var35];
               var7.b(this, var1);
            }

            boolean var36 = this.h;
            if (var36) {
               this.h = false;
               this.a(com.corrodinggames.rts.game.units.custom.af.b);
            }

            if (this.y.p != 0.0F && (this.cu < this.cv || this.y.p < 0.0F)) {
               this.cu = this.cu + this.y.p * var1;
               if (this.cu > this.cv) {
                  this.cu = this.cv;
               }
            }

            if (this.y.d != 0.0F) {
               float var39;
               if (!this.v) {
                  var39 = var21.cP;
               } else {
                  var39 = var21.cQ;
               }

               if (this.cB < this.y.d || var39 < 0.0F) {
                  this.cB += var39 * var1;
               }

               if (this.cB >= this.y.d) {
                  this.cB = this.y.d;
                  this.v = false;
               }

               if (this.cB <= 0.0F) {
                  if (var21.bk) {
                     this.bv();
                     return;
                  }

                  this.cB = 0.0F;
               }
            }

            if (this.cA != 0.0F) {
               if (this.y.h != 0.0F) {
                  this.cx = this.cx + this.y.h * var1;
                  if (this.cx > this.cA) {
                     this.cx = this.cA;
                  }
               }

               if (this.cx < 0.0F) {
                  this.cx = 0.0F;
               }

               if (this.cy != 0.0F) {
                  this.cy = this.cy - this.cy * 0.02F * var1;
                  this.cy = com.corrodinggames.rts.gameFramework.f.a(this.cy, 0.0F, var21.cV * var1);
                  if (this.cy > 50.0F) {
                     this.cy = 50.0F;
                  }
               }
            }

            this.dL.a(var1);
            var21 = this.x;
            if (var21.fp) {
               com.corrodinggames.rts.game.units.e.b.a(var1, this);
            }

            if (var21.cn) {
               this.o += var1;
               if (this.o > var21.cr - 0.1F) {
                  this.o = this.o - var21.cr;
                  boolean var40 = var21.cx.read(this);
                  if (this.p != var40) {
                     com.corrodinggames.rts.game.n.a(this);
                     this.p = var40;
                     com.corrodinggames.rts.game.n.c(this);
                  }

                  if (this.p) {
                     var21.co.g(this);
                  }
               }
            }

            if (var21.ct != null) {
               this.q += var1;
               if (this.q >= var21.cu) {
                  this.q = 0.0F;
                  var21.ct.writeToUnit(this);
               }
            }

            if (this.cK) {
               this.b.a(var21.ds, 3);
            } else if (!this.b.e || this.b.a == var21.dt) {
               this.b.a(var21.dt, 2);
            }

            if (var21.bL) {
               if (var21.bJ && var28.dd) {
                  if (this.cf > 0.0F || this.cf < 0.0F && var21.bK) {
                     this.t += var1;
                  }

                  if (this.t > 10.0F) {
                     this.t = 0.0F;
                     if (this.el && this.cJ()) {
                        float var41 = this.cg + 180.0F;
                        if (this.cf < 0.0F) {
                           var41 += 180.0F;
                        }

                        float var8 = this.cj - 6.0F;
                        if (var8 < 4.0F) {
                           var8 = 4.0F;
                        }

                        float var9 = this.eo + com.corrodinggames.rts.gameFramework.f.k(var41) * var8;
                        float var10 = this.ep + com.corrodinggames.rts.gameFramework.f.j(var41) * var8;
                        var28.bR.b(var9, var10, 0.0F, var41);
                     }
                  }
               }

               if (var28.dc && (this.cf > 0.0F || this.cf < 0.0F) && this.el) {
                  this.d += var1;
                  if (this.d > var21.bR) {
                     this.d = 0.0F;
                     if (this.cf > 0.0F) {
                        if (var21.bO != null) {
                           var21.bO.a(this.eo, this.ep, this.eq, this.cg, this);
                        }
                     } else if (var21.bP != null) {
                        float var42 = this.cg;
                        if (var21.bQ) {
                           var42 += 180.0F;
                        }

                        var21.bP.a(this.eo, this.ep, this.eq, var42, this);
                     }

                     if (var21.bM && (this.cf > 0.0F || var21.bN) && !this.cJ()) {
                        for (int var43 = 0; var43 <= 1; var43++) {
                           float var49 = var43 == 0 ? -20 : 20;
                           float var54 = this.cg + 180.0F;
                           if (this.cf < 0.0F) {
                              var49 += 180.0F;
                              var54 += 180.0F;
                           }

                           var54 += com.corrodinggames.rts.gameFramework.f.c(-7.0F, 7.0F);
                           float var63 = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.cg + 180.0F + var49) * (this.cj - 1.0F);
                           float var11 = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.cg + 180.0F + var49) * (this.cj - 1.0F);
                           com.corrodinggames.rts.gameFramework.d.e var12 = var28.bR.c(var63, var11, this.eq, var54, 0);
                           if (var12 != null) {
                              var12.P = var12.P + com.corrodinggames.rts.gameFramework.f.c(-0.15F, 0.15F);
                              var12.Q = var12.Q + com.corrodinggames.rts.gameFramework.f.c(-0.15F, 0.15F);
                           }
                        }
                     }
                  }
               }
            }

            if (var21.eM > 0) {
               if (var21.eY != 0.0F && this.B.a > 0) {
                  Object[] var44 = this.B.a();

                  for (int var50 = 0; var50 < this.B.a; var50++) {
                     com.corrodinggames.rts.game.units.am var56 = (com.corrodinggames.rts.game.units.am)var44[var50];
                     if (var56.cu < var56.cv || var21.eY < 0.0F) {
                        var56.cu = var56.cu + var21.eY * var1;
                        if (var56.cu > var56.cv) {
                           var56.cu = var56.cv;
                        }
                     }
                  }
               }

               if (this.n && var21.fc.read(this)) {
                  this.m = com.corrodinggames.rts.gameFramework.f.a(this.m, var1);
                  if (this.m == 0.0F) {
                     this.m = var21.eN;
                     if (this.B.size() == 0) {
                        this.n = false;
                     } else {
                        this.g(false);
                        if (this.B.size() == 0) {
                           this.n = false;
                        }
                     }
                  }
               }
            }

            if (!this.cK) {
               this.s += var1;
            } else {
               this.s = 0.0F;
            }

            if (var21.fg != com.corrodinggames.rts.game.units.ao.d && this.cO == null) {
               this.dF();
            }

            if ((var21.fg == com.corrodinggames.rts.game.units.ao.g || var21.fg == com.corrodinggames.rts.game.units.ao.h) && this.cK) {
               if (this.cI()) {
                  this.j = 0.7F;
               } else {
                  this.j = 1.0F;
               }
            }

            if (var21.fg == com.corrodinggames.rts.game.units.ao.d) {
               this.e += 2.0F * var1;
               if (this.e > 360.0F) {
                  this.e -= 360.0F;
               }

               boolean var45 = this.i();
               boolean var51 = false;
               if (var21.dQ) {
                  boolean var57 = this.cK();
                  if (!this.cK && !var57 && this.s > 3.0F && (!var21.dR || this.aq())) {
                     var51 = true;
                  }
               }

               if (this.cO == null) {
                  if (var51) {
                     float var58;
                     if (var21.dU < 0.0F) {
                        var58 = com.corrodinggames.rts.gameFramework.f.c(this.eq - 2.0F) * 0.05F * 0.4F + 0.2F;
                     } else {
                        var58 = var21.dU;
                     }

                     this.eq = com.corrodinggames.rts.gameFramework.f.a(this.eq, 2.0F, var58 * var1);
                  } else {
                     float var59 = this.y.q + com.corrodinggames.rts.gameFramework.f.j(this.e) * var21.dT;
                     float var64;
                     if (var21.dU < 0.0F) {
                        var64 = com.corrodinggames.rts.gameFramework.f.c(this.eq - 2.0F) * 0.05F * 0.4F + 0.2F;
                     } else {
                        var64 = var21.dU;
                     }

                     float var68 = com.corrodinggames.rts.gameFramework.f.c(this.eq - var59) * 0.05F * 0.3F + 0.1F;
                     var64 = com.corrodinggames.rts.gameFramework.f.b(var64, var68);
                     this.eq = com.corrodinggames.rts.gameFramework.f.a(this.eq, var59, var64 * var1);
                  }

                  if (var45 != this.i()) {
                     this.ay = true;
                     this.dF();
                  }
               }
            } else {
               float var46 = this.y.q - var21.dT;
               if (this.eq < var46) {
                  this.eq += 0.2F * var1;
                  if (this.eq >= var46) {
                     this.eq = var46;
                  }
               }

               if ((this.y.q != 0.0F || var21.dT != 0.0F || this.eq > 0.0F) && this.cO == null) {
                  float var52 = this.y.q;
                  if (var21.dT != 0.0F) {
                     this.e += 2.0F * var1;
                     if (this.e > 360.0F) {
                        this.e -= 360.0F;
                     }

                     var52 += com.corrodinggames.rts.gameFramework.f.j(this.e) * var21.dT;
                  }

                  float var60;
                  if (var21.dU < 0.0F) {
                     var60 = com.corrodinggames.rts.gameFramework.f.c(this.eq - 2.0F) * 0.05F * 0.4F + 0.2F;
                  } else {
                     var60 = var21.dU;
                  }

                  float var66 = com.corrodinggames.rts.gameFramework.f.c(this.eq - var52) * 0.05F * 0.3F + 0.1F;
                  var60 = com.corrodinggames.rts.gameFramework.f.b(var60, var66);
                  this.eq = com.corrodinggames.rts.gameFramework.f.a(this.eq, var52, var60 * var1);
                  boolean var69 = false;
                  if (this.eq > this.y.q + var21.dT + 1.0F) {
                     this.f = this.f + var21.dV * var1;
                     if (this.eq < 0.0F) {
                        this.f = com.corrodinggames.rts.gameFramework.f.b(this.f, 0.2F);
                     }

                     this.eq = this.eq - this.f * var1;
                     if (this.f > 1.5) {
                        this.dq += var1;
                        if (this.dq > 0.5) {
                           this.dq = 0.0F;
                           com.corrodinggames.rts.gameFramework.d.e var71 = var28.bR
                              .b(
                                 this.eo + com.corrodinggames.rts.gameFramework.f.c(-this.cj, this.cj),
                                 this.ep + com.corrodinggames.rts.gameFramework.f.c(-this.cj, this.cj),
                                 this.eq,
                                 com.corrodinggames.rts.gameFramework.d.d.a,
                                 false,
                                 com.corrodinggames.rts.gameFramework.d.h.c
                              );
                           if (var71 != null) {
                              var71.aq = 0;
                              var71.ap = 0;
                              var71.ar = 2;
                              var71.r = true;
                              var71.s = true;
                              var71.t = 40.0F;
                              var71.an = true;
                              var71.P = 0.1F;
                              var71.R = 0.0F;
                              var71.u = true;
                              var71.E = 0.4F;
                              var71.W = 380.0F;
                              var71.V = var71.W;
                              var71.G = 0.8F;
                              var71.F = 1.7F;
                              var71.as = false;
                              var71.P = var71.P + com.corrodinggames.rts.gameFramework.f.c(-0.04F, 0.04F);
                              var71.Q = var71.Q + com.corrodinggames.rts.gameFramework.f.c(-0.04F, 0.04F);
                           }
                        }
                     }

                     if (this.eq <= this.y.q + var21.dT + 1.0F) {
                        if (this.f > 2.0F) {
                           var69 = true;
                        }

                        if (this.eq < this.y.q + var21.dT) {
                           this.eq = this.y.q + var21.dT;
                        }

                        this.f = 0.0F;
                     }
                  } else {
                     if (this.f > 2.0F) {
                        var69 = true;
                     }

                     this.f = 0.0F;
                  }

                  if (var69) {
                     com.corrodinggames.rts.gameFramework.d.e var72 = var28.bR.c(this.eo, this.ep, this.eq, 0);
                     if (var72 != null) {
                        var72.G = 0.8F;
                        var72.F = 1.4F;
                        var72.V = 60.0F;
                        var72.W = var72.V;
                     }
                  }
               }
            }

            boolean var47 = false;
            boolean var53 = false;
            if (var21.bg) {
               var53 = true;
            }

            if (this.z != null && this.z.bg) {
               var53 = true;
            }

            if (var53) {
               com.corrodinggames.rts.game.units.a.s var62 = this.dL.d();
               boolean var67 = false;
               if (var62 != null) {
                  if (var62 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
                     com.corrodinggames.rts.game.units.custom.a.g var70 = (com.corrodinggames.rts.game.units.custom.a.g)var62;
                     com.corrodinggames.rts.game.units.custom.a.d var73 = var70.a;
                     boolean var13 = false;
                     var67 = var70.L();
                     if (var73.l != null) {
                        com.corrodinggames.rts.game.units.as var14 = var73.l.c();
                        if (var14 != null && var14 instanceof l) {
                           var47 = true;
                           if (var14 != var21) {
                              if (this.z != null) {
                                 com.corrodinggames.rts.game.n.b(this);
                                 this.a(this.z, false, false, this.A);
                                 this.z = null;
                                 this.A = null;
                                 var21 = this.x;
                                 com.corrodinggames.rts.game.n.c(this);
                              }

                              com.corrodinggames.rts.game.n.b(this);
                              this.z = var21;
                              this.A = var73.m;
                              this.a((l)var14, false, false, var73.m);
                              var21 = this.x;
                              com.corrodinggames.rts.game.n.c(this);
                           }
                        }
                     }

                     if (var73.W != null) {
                        float var74 = var73.W;
                        if (var73.Z) {
                           float var15 = this.eo;
                           float var16 = this.ep;
                           com.corrodinggames.rts.game.units.d.j var17 = this.dL.b();
                           if (var17 != null) {
                              float var18 = Float.MIN_VALUE;
                              float var19 = Float.MIN_VALUE;
                              if (var17.i != null) {
                                 var18 = var17.i.eo;
                                 var19 = var17.i.ep;
                              } else if (var17.h != null) {
                                 var18 = var17.h.a;
                                 var19 = var17.h.b;
                              }

                              if (var18 > Float.MIN_VALUE) {
                                 float var20 = com.corrodinggames.rts.gameFramework.f.d(var15, var16, var18, var19);
                                 var74 += var20;
                              }
                           }
                        }

                        float var75;
                        if (var73.aa == null) {
                           var75 = this.a(var1, var74, true, var73.X);
                        } else {
                           int var76 = var73.aa.e;
                           var75 = this.a((float)var1, var74, var76);
                           com.corrodinggames.rts.game.units.ap var77 = this.cL[var76];
                           var77.b(5);
                           var77.b = var77.a;
                        }

                        if (var73.Y && com.corrodinggames.rts.gameFramework.f.c(var75) > 5.0F) {
                           var13 = true;
                        }
                     }

                     if (var73.V != null && !var13) {
                        this.b.a(var73.V.b(), 10);
                     }

                     if (var13) {
                        this.dL.e = 0.0F;
                     }
                  }

                  if (var21.dy != null && var62.i() != null && this.dL.e >= var21.dy.q) {
                     this.b.a(var21.dy, 5);
                  }
               }

               this.g = var67;
               if (this.g) {
                  this.cc = 0.0F;
                  this.cd = 0.0F;
                  this.cf = 0.0F;
               }
            }

            if (this.z != null && !var47) {
               com.corrodinggames.rts.game.n.b(this);
               this.a(this.z, false, false, this.A);
               this.z = null;
               this.A = null;
               var21 = this.x;
               com.corrodinggames.rts.game.n.c(this);
            }

            this.b.a(var1);
            this.b(var1, var2);
            var21 = this.x;
         }
      }
   }

   @Override
   public strictfp float cy() {
      int var1 = this.x.co.b;
      return !this.p ? 0.0F : var1 * this.x.cs;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.e.f cz() {
      return !this.p ? com.corrodinggames.rts.game.units.custom.e.f.a : this.x.cp;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.e.f cA() {
      return !this.p ? com.corrodinggames.rts.game.units.custom.e.f.a : this.x.cq;
   }

   @Override
   public strictfp boolean a(int var1, com.corrodinggames.rts.game.units.am var2, boolean var3, boolean var4) {
      bn var5 = this.x.fQ[var1];
      return this.a(var5, var1, var2, var3, var4);
   }

   public final strictfp boolean a(bn var1, int var2, float var3, float var4, boolean var5) {
      com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
      float var7 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var3, var4);
      if (var7 > var1.ae) {
         if (this.bX == var6.bs) {
            var6.bS.b("Location too far");
         }

         return false;
      } else if (var7 < var1.ah) {
         if (this.bX == var6.bs) {
            var6.bS.b("Location too close");
         }

         return false;
      } else {
         return true;
      }
   }

   public final strictfp boolean a(bn var1, int var2, com.corrodinggames.rts.game.units.am var3, boolean var4, boolean var5) {
      if (!var4 && (var1.I || var5)) {
         float var6 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var3.eo, var3.ep);
         if (var6 > var1.ae) {
            return false;
         }

         if (var6 < var1.ah) {
            return false;
         }
      }

      if (!var1.H) {
         return true;
      }

      if (var1.ai != -1.0F) {
         float var9;
         if (var1.w != -1) {
            var9 = this.cL[var1.w].a + var1.j;
         } else {
            var9 = this.cg + var1.j;
         }

         float var7 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var3.eo, var3.ep);
         float var8 = com.corrodinggames.rts.gameFramework.f.c(var9, var7, 360.0F);
         if (com.corrodinggames.rts.gameFramework.f.c(var8) > var1.ai) {
            return false;
         }
      }

      if (var1.N != null && !var1.N.read(this)) {
         return false;
      } else if (var1.O != null && !com.corrodinggames.rts.game.units.custom.g.a(var1.O, var3.de())) {
         return false;
      } else if (var1.P != null && com.corrodinggames.rts.game.units.custom.g.a(var1.P, var3.de())) {
         return false;
      } else if (var3.i()) {
         return var1.J != null ? var1.J.read(this) : true;
      } else if (var3.Q()) {
         return var1.L != null ? var1.L.read(this) : true;
      } else if (var1.M != null && !var1.M.read(this) && !var3.cH()) {
         return false;
      } else {
         return var1.K != null ? var1.K.read(this) : true;
      }
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.am var1, int var2) {
      bn var3 = this.x.fQ[var2];
      if (var3.B) {
         if (this.a(var3, var2, var1, false, false)) {
            for (int var4 = 0; var4 < this.x.fQ.length; var4++) {
               bn var5 = this.x.fQ[var4];
               if (var5 != null && var4 != var2 && var5.ao != null && var5.ao == var3 && this.cL[var4].e < 9000.0F - (this.b(var2) * 0.5F - var5.n)) {
                  this.cL[var4].e = 0.0F;
               }
            }

            if (var3.w != -1) {
               bn var6 = this.x.fQ[var3.w];
               if (!var6.B && var6.p != 0.0F) {
                  this.cL[var3.w].e = this.b(var3.w) + this.t(var3.w);
               }
            }

            this.b.a(this.x.du, 11, true);
            this.b(var3);
            this.a(var1, -1.0F, -1.0F, var2, null, 0);
         }
      }
   }

   public strictfp boolean a(bn var1) {
      if (var1.u > 0.0F) {
         if (var1.u > this.cB) {
            return false;
         }

         if (this.v) {
            return false;
         }
      }

      return var1.v == null || var1.v.b(this);
   }

   public strictfp void b(bn var1) {
      if (var1.u > 0.0F) {
         this.cB = this.cB - var1.u;
         if (this.cB < var1.u && this.x.cR) {
            this.v = true;
         }
      }

      if (var1.v != null) {
         var1.v.a(this);
      }
   }

   public static strictfp com.corrodinggames.rts.game.f a(
      com.corrodinggames.rts.game.units.am var0, int var1, bh var2, float var3, float var4, float var5, float var6
   ) {
      com.corrodinggames.rts.game.f var7 = com.corrodinggames.rts.game.f.a(var0, var3, var4, var5, var1);
      a(var7, var0, var1, var2, var3, var4, var5, var6);
      return var7;
   }

   public static strictfp void a(
      com.corrodinggames.rts.game.f var0, com.corrodinggames.rts.game.units.am var1, int var2, bh var3, float var4, float var5, float var6, float var7
   ) {
      com.corrodinggames.rts.gameFramework.l var8 = com.corrodinggames.rts.gameFramework.l.B();
      var0.az = var7;
      var0.aT = var7;
      if (var1 == null) {
         throw new RuntimeException("Source cannot be null");
      }

      var0.g = var3;
      var0.G = var3.aI;
      var0.aR = var3.aJ;
      var0.U = var3.b;
      var0.Y = var3.c;
      if (!var3.aN && var1 instanceof j) {
         j var9 = (j)var1;
         var0.U = var0.U * var9.y.f;
         var0.Y = var0.Y * var9.y.f;
      }

      var0.Z = var3.i;
      if (var3.l) {
         var0.aa = false;
         var0.ab = true;
      } else {
         var0.aa = !var3.k;
      }

      var0.ac = var3.n;
      if (var3.m) {
         var0.ad = true;
         var0.ae = false;
      }

      var0.D = var3.p;
      var0.aY = var3.q;
      var0.aZ = var3.r;
      if (var3.o < 0.5) {
         var0.C = true;
      } else {
         var0.H = var3.o;
      }

      var0.h = var3.v;
      var0.i = var3.u;
      var0.t = var3.w;
      if (var3.aM != 0.0F) {
         var0.t = var0.t + com.corrodinggames.rts.gameFramework.f.a(var1, (int)(-var3.aM * 100.0F), (int)(var3.aM * 100.0F), 1) / 100.0F;
      }

      if (var3.T && var2 != -1) {
         var0.au = var1;
         if (var1 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var15 = (com.corrodinggames.rts.game.units.y)var1;
            var0.av = var2;
            com.corrodinggames.rts.gameFramework.utility.ai var10 = var15.D(var2);
            var0.aw = var10.a;
            var0.ax = var10.b;
            var0.ay = var1.eq + var10.c;
         } else {
            var0.aw = var1.eo;
            var0.ax = var1.ep;
            var0.ay = var1.eq;
         }
      }

      var0.w = var3.D;
      var0.u = var3.E;
      var0.v = var3.F;
      var0.af = var3.aO;
      var0.ag = var3.aP;
      var0.ah = var3.aQ;
      var0.ai = var3.aR;
      var0.ak = var3.aS;
      var0.al = var3.aT;
      var0.am = var3.aU;
      var0.an = var3.aV;
      if (var3.aW > 0.0F) {
         var0.ao = true;
         var0.W = var3.aW;
         var0.X = var0.W;
      }

      var0.ar = var3.aE;
      if (var3.aG != 0.0F) {
         float var16 = var3.aH;
         int var18 = Color.a(var0.ar);
         int var11 = (int)(Color.b(var0.ar) * var16);
         int var12 = (int)(Color.c(var0.ar) * var16);
         int var13 = (int)(Color.d(var0.ar) * var16);
         int var14 = var1.bX.K();
         var11 = (int)(var11 + Color.b(var14) * var3.aG);
         var12 = (int)(var12 + Color.c(var14) * var3.aG);
         var13 = (int)(var13 + Color.d(var14) * var3.aG);
         var11 = com.corrodinggames.rts.gameFramework.f.b(var11, 0, 255);
         var12 = com.corrodinggames.rts.gameFramework.f.b(var12, 0, 255);
         var13 = com.corrodinggames.rts.gameFramework.f.b(var13, 0, 255);
         var0.ar = Color.a(var18, var11, var12, var13);
      }

      var0.P = var3.x;
      var0.R = var3.y;
      var0.S = !var3.A;
      var0.Q = var3.z;
      if (var3.B != null) {
         var0.P = 0;
         var0.R = 0;
      }

      var0.x = var3.aF;
      var0.m = var3.s;
      var0.A = var3.I;
      var0.M = var3.V;
      var0.B = var3.W;
      var0.aH = var3.ae;
      var0.aG = var3.aw;
      var0.aM = var3.af;
      if (var3.ai != null) {
         var3.ai.a(var0.eo, var0.ep, var0.eq, var0.az, var0);
      }

      if (var3.ao != -1) {
         boolean var17 = false;
         com.corrodinggames.rts.gameFramework.d.e var19 = var0.aP;
         if (var19 != null && var19.b == var0 && var19.d && var19 != null) {
            if (var19.V < 150.0F) {
               var19.V = 200.0F;
            }

            var17 = true;
         }

         if (!var17) {
            com.corrodinggames.rts.gameFramework.d.e var22 = var8.bR.a(var0, var3.ao, var3.ap);
            if (var22 != null) {
               if (var3.aq) {
                  var22.c = true;
               }

               if (var3.L) {
                  var0.aP = var22;
               }
            }
         }
      }

      var0.aQ = var3.ar;
      if (var3.as != -1.0F) {
         var0.aI = var3.as;
      }

      if (var3.at != -1.0F) {
         var0.aJ = var3.at;
      }

      var0.aL = -1.0F;
      if (var3.au != -1.0F) {
         var0.r = var3.au;
      }

      var0.s = var3.av;
      if (var3.aZ != null) {
      }

      var0.aE = var3.bd;
      var0.em = var1.em;
      if (var0.em < 4 && var6 >= -1.0F) {
         var0.em = 4;
      }

      if (var3.U) {
         var0.em = 1;
      }
   }

   public strictfp com.corrodinggames.rts.game.f a(com.corrodinggames.rts.game.units.am var1, float var2, float var3, int var4, bh var5, int var6) {
      com.corrodinggames.rts.gameFramework.l var7 = com.corrodinggames.rts.gameFramework.l.B();
      bn var8 = this.x.fQ[var4];
      if (var8.aA != null) {
         this.b.a(var8.aA.b(), 6, true);
      }

      if (var8.aB > 0.0F) {
         this.b(var8.aB);
      }

      if (var8.aC != null) {
         PointF var9 = new PointF(var2, var3);
         var8.aC.a(this, var9, var1, var6 + 1, 0);
      }

      bh var16;
      if (var5 == null) {
         var16 = this.x.fR[var8.a(this)];
      } else {
         var16 = var5;
      }

      PointF var10 = this.K(var4);
      com.corrodinggames.rts.gameFramework.utility.ai var11 = this.D(var4);
      if (var8.aI > 0) {
         for (int var12 = 0; var12 < var8.aI; var12++) {
            if (this.B != null && this.B.size() > 0) {
               com.corrodinggames.rts.game.units.am var13 = (com.corrodinggames.rts.game.units.am)this.B.remove(this.B.size() - 1);
               com.corrodinggames.rts.game.units.ap var14 = this.cL[var4];
               com.corrodinggames.rts.gameFramework.utility.y.a(var13, this);
               var13.eo = var11.a;
               var13.ep = var11.b;
               var13.cg = var14.a;
               if (var13 instanceof com.corrodinggames.rts.game.units.y) {
                  com.corrodinggames.rts.game.units.y var15 = (com.corrodinggames.rts.game.units.y)var13;
                  var15.az();
                  if (var1 != null) {
                     var15.n(var1);
                  } else {
                     var15.e(var2, var3);
                  }
               }
            }
         }
      }

      com.corrodinggames.rts.game.f var17 = null;
      if (var16.L && var5 == null) {
         if (this.G == null) {
            this.G = new com.corrodinggames.rts.game.f[31];
         }

         if (this.G[var4] != null && !this.G[var4].ej) {
            var17 = this.G[var4];
            var17.a(this, var11.a, var11.b, this.eq + var11.c);
            if (!var16.N && var17.ap != null) {
               var17.ap.clear();
            }
         }
      }

      this.bC = (int)(this.bC + 1L + this.eh);
      float var18 = this.cL[var4].a;
      boolean var19 = false;
      if (var17 == null) {
         var17 = com.corrodinggames.rts.game.f.a(this, var11.a, var11.b, this.eq + var11.c, var4);
         if (var16.L && var5 == null) {
            this.G[var4] = var17;
         }
      } else {
         var17.g = var16;
         var19 = true;
      }

      a(var17, this, var4, var16, var11.a, var11.b, this.eq + var11.c, var18);
      var16.a(this, var17, var1, var2, var3, this.m());
      if (!var19 && var16.R == 0.0F && var16.S == 0.0F) {
         var17.K = var10.a;
         var17.L = var10.b;
      }

      if (var8.G != null) {
         var7.bR.a(var11.a, var11.b, this.eq + var11.c, var8.G);
      }

      if (var8.E != null) {
         var8.E.a(var11.a, var11.b, this.eq + var11.c, this.cL[var4].a, this);
      }

      if (var8.D != null) {
         float var20 = 1.0F + com.corrodinggames.rts.gameFramework.f.c(-0.07F, 0.07F);
         var8.D.a(var11.a, var11.b, var20);
      }

      if (this.x.eg) {
         this.R = null;
      }

      if (var8.ay) {
         this.cL[var4].j = null;
      }

      if (this.x.bj && !this.bV) {
         this.bv();
      }

      if (this.x.bl && !this.bV) {
         this.a();
         this.bV = true;
      }

      return var17;
   }

   @Override
   public strictfp float m() {
      return this.y.i;
   }

   @Override
   public strictfp int y() {
      return this.y.o != -1 ? this.y.o : super.y();
   }

   @Override
   public strictfp int u(com.corrodinggames.rts.game.units.am var1) {
      int var2 = var1.r().a(this);
      if (this.x.aX != -1) {
         if (this.x.aY) {
            int var3 = (int)(this.x.aX + this.cj);
            if (var1 != null) {
               var3 = (int)(var3 + var1.cj);
            }

            return var3 + var2;
         } else {
            return this.x.aX + var2;
         }
      } else {
         return this.y() + var2;
      }
   }

   @Override
   public strictfp int v(com.corrodinggames.rts.game.units.am var1) {
      int var2 = var1.r().a(this);
      if (this.x.aZ != -1) {
         if (this.x.ba) {
            int var3 = (int)(this.x.aZ + this.cj);
            if (var1 != null) {
               var3 = (int)(var3 + var1.cj);
            }

            return var3 + var2;
         } else {
            return this.x.aZ + var2;
         }
      } else {
         return this.y() + var2;
      }
   }

   @Override
   public strictfp boolean w(com.corrodinggames.rts.game.units.am var1) {
      return this.x.ba;
   }

   @Override
   public strictfp boolean x(com.corrodinggames.rts.game.units.am var1) {
      return this.x.aY;
   }

   @Override
   public strictfp float cx() {
      return this.y.r;
   }

   @Override
   public strictfp float c(com.corrodinggames.rts.game.units.am var1) {
      return this.x.bb;
   }

   @Override
   public strictfp float z(com.corrodinggames.rts.game.units.am var1) {
      float var2 = this.x.bc;
      boolean var3 = var1.g() > 0.0F;
      if (var3) {
         var2 = var1.g() * this.x.bd;
      }

      return var2;
   }

   @Override
   public strictfp float f(com.corrodinggames.rts.game.units.am var1) {
      return this.x.be;
   }

   @Override
   public strictfp float b(com.corrodinggames.rts.game.units.am var1) {
      return this.x.bf;
   }

   @Override
   public strictfp float z() {
      return this.y.j * this.j;
   }

   @Override
   public strictfp float aZ() {
      return this.x.ej;
   }

   @Override
   public strictfp float ba() {
      return this.x.ek;
   }

   @Override
   public strictfp float A() {
      return this.y.k;
   }

   @Override
   public strictfp float c(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.U != null ? var2.U : this.x.eb;
   }

   @Override
   public strictfp float x(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.Q;
   }

   @Override
   public strictfp float w(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.V;
   }

   @Override
   public strictfp float y(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.W;
   }

   @Override
   public strictfp float B() {
      return this.x.eo;
   }

   @Override
   public strictfp float cD() {
      return this.x.bH * this.c;
   }

   @Override
   public strictfp float p(int var1) {
      return this.x.bI;
   }

   @Override
   public strictfp float d(boolean var1) {
      if (!this.x.dB) {
         return 0.0F;
      } else if (var1 && this.x.dD) {
         return this.cL[this.x.dG].a + 90.0F;
      } else {
         return this.x.dC ? this.cL[this.x.dG].a + 90.0F : super.d(var1);
      }
   }

   @Override
   public strictfp PointF cY() {
      PointF var1 = H;
      l var2 = this.x;
      if (var2.dC && this.cL[var2.dG].e != 0.0F) {
         bn var3 = var2.dF;
         if (var3.p != 0.0F) {
            var1.a(this.G(var2.dG));
            var1.b(-this.eo, -this.ep);
            return var1;
         }
      }

      var1.a = 0.0F;
      var1.b = 0.0F;
      return var1;
   }

   @Override
   public strictfp PointF aP() {
      l var1 = this.x;
      PointF var2 = this.cY();
      I.a = var2.a + var1.cJ;
      I.b = var2.b + var1.cK;
      return I;
   }

   @Override
   public strictfp boolean c(float var1) {
      l var2 = this.x;
      boolean var3 = this.bV;
      if (this.dT != null && !var3) {
         com.corrodinggames.rts.game.units.custom.b.h.a(this, var1, false, false);
      }

      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.m.y var5 = var4.bO;
      Paint var6 = this.aN();
      float var7 = this.cD();
      PointF var8 = this.cY();
      this.aQ();
      com.corrodinggames.rts.gameFramework.utility.m var9 = var2.i;
      int var10 = var9.a;
      if (var10 > 0) {
         Object[] var11 = var2.i.a();

         for (int var12 = var10 - 1; var12 >= 0; var12--) {
            com.corrodinggames.rts.game.units.custom.b.a var13 = (com.corrodinggames.rts.game.units.custom.b.a)var11[var12];
            var13.d(this, var1);
         }
      }

      if (this.ew) {
         float var18 = this.eo + var8.a - var4.cw;
         float var25 = this.ep + var8.b - var4.cx - this.eq;
         if (var7 != 1.0F) {
            var5.k();
            var5.a(var7, var7, var18, var25);
         }

         var5.a(this.M, var18, var25, this.d(false) - 90.0F, var6);
         if (var7 != 1.0F) {
            var5.l();
         }
      } else {
         RectF var19 = this.cF();
         float var26 = var8.a;
         float var36 = var8.b - this.eq;
         var19.a += var26;
         var19.b += var36;
         var19.c += var26;
         var19.d += var36;
         Rect var14 = this.a_(false);
         float var15 = (var19.a + var19.c) * 0.5F;
         float var16 = (var19.b + var19.d) * 0.5F;
         var5.k();
         if (var7 != 1.0F) {
            var5.a(var7, var7, var15, var16);
         }

         var5.a(this.d(false), var15, var16);
         var5.a(this.M, var14, var19, var6);
         var5.l();
      }

      if (var10 > 0) {
         Object[] var20 = var2.i.a();

         for (int var27 = var10 - 1; var27 >= 0; var27--) {
            com.corrodinggames.rts.game.units.custom.b.a var37 = (com.corrodinggames.rts.game.units.custom.b.a)var20[var27];
            var37.e(this, var1);
         }
      }

      com.corrodinggames.rts.gameFramework.utility.y.a(this);
      if (this.dT != null && !var3 && var2.ay) {
         com.corrodinggames.rts.game.units.custom.b.h.a(this, var1, true, false);
      }

      if (this.ak() && var2.fV != null && !var3) {
         float var21 = this.cL[var2.fV.e].f / this.e(var2.fV.e);
         if (var21 != 0.0F) {
            boolean var28 = true;
            boolean var38 = this.Y();
            if (var38 && var2.bW) {
               var28 = false;
            } else if (!var38 && var2.bS) {
               var28 = false;
            }

            if (var28 && var2.fQ[var2.fV.e].aF == null) {
               com.corrodinggames.rts.gameFramework.utility.ai var43 = this.bn();
               var4.bO.k();
               var4.bO.b(var43.a - var4.cw, var43.b - var43.c - var4.cx - this.eq);
               var4.bO.a(var21, var21);
               if (var38) {
                  var4.bO.a(com.corrodinggames.rts.game.units.e.b.f, 0.0F, 0.0F, null);
               } else {
                  var4.bO.a(com.corrodinggames.rts.game.units.e.b.e, 0.0F, 0.0F, null);
               }

               var4.bO.l();
            }
         }
      }

      if (var2.fP && !var3) {
         int var22 = this.bl();

         for (int var29 = 0; var29 < var22; var29++) {
            float var39 = this.cL[var29].f / this.e(var29);
            bn var44 = var2.fQ[var29];
            if (var44 != null && var39 != 0.0F && var44.aF != null) {
               com.corrodinggames.rts.gameFramework.utility.y.a(this, var44.aF, var39, var29);
            }
         }
      }

      if (!var3 && this.cx > 0.0F && this.cz == 0.0F) {
         com.corrodinggames.rts.gameFramework.m.e var23 = this.T();
         if (var23 != null) {
            float var30 = 0.0F;
            if (!var2.cU) {
               var30 += 0.09F;
               var30 += this.cx / this.cA * 0.4F;
               var30 += com.corrodinggames.rts.gameFramework.f.b(this.cy, 50.0F) / 50.0F * 0.5F;
            } else {
               var30 += com.corrodinggames.rts.gameFramework.f.b(this.cy, 50.0F) / 50.0F * 0.5F;
               float var40 = this.cy;
               if (var40 > 5.0F) {
                  var40 = 5.0F;
               }

               var30 += var40 / 5.0F * 0.2F;
            }

            if (var30 > 0.0F) {
               if (var30 > 1.0F) {
                  var30 = 1.0F;
               }

               if (this.J == null) {
                  this.J = com.corrodinggames.rts.gameFramework.utility.y.a();
               }

               Paint var41 = this.J;
               var41.a((int)(var30 * 255.0F), 255, 255, 255);
               float var45 = this.eo - var4.cw;
               float var46 = this.ep - var4.cx - this.eq;
               float var47;
               if (!var2.av) {
                  float var17 = 87.0F;
                  var47 = var2.df * 2 / var17 * 1.25F;
               } else {
                  float var48 = var23.p;
                  var47 = var2.df * 2 / var48 * 1.25F;
               }

               var4.bO.k();
               var4.bO.a(var47, var47, var45, var46);
               var4.bO.a(var23, var45, var46, this.d(false) - 90.0F, var41);
               var4.bO.l();
            }
         }
      }

      if (var10 > 0) {
         Object[] var24 = var2.i.a();

         for (int var35 = var10 - 1; var35 >= 0; var35--) {
            com.corrodinggames.rts.game.units.custom.b.a var42 = (com.corrodinggames.rts.game.units.custom.b.a)var24[var35];
            var42.c(this, var1);
         }
      }

      return true;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e T() {
      return this.x.au;
   }

   @Override
   public strictfp float C() {
      return this.x.dN;
   }

   @Override
   public strictfp float D() {
      return this.x.dO;
   }

   @Override
   public strictfp boolean bi() {
      return this.x.dX;
   }

   @Override
   public strictfp boolean bj() {
      return this.x.dY;
   }

   @Override
   public strictfp boolean l() {
      return this.x.ep;
   }

   @Override
   public strictfp boolean ag() {
      return this.x.er.read(this);
   }

   @Override
   public strictfp boolean af() {
      return this.x.eq.read(this);
   }

   @Override
   public strictfp boolean ae() {
      return this.x.es.read(this);
   }

   @Override
   public strictfp boolean ah() {
      return this.x.et == null ? true : this.x.et.read(this);
   }

   @Override
   public strictfp boolean k(com.corrodinggames.rts.game.units.am var1) {
      l var2 = this.x;
      if (var2.eu) {
         if (var2.ev != null && !com.corrodinggames.rts.game.units.custom.g.a(var2.ev, var1.de())) {
            return false;
         }

         if (var2.ew != null && com.corrodinggames.rts.game.units.custom.g.a(var2.ew, var1.de())) {
            return false;
         }

         if (var2.ex) {
            boolean var3 = false;

            for (int var4 = 0; var4 < var2.fQ.length; var4++) {
               bn var5 = var2.fQ[var4];
               if ((var5.P == null || !com.corrodinggames.rts.game.units.custom.g.a(var5.P, var1.de()))
                  && (var5.O == null || com.corrodinggames.rts.game.units.custom.g.a(var5.O, var1.de()))) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               return false;
            }
         }
      }

      if (var1.i()) {
         return this.af();
      } else if (var1.Q()) {
         return this.ae();
      } else {
         return !this.ah() && !var1.cH() ? false : this.ag();
      }
   }

   @Override
   public strictfp boolean E() {
      return this.x.ey;
   }

   @Override
   public strictfp float g(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.X;
   }

   @Override
   public strictfp float z(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.ab;
   }

   @Override
   public strictfp float A(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.ah;
   }

   @Override
   public strictfp float B(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.j;
   }

   @Override
   public strictfp float C(int var1) {
      bn var2 = this.x.fQ[var1];
      float var3;
      if (var2.w != -1) {
         var3 = this.cL[var2.w].a;
      } else {
         var3 = this.cg;
      }

      if (this.ci && this.bc() > 0.95) {
         var3 += var2.k;
      } else {
         var3 += var2.j;
      }

      return var2.ar != 0.0F ? 999.0F : var3;
   }

   @Override
   public strictfp boolean bm() {
      return this.x.dL;
   }

   @Override
   public strictfp float q(int var1) {
      bn var2 = this.x.fQ[var1];
      if (!var2.B) {
         return 0.0F;
      }

      bh var3 = this.x.fR[var2.a(this)];
      float var4 = 0.0F;
      if (!var3.s) {
         var4 += var3.b;
      }

      var4 += var3.c;
      if (!var3.aN) {
         var4 *= this.y.f;
      }

      return var4;
   }

   @Override
   public strictfp float b(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.m * this.y.e;
   }

   @Override
   public strictfp float e(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.n;
   }

   @Override
   public strictfp float f(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.o;
   }

   @Override
   public strictfp boolean s(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.s;
   }

   @Override
   public strictfp float t(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.t != 0.0F && var2.n != 0.0F ? -(var2.t * (this.cL[var1].f / var2.n)) : 0.0F;
   }

   @Override
   public strictfp boolean r(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.B;
   }

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.am var1, int var2) {
      bn var3 = this.x.fQ[var2];
      if (var3.F != null) {
         PointF var4 = this.E(var2);
         var3.F.a(var4.a, var4.b, this.eq, this.cL[var2].a, this);
      }
   }

   @Override
   public strictfp boolean u(int var1) {
      bn var2 = this.x.fQ[var1];
      return !this.a(var2) ? false : super.u(var1);
   }

   @Override
   public strictfp int s(com.corrodinggames.rts.game.units.am var1) {
      return this.x.eB;
   }

   @Override
   public strictfp boolean bO() {
      return this.x.eD;
   }

   @Override
   public strictfp boolean bP() {
      return this.x.eE;
   }

   @Override
   public strictfp float bN() {
      return this.y.b;
   }

   @Override
   public strictfp boolean cG() {
      return this.x.aq;
   }

   @Override
   public strictfp Rect a_(boolean var1) {
      if (var1 && !this.x.aq) {
         return super.a_(var1);
      }

      if (this.bV) {
         return super.a_(var1);
      }

      l var2 = this.x;
      int var3 = this.a;
      int var4 = 0;
      m var5 = var2.dI;
      if (this.b.a != null && this.b.a.k != null) {
         var5 = this.b.a.k;
      }

      if (var5 != null) {
         float var6 = var5.b;
         float var7;
         if (var6 < 0.0F) {
            var6 = -var6;
            var7 = -this.cg;
            if (var5.a) {
               var7 = -this.cL[var2.dG].a;
            }
         } else {
            var7 = this.cg;
            if (var5.a) {
               var7 = this.cL[var2.dG].a;
            }
         }

         int var8 = (int)((var7 - var5.e - var6 * 0.5F) / var6);
         int var9 = (int)(360.0F / var6);
         var8 %= var9;
         if (var8 < 0) {
            var8 += var9;
         }

         if (var5.c > 0) {
            var3 += var8 * var5.c;
         }

         if (var5.d > 0) {
            var4 += var8 * var5.d;
         }
      }

      if (var3 >= var2.V) {
         var4 += var3 / var2.V;
         var3 %= var2.V;
      }

      return super.a(var1, var3, var4);
   }

   @Override
   public strictfp RectF cF() {
      RectF var1 = super.cF();
      if (this.x.ak) {
         var1.a(this.x.ah, this.x.ai - this.x.aj);
      }

      return var1;
   }

   @Override
   public strictfp int bl() {
      return this.x == null ? 1 : this.x.fQ.length;
   }

   @Override
   public strictfp int v(int var1) {
      return this.x.fQ[var1].x;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.utility.ai F(int var1) {
      return this.a(var1, false);
   }

   @Override
   public strictfp PointF G(int var1) {
      com.corrodinggames.rts.gameFramework.utility.ai var2 = this.a(var1, false);
      K.a = var2.a;
      K.b = var2.b;
      return K;
   }

   public strictfp com.corrodinggames.rts.gameFramework.utility.ai a(int var1, boolean var2) {
      bn var3 = this.x.fQ[var1];
      float var4;
      float var5;
      float var6;
      float var7;
      if (var3.w == -1) {
         var4 = this.eo;
         var5 = this.ep;
         var6 = 0.0F;
         var7 = this.cg;
      } else {
         if (var2) {
            throw new RuntimeException("Turret can not be attached to turret that is not attached to the body");
         }

         com.corrodinggames.rts.gameFramework.utility.ai var8 = this.a(var3.w, true);
         var4 = var8.a;
         var5 = var8.b;
         var6 = var8.c;
         var7 = this.cL[var3.w].a;
      }

      if (this.cL[var1].e > 0.0F && var3.p != 0.0F) {
         float var14 = 0.0F;
         float var9 = this.b(var1) + this.t(var1) - this.cL[var1].e;
         if (var9 < var3.q) {
            var14 = var9 / var3.q * var3.p;
         } else if (var9 < var3.q + var3.r) {
            var14 = var3.p - (var9 - var3.q) / var3.r * var3.p;
         }

         if (var14 != 0.0F) {
            var4 += com.corrodinggames.rts.gameFramework.f.k(this.cL[var1].a) * var14;
            var5 += com.corrodinggames.rts.gameFramework.f.j(this.cL[var1].a) * var14;
         }
      }

      float var15 = var3.f;
      float var16 = var3.g;
      float var10 = var3.h;
      if (var15 != 0.0F || var16 != 0.0F) {
         float var11 = com.corrodinggames.rts.gameFramework.f.j(var7);
         float var12 = com.corrodinggames.rts.gameFramework.f.k(var7);
         var4 += var12 * var16 - var11 * var15;
         var5 += (var11 * var16 + var12 * var15) * var3.i;
      }

      var6 += var10;
      dK.a = var4;
      dK.b = var5;
      dK.c = var6;
      return dK;
   }

   @Override
   public strictfp ArrayList N() {
      return this.z != null ? this.z.a(this.V()) : this.x.a(this.V());
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.s a(com.corrodinggames.rts.game.units.a.c var1) {
      l var2;
      if (this.z != null) {
         var2 = this.z;
      } else {
         var2 = this.x;
      }

      return var2.a(var1);
   }

   @Override
   public strictfp int V() {
      return this.x.cl;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.s e(com.corrodinggames.rts.game.units.as var1) {
      return this.dL.b(var1);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1, boolean var2, PointF var3, com.corrodinggames.rts.game.units.am var4) {
      if (var1 == com.corrodinggames.rts.game.units.e.i.i) {
         if (!var2) {
            this.L();
         } else {
            this.M();
         }
      } else if (var1 == com.corrodinggames.rts.game.units.e.i.j) {
         if (!var2) {
            this.M();
         }
      } else {
         if (!var2) {
            if (var3 != null && !this.a(var1, var3.a, var3.b)) {
               return;
            }

            if (var1 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
               com.corrodinggames.rts.game.units.custom.a.g var5 = (com.corrodinggames.rts.game.units.custom.a.g)var1;
               if (var5.a.ax != null) {
                  com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
                  if (this.bX == var6.bs && !var6.I()) {
                     var5.a.ax.a();
                  }
               }

               if (var5.a.at != null) {
                  var5.a.at.a(this.eo, this.ep, this.eq, this.cg, this);
               }
            }
         }

         if (var2 && var1 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
            com.corrodinggames.rts.game.units.custom.a.g var7 = (com.corrodinggames.rts.game.units.custom.a.g)var1;
            if (!var7.a.M) {
               return;
            }
         }

         com.corrodinggames.rts.game.units.d.j var8 = this.dL.a(var1, var2, var3, var4);
         if (!var2) {
            if (var8 != null) {
               h var9 = var1.P();
               this.a(com.corrodinggames.rts.game.units.custom.af.f, null, var9, null);
            }
         } else if (var8 != null) {
            this.a(com.corrodinggames.rts.game.units.custom.af.g, null, var1.P(), null);
         }
      }
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1, boolean var2) {
      this.a(var1, var2, null, null);
   }

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.a.s var1, boolean var2) {
      this.dL.a(var1, var2);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1) {
      this.dL.a(var1);
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.game.units.a.s var1, float var2, float var3) {
      if (var1 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
         com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
         com.corrodinggames.rts.game.units.custom.a.g var5 = (com.corrodinggames.rts.game.units.custom.a.g)var1;
         if (var5.a.ag != null && var5.a.ah == null) {
            if (var5.a.ag >= this.x.fQ.length) {
               this.a("checkTargetedActionOrder: " + var5.a.ag + " larger than max turret size");
               return true;
            }

            bn var6 = this.x.fQ[var5.a.ag];
            boolean var7 = true;
            if (!this.a(var6, var5.a.ag, var2, var3, var7)) {
               return false;
            }

            if (var5.a.al != null && com.corrodinggames.rts.gameFramework.utility.y.a(var2, var3, var5.a.al)) {
               if (this.bX == var4.bs) {
                  var4.bS.b("Invalid map location (Must be passable by " + var5.a.al.name() + ")");
               }

               return false;
            }
         }
      }

      return true;
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1, boolean var2, float var3, float var4) {
      if (var1 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
         com.corrodinggames.rts.game.units.a.s var5 = this.a(var1.N());
         if (var5 != null) {
            com.corrodinggames.rts.game.units.custom.a.g var6 = (com.corrodinggames.rts.game.units.custom.a.g)var5;
            Integer var7 = var6.a.ag;
            if (var7 != null && var6.a.ah == null && var7 < this.x.fQ.length) {
               bn var8 = this.x.fQ[var7];
               if (var8.ag > 0.0F) {
                  com.corrodinggames.rts.gameFramework.utility.y.b(this, var8.ag, true);
               }

               com.corrodinggames.rts.gameFramework.utility.y.a(this, var8.ad, true, true);
            }

            if (var2 && var6.a.am != null) {
               var6.a.am.a(this, var3, var4);
            }
         }
      }

      super.a(var1, var2, var3, var4);
   }

   public strictfp boolean a(com.corrodinggames.rts.game.units.a.s var1, PointF var2, com.corrodinggames.rts.game.units.am var3, int var4, int var5) {
      PointF var6 = null;
      com.corrodinggames.rts.game.units.am var7 = null;
      int var8 = 0;
      if (var4 > 0) {
         var6 = dM;
         var7 = dN;
         var8 = dO;
      }

      dM = var2;
      dN = var3;
      dO = var5;
      boolean var9 = this.a(var1, var2, var3, var4);
      dM = var6;
      dN = var7;
      dO = var8;
      return var9;
   }

   public strictfp boolean a(com.corrodinggames.rts.game.units.a.s var1, PointF var2, com.corrodinggames.rts.game.units.am var3, int var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      if (var4 > 10) {
         return false;
      }

      var1.a(this, var3);
      if (var1 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
         com.corrodinggames.rts.game.units.custom.a.g var6 = (com.corrodinggames.rts.game.units.custom.a.g)var1;
         com.corrodinggames.rts.game.units.custom.a.d var7 = var6.a;
         if (var7.t != null && !var7.t.read(this)) {
            return true;
         }

         boolean var8 = false;
         if (var7.ad != null) {
            this.cB = this.cB + var6.a.ad;
            var8 = true;
         }

         if (var7.ae != null) {
            var7.ae.h(this);
            var8 = true;
         }

         if (var7.af != null) {
            var7.af.a(this, this.bX.E(), true);
            var8 = true;
         }

         if (var7.aH != null) {
            if (var7.aH.read(this)) {
               this.bA = var5.by;
            }

            var8 = true;
         }

         if (var7.ag != null) {
            PointF var9 = var2;

            for (int var10 = 0; var10 < var7.ak; var10++) {
               if (var7.ah != null) {
                  var9 = new PointF();
                  if (var7.ai == null) {
                     var9.a(this.eo, this.ep);
                  } else {
                     com.corrodinggames.rts.game.units.am var11 = var7.ai.readUnit(this);
                     if (var11 != null) {
                        var9.a(var11.eo, var11.ep);
                     } else {
                        var9.a(this.eo, this.ep);
                     }
                  }

                  float var21 = com.corrodinggames.rts.gameFramework.f.k(this.cg);
                  float var12 = com.corrodinggames.rts.gameFramework.f.j(this.cg);
                  float var13 = var7.ah.a;
                  float var14 = var7.ah.b;
                  float var15 = var21 * var14 - var12 * var13;
                  float var16 = var12 * var14 + var21 * var13;
                  var9.b(var15, var16);
               }

               if (var9 == null) {
                  com.corrodinggames.rts.gameFramework.j.ad.g("completeQueueItem:" + var6.N() + " for fireTurretXAtGround needs points but it is missing");
               } else {
                  this.a(null, var9.a, var9.b, var6.a.ag, var6.a.aj, var4);
               }
            }

            var8 = true;
         }

         if (var7.as != null) {
            var7.as.a(this.eo, this.ep, this.eq, this.cg, this);
            var8 = true;
         }

         if (var7.au != null) {
            var7.au.a(this.eo, this.ep, 1.0F);
            var8 = true;
         }

         if (var7.av != null && !var5.I()) {
            var7.av.a();
            var8 = true;
         }

         if (var7.aw != null) {
            if (this.bX == var5.bs && !var5.I()) {
               var7.aw.a();
            }

            var8 = true;
         }

         if (var7.ac.a > 0) {
            Object[] var17 = var7.ac.a();

            for (int var19 = 0; var19 < var7.ac.a; var19++) {
               com.corrodinggames.rts.game.units.custom.a.a var22 = (com.corrodinggames.rts.game.units.custom.a.a)var17[var19];
               if (var22.a(this, var1, var2, var3, var4)) {
                  var8 = true;
               }
            }
         }

         PointF var18 = var2;
         com.corrodinggames.rts.game.units.am var20 = var3;
         if ((var7.ap != null || var6.a.aq != null) && var7.an != null) {
            var20 = var7.an.readUnit(this);
            var18 = new PointF();
            if (var20 != null) {
               var18.a = var20.eo;
               var18.b = var20.ep;
            } else {
               var18.a = this.eo;
               var18.b = this.ep;
            }
         }

         if (var7.ap != null) {
            if (var7.ao == null || var7.ao.read(this)) {
               int var23 = 1;
               if (var7.ar != null) {
                  var23 = (int)var7.ar.readNumber(this);
                  if (var23 > 10000) {
                     var23 = 10000;
                  }
               }

               for (int var25 = 0; var25 < var23; var25++) {
                  var6.a.ap.a(this, var18, var20, var4 + 1, var25);
               }
            }

            var8 = true;
         }

         if (var6.a.aq != null) {
            if (var7.ao == null || var7.ao.read(this)) {
               var6.a.aq.a(this, var18, var20);
            }

            var8 = true;
         }

         com.corrodinggames.rts.game.units.as var24 = null;
         if (var7.H != null) {
            var24 = var7.H.c();
         }

         if (var24 != null) {
            if (com.corrodinggames.rts.gameFramework.l.aw) {
               String var26 = this.c() + ": converting unit: " + var1.O();
               com.corrodinggames.rts.gameFramework.l.b(var26);
            }

            if (!(var24 instanceof l)) {
               com.corrodinggames.rts.game.units.am var27 = var24.a();
               var27.eo = this.eo;
               var27.ep = this.ep;
               if (!var27.bI()) {
                  var27.cg = this.cg;
               }

               var27.f(this.bX);
               var27.B(null);
               float var29 = this.cv;
               float var30 = var27.cv;
               if (var29 == 0.0F) {
                  var27.o(var27.cv);
               } else {
                  var27.o(this.cu / var29 * var30);
               }

               if (this.cG) {
                  com.corrodinggames.rts.gameFramework.l.B().bS.k(var27);
               }

               com.corrodinggames.rts.game.n.c(var27);
               this.ci();
            } else {
               h var28 = null;
               if (var7.Q) {
                  var28 = this.de();
               }

               com.corrodinggames.rts.game.n.b(this);
               this.z = null;
               this.a((l)var24, false, false, var7.R);
               if (var28 != null) {
                  this.a(var28, true);
               }

               this.S();
               this.dL.e();
               this.bB = com.corrodinggames.rts.gameFramework.l.B().by;
               com.corrodinggames.rts.game.n.c(this);
            }

            var8 = true;
            if (!var6.B().c()) {
               this.W();
            }
         }

         if (!var8 && var7.n) {
            com.corrodinggames.rts.gameFramework.l.e("completeQueueItem:" + var6.N() + " had no effect (but should have)");
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.d.j var1) {
      com.corrodinggames.rts.game.units.a.s var2 = this.a(var1.j);
      if (var2 != null && var2 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
         com.corrodinggames.rts.game.units.custom.a.g var3 = (com.corrodinggames.rts.game.units.custom.a.g)var2;
         com.corrodinggames.rts.game.units.custom.a.d var4 = var3.a;
         if (var4.ab != null) {
            ec.a = this.eo;
            ec.b = this.ep;
            PointF var5 = ec;
            Object var6 = null;
            var4.ab.a(this, var5, (com.corrodinggames.rts.game.units.am)var6, 0, 0);
         }
      }
   }

   @Override
   public strictfp boolean c(com.corrodinggames.rts.game.units.d.j var1) {
      return true;
   }

   public strictfp void i(boolean var1) {
      this.dL.a(var1);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.d.j var1) {
      com.corrodinggames.rts.game.units.a.s var2 = this.a(var1.j);
      if (var2 != null) {
         boolean var3 = this.a(var2, var1.h, var1.i, 0, 0);
         if (var3) {
            return;
         }
      }

      float var6 = 0.0F;
      if (this.x.aH && this.x.dk != null) {
         var6 = this.cg + this.x.dk;
         var6 += 90.0F;
      }

      float var4;
      if (this.x.dn != null) {
         var4 = this.x.dn;
      } else if (this.dL.b != null) {
         var4 = this.cj * 3.0F;
      } else {
         var4 = this.cj * 2.0F;
      }

      com.corrodinggames.rts.game.units.am var5 = this.dL.a(var1, var4, this.r, var6);
      if (var5 != null) {
         this.F(var5);
         com.corrodinggames.rts.game.n.c(var5);
         this.a(com.corrodinggames.rts.game.units.custom.af.e, var5);
      }
   }

   public strictfp void E(com.corrodinggames.rts.game.units.am var1) {
      float var2 = 0.0F;
      if (this.x.aH && this.x.dk != null) {
         var2 = this.cg + this.x.dk;
         var2 += 90.0F;
      }

      var1.cg = 90.0F + var2;
      float var3 = 70.0F;
      if (this.x.dn != null) {
         var3 = this.x.dn;
      }

      this.dL.a(var1, var3, this.r);
   }

   public strictfp void F(com.corrodinggames.rts.game.units.am var1) {
      var1.eo = this.eo + this.x.di;
      var1.ep = this.ep + this.x.dj;
      if (!this.x.aH) {
         float var2 = 180.0F;
         if (this.x.dk != null) {
            var2 = this.x.dk;
         }

         float var3 = 70.0F;
         if (this.x.dn != null) {
            var3 = this.x.dn;
         }

         float var4 = 7.0F;
         boolean var5 = com.corrodinggames.rts.game.units.e.i.a(this, var1, this.r, var4, var2, var3, this.x.di, this.x.dj);
         if (!this.x.dm) {
            var1.eq = this.eq;
         }

         var1.eq = var1.eq + this.x.dl;
         if (var1 instanceof j) {
            ((j)var1).dF();
         }

         if ((this.i() || !var5 || this.x.eU.read(this)) && this.cr()) {
            this.C(var1);
         }
      }

      this.r = !this.r;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.d.b by() {
      com.corrodinggames.rts.gameFramework.utility.m var1 = this.dL.g();
      int var2 = var1.size();
      if (var2 == 0) {
         return com.corrodinggames.rts.game.units.custom.d.b.a;
      }

      com.corrodinggames.rts.game.units.custom.d.b var3 = new com.corrodinggames.rts.game.units.custom.d.b();
      Object[] var4 = var1.a();

      for (int var5 = 0; var5 < var2; var5++) {
         com.corrodinggames.rts.game.units.d.j var6 = (com.corrodinggames.rts.game.units.d.j)var4[var5];
         com.corrodinggames.rts.game.units.a.s var7 = this.a(var6.j);
         if (var7 != null && var7 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
            com.corrodinggames.rts.game.units.custom.a.g var8 = (com.corrodinggames.rts.game.units.custom.a.g)var7;
            if (var8.a.ad != null) {
               var3.c = var3.c + var8.a.ad;
            }

            if (var8.a.ae != null) {
               com.corrodinggames.rts.game.units.custom.d.b var9 = var8.a.ae;
               if (!var9.c()) {
                  var3 = com.corrodinggames.rts.game.units.custom.d.b.a(var3, var9);
               }
            }

            if (var8.a.af != null) {
               com.corrodinggames.rts.game.units.custom.d.b var10 = var8.a.af;
               if (!var10.c()) {
                  var3 = com.corrodinggames.rts.game.units.custom.d.b.a(var3, var10);
               }
            }
         }
      }

      return var3;
   }

   @Override
   public strictfp boolean dA() {
      return this.x.eM > 0 ? this.dI() > this.x.eM : false;
   }

   @Override
   public strictfp int h(com.corrodinggames.rts.game.units.as var1) {
      return this.dL.a(var1);
   }

   @Override
   public strictfp int f(boolean var1) {
      return this.dL.a(com.corrodinggames.rts.game.units.a.s.i, var1, true);
   }

   @Override
   public strictfp int a(com.corrodinggames.rts.game.units.a.c var1, boolean var2) {
      return this.dL.a(var1, var2);
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.d.j dw() {
      return this.dL.b();
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.d.b bD() {
      return this.dL.c();
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.utility.m dx() {
      return this.dL.c;
   }

   @Override
   public strictfp void dz() {
      this.dL.e = 1.0F;
   }

   @Override
   public strictfp boolean dy() {
      return this.dL.a();
   }

   @Override
   public strictfp int a(g var1) {
      return this.dL.a(var1);
   }

   @Override
   public strictfp void a(PointF var1) {
      if (this.x.dc) {
         this.dL.b = var1;
      }
   }

   @Override
   public strictfp float x() {
      return !this.x.t ? -1.0F : super.x();
   }

   @Override
   public strictfp boolean bU() {
      return this.x.u;
   }

   @Override
   public strictfp float bV() {
      return this.bT() && !this.dL.a() && this.x.z ? this.dL.e : super.bV();
   }

   @Override
   public strictfp float bW() {
      if (this.y.d > 0.0F && this.cB < this.y.d && this.x.v) {
         return this.cB / this.y.d;
      }

      if (this.cA > 0.0F && this.cx < this.cA && this.x.y) {
         return this.cx / this.cA;
      }

      if (this.y.d == 0.0F && this.cA == 0.0F) {
         if (this.x.em != -1 && this.cL[this.x.em].e > 0.0F) {
            return 1.0F - this.cL[this.x.em].e / this.b(this.x.em);
         }

         if (this.x.en != -1 && this.cL[this.x.en].f != 0.0F) {
            return this.cL[this.x.en].f / this.e(this.x.en);
         }
      }

      return super.bW();
   }

   @Override
   public strictfp boolean f(float var1) {
      return super.f(var1);
   }

   @Override
   public strictfp void p(float var1) {
      com.corrodinggames.rts.gameFramework.utility.m var2 = this.x.i;
      int var3 = var2.a;
      if (var3 > 0) {
         Object[] var4 = this.x.i.a();

         for (int var5 = var3 - 1; var5 >= 0; var5--) {
            com.corrodinggames.rts.game.units.custom.b.a var6 = (com.corrodinggames.rts.game.units.custom.b.a)var4[var5];
            var6.f(this, var1);
         }
      }

      super.p(var1);
   }

   @Override
   public strictfp void e(float var1) {
      super.e(var1);
   }

   @Override
   public strictfp void ca() {
      if (this.dL.b != null) {
         com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
         float var2 = (int)(this.eo - var1.cw);
         float var3 = (int)(this.ep - var1.cx);
         float var4 = (int)(this.dL.b.a - var1.cw);
         float var5 = (int)(this.dL.b.b - var1.cx);
         var1.bO.a(var2, var3, var4, var5, com.corrodinggames.rts.game.units.d.i.y);
      }
   }

   @Override
   public strictfp void cb() {
      boolean var1 = true;
      boolean var2 = false;
      if ((!(this.y.i > 70.0F) || !this.x.ep || this.x.dK != null) && (this.x.dK == null || !this.x.dK)) {
         if (this.x.aH && this.y.o > 50 && !this.x.ep) {
            float var7 = this.y.o;
            com.corrodinggames.rts.gameFramework.utility.y.a(this, var7, var1);
            var2 = true;
         }
      } else {
         float var3 = this.m();
         com.corrodinggames.rts.gameFramework.utility.y.a(this, var3, var1);
         var2 = true;
      }

      if (this.x.o.size() != 0) {
         for (y var4 : this.x.o) {
            com.corrodinggames.rts.gameFramework.utility.y.a(this, var4.a, var1);
            var2 = true;
         }
      }

      if (this.x.bF) {
         int var9 = this.bl();

         for (int var10 = 0; var10 < var9; var10++) {
            bn var5 = this.x.fQ[var10];
            if (var5.ak != null && var5.al > 0.0F) {
               byte var6 = 90;
               if (var2) {
                  var6 = 40;
               }

               com.corrodinggames.rts.gameFramework.utility.y.a(this, var5.al, Color.a(var6, 35, 235, 35), 1, var1);
            }
         }
      }
   }

   @Override
   public strictfp void d(float var1) {
      super.d(var1);
      if (!this.bV) {
         this.dI.a(var1, this);
         if (this.x.al != null) {
            com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
            byte var3 = 0;
            byte var4 = 0;
            float var5 = this.eo - var2.cw;
            float var6 = this.ep - var2.cx - this.eq;
            float var7 = this.cD();
            if (var7 != 1.0F) {
               var2.bO.k();
               var2.bO.a(var7, var7, var5, var6);
            }

            if (this.x.am) {
               int var8 = this.x.al.p;
               int var9 = this.x.al.q;
               int var10 = var8 / 2;
               int var11 = var9 / 2;
               du.a(var5 - var10, var6 - var11, var5 + var10, var6 + var11);
               dv.a(var3, var4, var3 + var8, var4 + var9);
            } else {
               du.a(var5 - this.eu, var6 - this.ev, var5 + this.eu, var6 + this.ev);
               dv.a(var3, var4, var3 + this.es, var4 + this.et);
            }

            var2.bO.a(this.x.al, dv, du, this.aN());
            if (var7 != 1.0F) {
               var2.bO.l();
            }
         }

         if (this.x.az && this.dT != null && !this.bV) {
            com.corrodinggames.rts.game.units.custom.b.h.a(this, var1, false, true);
         }
      }
   }

   @Override
   public strictfp float aM() {
      return this.x.dH;
   }

   @Override
   public strictfp Paint aN() {
      return super.aN();
   }

   @Override
   public strictfp boolean aV() {
      return this.x.eF;
   }

   @Override
   public strictfp boolean bI() {
      return this.x.aH;
   }

   @Override
   public strictfp boolean q() {
      return this.cO != null && this.cO.cm < 1.0F ? true : this.x.aK;
   }

   private strictfp boolean H(com.corrodinggames.rts.game.units.am var1) {
      if (var1.q()) {
         return false;
      }

      if (var1 == this) {
         return false;
      }

      if (var1.bI()) {
         if (this.x.aU) {
            return true;
         }
      } else if (this.x.aV) {
         return true;
      }

      return false;
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.game.units.am var1) {
      return this.x.fo != null && !com.corrodinggames.rts.game.units.custom.g.a(this.x.fo, var1.de()) ? false : this.H(var1);
   }

   @Override
   public strictfp boolean l(com.corrodinggames.rts.game.units.am var1) {
      if (var1.g() != 0.0F && this.h(var1, true)) {
         return true;
      } else {
         return this.x.fn != null && !com.corrodinggames.rts.game.units.custom.g.a(this.x.fn, var1.de()) ? false : this.H(var1);
      }
   }

   @Override
   public strictfp void m(com.corrodinggames.rts.game.units.am var1) {
      if (this.x.bi) {
         com.corrodinggames.rts.game.units.au var2 = this.ar();
         if (var2 != null) {
            com.corrodinggames.rts.gameFramework.ab var3 = var2.i;
            if (var3 != null) {
               var3.a(var2);
            }
         }

         if (this.cG && var1 != null) {
            com.corrodinggames.rts.gameFramework.l.B().bS.k(var1);
         }

         this.ci();
      }
   }

   @Override
   public strictfp boolean al() {
      return this.x.bi;
   }

   @Override
   public strictfp boolean aj() {
      return this.x.fq;
   }

   @Override
   public strictfp boolean cu() {
      return this.x.fN;
   }

   @Override
   public strictfp boolean ak() {
      return this.x.fp;
   }

   @Override
   public strictfp boolean g(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      return !this.h(var1, var2) ? false : !var2 || !var1.c(this);
   }

   @Override
   public strictfp boolean h(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      return !this.x.fk ? false : this.x.fl == null || com.corrodinggames.rts.game.units.custom.g.a(this.x.fl, var1.de());
   }

   @Override
   public strictfp int cS() {
      return this.x.fm;
   }

   @Override
   public strictfp boolean bJ() {
      return this.x.fu;
   }

   @Override
   public strictfp void a(float var1, boolean var2) {
      super.a((float)var1, var2);
      if (!this.bV && this.ak()) {
         if (this.Y()) {
            if (!this.x.bW) {
               com.corrodinggames.rts.game.units.e.b.b(var1, this);
            }
         } else if (!this.x.bS) {
            com.corrodinggames.rts.game.units.e.b.b(var1, this);
         }
      }
   }

   @Override
   public strictfp boolean o() {
      return this.x.cy;
   }

   @Override
   public strictfp boolean p() {
      return this.x.cz;
   }

   @Override
   public strictfp boolean cO() {
      return this.x.cA;
   }

   @Override
   public strictfp void f(com.corrodinggames.rts.game.n var1) {
      if (this.x.cE) {
         this.b(com.corrodinggames.rts.game.n.h);
      } else if (this.x.cD && this.B.size() == 0) {
         this.b(com.corrodinggames.rts.game.n.i);
      } else {
         super.f(var1);
      }
   }

   @Override
   public strictfp void B(com.corrodinggames.rts.game.units.am var1) {
      super.B(var1);
   }

   @Override
   public strictfp float g() {
      return this.x.cF;
   }

   @Override
   public strictfp int cQ() {
      return this.x.cG;
   }

   @Override
   public strictfp h cR() {
      return this.x.cH;
   }

   @Override
   public strictfp void cP() {
      if (this.x.bh == 0.0F && this.g() > 0.0F) {
         com.corrodinggames.rts.game.n.b(this);
         this.cm = 1.0F;
         com.corrodinggames.rts.game.n.c(this);
      }
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.c cp() {
      return this.x.eM != 0 ? com.corrodinggames.rts.game.units.e.i.i.N() : super.cp();
   }

   @Override
   public strictfp float L(int var1) {
      return this.x.fQ[var1].af;
   }

   @Override
   public strictfp PointF K(int var1) {
      PointF var2 = super.K(var1);
      if (this.x.eA) {
         bn var3 = this.x.fQ[var1];
         bh var4 = this.x.fR[var3.a(this)];
         if (var4.M && this.G != null) {
            com.corrodinggames.rts.game.f var5 = this.G[var1];
            if (var5 != null && !var5.ej) {
               var2.a = var2.a + var5.K;
               var2.b = var2.b + var5.L;
            }
         }
      }

      return var2;
   }

   @Override
   public strictfp float bd() {
      return this.y.d;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.b be() {
      return this.x.ec;
   }

   @Override
   public strictfp boolean bf() {
      if (this.x.ef) {
         return false;
      }

      if (this.x.ec != com.corrodinggames.rts.game.units.b.d) {
         return true;
      }

      com.corrodinggames.rts.game.units.au var1 = this.ar();
      return var1 == null || var1.d() != com.corrodinggames.rts.game.units.av.h && var1.d() != com.corrodinggames.rts.game.units.av.j
         ? this.P == com.corrodinggames.rts.game.units.a.a
         : true;
   }

   @Override
   public strictfp boolean bX() {
      return this.v;
   }

   @Override
   public strictfp boolean bg() {
      return this.x.ei;
   }

   @Override
   public strictfp float bc() {
      return this.x.el;
   }

   @Override
   public strictfp void f(float var1, float var2) {
      super.f(var1, var2);
      this.a(com.corrodinggames.rts.game.units.custom.af.h);
      float var3 = this.cg;
      if (this.x.dE) {
         var3 = this.cL[this.x.dG].a;
      }

      this.dP = this.eo;
      this.dQ = this.ep;
      this.dR = this.eq;
      this.dS = var3;
   }

   public strictfp void du() {
      if (this.x.ax != null || this.dT != null) {
         if (this.x.ax != null && this.x.ax.length != 0) {
            if (this.dT == null || this.dT.length != this.x.ax.length) {
               this.dT = new com.corrodinggames.rts.game.units.custom.b.i[this.x.ax.length];

               for (int var1 = 0; var1 < this.x.ax.length; var1++) {
                  com.corrodinggames.rts.game.units.custom.b.i var2 = new com.corrodinggames.rts.game.units.custom.b.i();
                  this.dT[var1] = var2;
                  var2.a = var1;
                  var2.s = this.x.ax[var1].r;
               }

               float var3 = this.cg;
               if (this.x.dE) {
                  var3 = this.cL[this.x.dG].a;
               }

               this.dP = this.eo;
               this.dQ = this.ep;
               this.dR = this.eq;
               this.dS = var3;
               this.dv();

               for (int var4 = 0; var4 < this.x.ax.length; var4++) {
                  this.dT[var4].m = true;
               }
            }
         } else {
            this.dT = null;
         }
      }
   }

   public strictfp void dv() {
      com.corrodinggames.rts.game.units.custom.b.h.a.b(this, 0.0F);
   }

   public strictfp void dB() {
      if (this.dT != null) {
         for (int var1 = 0; var1 < this.dT.length; var1++) {
            this.dT[var1].n = true;
            this.dT[var1].m = true;
         }

         this.dv();
      }
   }

   @Override
   public strictfp int aT() {
      return this.x.fV == null ? -1 : this.x.fV.e;
   }

   @Override
   public strictfp int s() {
      return this.y.n;
   }

   @Override
   public strictfp void c(boolean var1) {
      l var2 = this.x;
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.cN == null && this.cO == null) {
         int var4 = this.y.n;
         if (this.cm < 1.0F && var2.dh != -1) {
            var4 = var2.dh;
         }

         if (var4 > 0) {
            var3.bL.a(this.eo, this.ep, var4, this.bX, var1);
         }
      }
   }

   @Override
   public strictfp Rect cc() {
      return this.x.cX;
   }

   @Override
   public strictfp Rect ce() {
      return this.x.cZ;
   }

   @Override
   public strictfp Rect cd() {
      return this.x.cY;
   }

   @Override
   public strictfp boolean b(int var1, float var2) {
      bn var3 = this.x.fQ[var1];
      if (var3.as != 0.0F) {
         boolean var4 = true;
         if (var3.av != null && !var3.av.read(this)) {
            var4 = false;
         }

         if (var4) {
            com.corrodinggames.rts.game.units.ap var5 = this.cL[var1];
            float var6;
            if (var3.ar != 0.0F) {
               var6 = var5.a;
            } else if (!var3.aq) {
               var6 = var5.b;
            } else {
               var6 = this.C(var1);
            }

            var5.k += var2;
            float var7 = var2 * var3.au;
            if (var5.l > 0.0F) {
               if (var5.l < Float.POSITIVE_INFINITY) {
                  float var8 = this.a((float)var7, var6 + var5.l, var1);
                  if (var8 == 0.0F) {
                     var5.l = Float.POSITIVE_INFINITY;
                  }
               }
            } else if (var5.l > Float.NEGATIVE_INFINITY) {
               float var9 = this.a((float)var7, var6 + var5.l, var1);
               if (var9 == 0.0F) {
                  var5.l = Float.NEGATIVE_INFINITY;
               }
            }

            if (var5.k > var3.at) {
               var5.k = -com.corrodinggames.rts.gameFramework.f.a(this, 0, (int)var3.aw);
               float var10 = var3.as;
               if (var3.ax > 0.0F) {
                  var10 += com.corrodinggames.rts.gameFramework.f.b(this, 0.0F, var3.ax, var1);
               }

               var5.l = var5.l > 0.0F ? -var10 : var10;
            }

            return false;
         }
      }

      if (var3.ar != 0.0F) {
         this.cL[var1].a = this.cL[var1].a + var3.ar * var2;
         if (this.cL[var1].a > 180.0F) {
            this.cL[var1].a -= 360.0F;
         }

         if (this.cL[var1].a < -180.0F) {
            this.cL[var1].a += 360.0F;
         }

         return false;
      } else {
         return var3.aq;
      }
   }

   @Override
   public strictfp int cw() {
      return this.x.eZ;
   }

   public strictfp ArrayList dC() {
      dU.clear();
      ArrayList var1 = this.N();
      if (var1.size() != 0) {
         for (com.corrodinggames.rts.game.units.a.s var3 : var1) {
            if (var3 instanceof com.corrodinggames.rts.game.units.custom.a.g) {
               com.corrodinggames.rts.game.units.custom.a.g var4 = (com.corrodinggames.rts.game.units.custom.a.g)var3;
               if (var4.c == com.corrodinggames.rts.game.units.custom.a.e.c) {
                  dU.add(var4);
               }
            }
         }
      }

      return dU;
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.a.c cm() {
      ArrayList var1 = this.dC();
      return var1.size() > 0 ? ((com.corrodinggames.rts.game.units.a.s)var1.get(0)).N() : null;
   }

   @Override
   public strictfp void a(ArrayList var1) {
      var1.clear();
      ArrayList var2 = this.dC();
      if (var2.size() >= 2) {
         var2.remove(0);

         for (com.corrodinggames.rts.game.units.a.s var4 : var2) {
            var1.add(var4.N());
         }
      }
   }

   @Override
   public strictfp float cZ() {
      return this.x.da;
   }

   @Override
   public strictfp float da() {
      return this.x.db;
   }

   @Override
   public strictfp void bv() {
      com.corrodinggames.rts.game.n.a(this);
      this.dL.a(true);
      super.bv();
   }

   @Override
   public strictfp void dc() {
      this.eq = 170.0F;
      this.f = 1.5F;
      this.dB();
      super.dc();
   }

   @Override
   public strictfp boolean dd() {
      return this.x.cm;
   }

   @Override
   public strictfp int bp() {
      return this.x.bq;
   }

   @Override
   public strictfp void a(int var1, float var2) {
      this.cL[var1].a += var2;
      if (this.x.fU) {
         for (int var3 = 0; var3 < this.x.fQ.length; var3++) {
            bn var4 = this.x.fQ[var3];
            if (var4.w == var1) {
               this.cL[var3].a += var2;
               this.cL[var3].a(2);
            }
         }
      }
   }

   @Override
   public strictfp float db() {
      return super.db() + this.x.dg;
   }

   @Override
   public strictfp float H(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.p;
   }

   @Override
   public strictfp float I(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.q;
   }

   @Override
   public strictfp float J(int var1) {
      bn var2 = this.x.fQ[var1];
      return var2.r;
   }

   @Override
   public strictfp float a(com.corrodinggames.rts.game.units.am var1, float var2, com.corrodinggames.rts.game.f var3) {
      com.corrodinggames.rts.game.units.custom.b.n var4 = this.dn();
      if (var4 != null && this.cO != null && var4.j) {
         int var5 = 0;
         if (var3 != null) {
            var5 = var3.aD;
         }

         if (var5 >= 0) {
            com.corrodinggames.rts.game.f var6 = com.corrodinggames.rts.game.f.a(var3);
            if (var4.k) {
               var6.am = 0.0F;
            }

            float var7 = this.cO.a(var1, var2, var6);
            var2 = var7;
            if (var2 < 0.0F) {
               var2 = 0.0F;
            }
         }
      }

      if (this.J()) {
         var2 = 0.0F;
      }

      if (this.y.l > 0.0F && var2 > this.x.cN) {
         float var8 = this.y.l;
         if (var3 != null) {
            var8 -= var3.an;
         }

         if (var8 < 0.0F) {
            var8 = 0.0F;
         }

         var2 -= var8;
         if (var2 < this.x.cN) {
            var2 = this.x.cN;
         }
      }

      if (var3 != null) {
         this.a(com.corrodinggames.rts.game.units.custom.af.n, var1, var3.aE, null);
      } else {
         this.a(com.corrodinggames.rts.game.units.custom.af.n, var1);
      }

      return super.a(var1, var2, var3);
   }

   @Override
   public strictfp float aU() {
      return this.x.dJ;
   }

   @Override
   public strictfp boolean ac() {
      return !this.x.eh ? false : super.ac();
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.game.units.ag var1) {
      if (var1 == com.corrodinggames.rts.game.units.ag.a) {
         return this.x.do.a();
      } else if (var1 == com.corrodinggames.rts.game.units.ag.b) {
         return this.x.dp.a();
      } else {
         return var1 == com.corrodinggames.rts.game.units.ag.c ? this.x.dq.a() : false;
      }
   }

   public strictfp void b(af var1) {
      l var2 = this.x;
      if (var2.gq.a != 0) {
         Object[] var3 = var2.gq.a();

         for (int var4 = var2.gq.a - 1; var4 >= 0; var4--) {
            ae var5 = (ae)var3[var4];
            if (var5.a == var1) {
               ec.a = this.eo;
               ec.b = this.ep;
               PointF var6 = ec;
               Object var7 = null;
               this.a(var5.b, var6, (com.corrodinggames.rts.game.units.am)var7, 0, 0);
            }
         }
      }
   }

   @Override
   public strictfp void a(af var1, com.corrodinggames.rts.game.units.am var2, h var3, VariableScope var4) {
      l var5 = this.x;
      if (var5.gq.a != 0) {
         Object[] var6 = var5.gq.a();

         for (int var7 = var5.gq.a - 1; var7 >= 0; var7--) {
            ae var8 = (ae)var6[var7];
            if (var8.a == var1 && (var8.d == null || com.corrodinggames.rts.game.units.custom.g.a(var8.d, var3))) {
               k var9;
               if (dX.size() > 0) {
                  var9 = (k)dX.b();
               } else {
                  var9 = new k();
               }

               var9.a = var8;
               var9.b = this;
               var9.c = var2;
               var9.d = var3;
               var9.e = var4;
               dW.add(var9);
            }
         }
      }
   }

   public static strictfp void s(float var0) {
   }

   public static strictfp void dD() {
      if (dW.a != 0) {
         dW = new com.corrodinggames.rts.gameFramework.utility.m();
      }
   }

   public static strictfp void a(float var0, int var1) {
      if (dW.a != 0) {
         for (int var2 = 0; var2 < 105; var2++) {
            int var3 = dW.a;
            if (var3 == 0) {
               break;
            }

            Object[] var4 = dW.a();

            for (int var5 = var3 - 1; var5 >= 0; var5--) {
               k var6 = (k)var4[var5];
               ae var7 = var6.a;
               j var8 = var6.b;
               if (var7.c == var8.x) {
                  ec.a = var8.eo;
                  ec.b = var8.ep;
                  PointF var9 = ec;
                  Object var10 = null;
                  LogicBoolean.setContextEventSource(var6);
                  var8.a(var7.b, var9, (com.corrodinggames.rts.game.units.am)var10, 0, 0);
                  LogicBoolean.clearContext();
               }
            }

            if (var2 >= 105) {
               com.corrodinggames.rts.gameFramework.l.e("processAllQueuedEvents: recursion limit reached");
               break;
            }

            if (var3 == dW.a) {
               break;
            }

            var4 = dW.a();
            int var15 = 0;

            for (int var16 = var3; var16 < dW.a; var16++) {
               k var19 = (k)var4[var16];
               ae var21 = var19.a;
               if (var2 < var21.e) {
                  var15++;
               }
            }

            if (var15 <= 0) {
               break;
            }

            dV.clear();

            for (int var17 = 0; var17 < dW.a; var17++) {
               k var20 = (k)var4[var17];
               boolean var22 = true;
               if (var17 < var3) {
                  var22 = false;
               } else {
                  ae var23 = var20.a;
                  if (var2 >= var23.e) {
                     var22 = false;
                  }
               }

               if (!var22) {
                  var20.a();
                  dX.add(var20);
               } else {
                  dV.add(var20);
               }
            }

            dW.clear();
            com.corrodinggames.rts.gameFramework.utility.m var18 = dV;
            dV = dW;
            dW = var18;
            if (var15 != dW.a) {
               com.corrodinggames.rts.gameFramework.l.e("processAllQueuedEvents: " + var15 + "!=" + dW.a);
            }
         }

         Object[] var11 = dW.a();

         for (int var12 = dW.a - 1; var12 >= 0; var12--) {
            k var14 = (k)var11[var12];
            var14.a();
            dX.add(var14);
         }

         dW.clear();
      }
   }

   public static strictfp void dE() {
   }

   public strictfp void b(float var1, boolean var2) {
      l var3 = this.x;
      if (var3.fX) {
         if (this.w != 0.0F) {
            this.w = com.corrodinggames.rts.gameFramework.f.a(this.w, var1);
            if (this.w != 0.0F) {
               return;
            }

            var2 = true;
         }

         r[] var4 = var3.fY;
         if (var4 != null) {
            this.a(var1, var4);
            if (var3 != this.x) {
               return;
            }
         }

         r[] var5 = var3.fZ;
         if (var5 != null) {
            com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
            int var7 = (int)(var6.bx + this.eh) % 4;
            if (var7 == 0 || var2) {
               this.a(var1, var5);
               if (var3 != this.x) {
                  return;
               }
            }
         }

         r[] var9 = var3.ga;
         if (var9 != null) {
            com.corrodinggames.rts.gameFramework.l var10 = com.corrodinggames.rts.gameFramework.l.B();
            int var8 = (int)(var10.bx + this.eh) % 8;
            if (var8 == 0 || var2) {
               this.a(var1, var9);
               if (var3 != this.x) {
                  return;
               }
            }
         }
      }
   }

   public strictfp void a(float var1, r[] var2) {
      l var3 = this.x;
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      boolean var5 = false;

      for (int var6 = 0; var6 < var2.length; var6++) {
         r var7 = var2[var6];
         long var8 = 0L;
         boolean var10 = var7.a.read(this);
         if (var10) {
            if (var4.bl && var4.bn && this.cG) {
               Object var11 = null;
               if (var7.d != null) {
                  var11 = "" + var7.d.O();
               }

               String var12 = "autoTrigger fired on: " + this.cB() + " details: " + var7.a.getDebugDetails(this);
               com.corrodinggames.rts.gameFramework.l.e(var12);
               var4.bS.i.a(var12, 2000);
            }

            ec.a = this.eo;
            ec.b = this.ep;
            PointF var16 = ec;
            Object var17 = null;
            long var13 = 0L;
            this.a(var7.d, var16, (com.corrodinggames.rts.game.units.am)var17, 0, 0);
            this.w = this.x.ca;
            if (var3 != this.x) {
               return;
            }
         }
      }
   }

   @Override
   public strictfp h de() {
      return this.ed;
   }

   public strictfp void a(h var1, boolean var2) {
      if (var2) {
         this.ed = var1;
      } else {
         com.corrodinggames.rts.game.n.b(this);
         this.ed = var1;
         com.corrodinggames.rts.game.n.c(this);
      }
   }

   public strictfp void j(boolean var1) {
      this.a(this.x.O, var1);
   }

   public strictfp void a(h var1) {
      h var2 = this.de();
      if (var2 == null || var2.b() == 0) {
         this.a(var1, false);
      } else if (!com.corrodinggames.rts.game.units.custom.g.b(var2, var1)) {
         i var3 = new i(var2);
         if (var3.a(var1)) {
            this.a(var3.a(), false);
         }
      }
   }

   public strictfp void b(h var1) {
      h var2 = this.de();
      if (var2 != null && var2.b() != 0) {
         if (com.corrodinggames.rts.game.units.custom.g.a(var1, var2)) {
            i var3 = new i(var2);
            if (var3.b(var1)) {
               this.a(var3.a(), false);
            }
         }
      }
   }

   public final strictfp void dF() {
      if (this.x.fg == com.corrodinggames.rts.game.units.ao.d) {
         if (this.i()) {
            this.S(5);
         } else if (this.cr() && this.cl == 0.0F) {
            this.S(3);
         } else {
            this.S(2);
         }
      } else if (this.cl == 0.0F) {
         this.S(this.x.cI);
      } else {
         this.S(2);
      }

      this.en = 0;
   }

   @Override
   public strictfp boolean ck() {
      return this.x.gi;
   }

   @Override
   public strictfp boolean f() {
      return this.x.fd.read(this);
   }

   @Override
   public strictfp boolean j() {
      return true;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.utility.ai D(int var1) {
      com.corrodinggames.rts.game.units.ap var2 = this.cL[var1];
      bn var3 = this.x.fQ[var1];
      float var4 = var3.X;
      float var5 = var3.Y;
      if (var3.Z != 0.0F && var2.m) {
         var5 += var3.Z;
      }

      float var6 = this.E() ? this.cg : var2.a;
      com.corrodinggames.rts.gameFramework.utility.ai var7 = this.F(var1);
      float var8 = com.corrodinggames.rts.gameFramework.f.k(var6);
      float var9 = com.corrodinggames.rts.gameFramework.f.j(var6);
      float var10 = var7.a;
      float var11 = var7.b;
      float var12 = var7.c;
      var10 += var8 * var4 - var9 * var5;
      var11 += var9 * var4 + var8 * var5;
      ee.a = var10;
      ee.b = var11;
      ee.c = var12 + var3.aa;
      return ee;
   }

   @Override
   public strictfp PointF E(int var1) {
      com.corrodinggames.rts.gameFramework.utility.ai var2 = this.D(var1);
      ef.a = var2.a;
      ef.b = var2.b;
      return ef;
   }

   @Override
   public strictfp boolean cl() {
      return this.x.fJ;
   }

   @Override
   public strictfp float cn() {
      return this.x.fK;
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.am var1, float var2, int var3) {
      if (this.x.dz != null) {
         this.b.a(this.x.dz, 5);
      }

      if (this.x.bS) {
         this.U = com.corrodinggames.rts.gameFramework.f.a(this.U, var2);
         if (this.U == 0.0F) {
            this.U = this.x.bT;
            if (this.x.bU != null) {
               com.corrodinggames.rts.game.units.ap var4 = this.cL[var3];
               PointF var5 = this.E(var3);
               this.x.bU.a(var5.a, var5.b, this.eq, var4.a, this);
            }

            if (this.x.bV != null) {
               this.x.bV.a(var1.eo, var1.ep, var1.eq, var1.cg, var1);
            }
         }
      } else {
         super.a(var1, (float)var2, var3);
      }
   }

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.am var1, float var2, int var3) {
      if (this.x.dA != null) {
         this.b.a(this.x.dA, 5);
      }

      if (this.x.bW) {
         this.U = com.corrodinggames.rts.gameFramework.f.a(this.U, var2);
         if (this.U == 0.0F) {
            this.U = this.x.bX;
            if (this.x.bY != null) {
               com.corrodinggames.rts.game.units.ap var4 = this.cL[var3];
               PointF var5 = this.E(var3);
               this.x.bY.a(var5.a, var5.b, this.eq, var4.a, this);
            }

            if (this.x.bZ != null) {
               this.x.bZ.a(var1.eo, var1.ep, var1.eq, var1.cg, var1);
            }
         }
      } else {
         super.b(var1, var2, var3);
      }
   }

   @Override
   public strictfp boolean cg() {
      return this.y.m;
   }

   public strictfp boolean dG() {
      if (this.x.Z != null && !this.x.Z.read(this)) {
         return false;
      }

      if (!this.y.m) {
         com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
         if (var1.bs.c(this.bX) && !var1.bs.b()) {
            return false;
         }
      }

      com.corrodinggames.rts.game.units.custom.b.n var2 = this.dn();
      return var2 == null || var2.o;
   }

   @Override
   public strictfp boolean t() {
      com.corrodinggames.rts.game.units.custom.b.n var1 = this.dn();
      return var1 != null && var1.m ? true : this.x.aM;
   }

   @Override
   public strictfp boolean cV() {
      com.corrodinggames.rts.game.units.custom.b.n var1 = this.dn();
      return var1 != null && var1.n ? true : this.x.aN;
   }

   @Override
   public strictfp boolean d(com.corrodinggames.rts.game.units.am var1) {
      l var2 = this.x;
      if (var2.aS != null && !com.corrodinggames.rts.game.units.custom.g.a(var2.aS, var1.de())) {
         return false;
      } else {
         return this.dH() ? false : !var2.aO;
      }
   }

   @Override
   public strictfp boolean cW() {
      return this.x.aT;
   }

   @Override
   public strictfp boolean cT() {
      return this.x.aO ? true : this.u() || this.cm < 1.0F && this.x.bh <= 0.0F;
   }

   @Override
   public strictfp h dh() {
      return this.x.P;
   }

   @Override
   public strictfp float am() {
      return this.x.eG;
   }

   @Override
   public strictfp boolean an() {
      return super.an() || this.x.eF;
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.gameFramework.l var1) {
      if (!var1.cO.b(this.eo, this.ep)) {
         if (!this.x.B) {
            return false;
         }

         boolean var2 = false;
         if (this.x.C != null) {
            com.corrodinggames.rts.game.units.custom.l.a.a(this.x.C);
            com.corrodinggames.rts.game.units.custom.l.a.a((int)this.eo, (int)this.ep);
            if (var1.cQ.b(com.corrodinggames.rts.game.units.custom.l.a)) {
               var2 = true;
            }
         }

         if (var1.cO.b(this.eo, this.ep - this.eq)) {
            var2 = true;
         }

         if (!var2) {
            return false;
         }
      }

      if (this.cN != null) {
         return false;
      } else if (this.cP != null && this.cP.I) {
         return false;
      } else {
         return !this.d(var1.bs) ? false : this.dG();
      }
   }

   public strictfp com.corrodinggames.rts.game.units.y a(com.corrodinggames.rts.game.units.custom.b.n var1) {
      return com.corrodinggames.rts.game.units.custom.b.m.a(this, var1);
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.b.n a(short var1) {
      return com.corrodinggames.rts.game.units.custom.b.m.a(this, var1);
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.game.units.y var1, com.corrodinggames.rts.game.units.custom.b.n var2) {
      if (var1 == this) {
         return false;
      } else if (var2 == null) {
         com.corrodinggames.rts.gameFramework.l.b("attachRequest: No attachedSlotData");
         return false;
      } else {
         com.corrodinggames.rts.game.units.y var3 = com.corrodinggames.rts.game.units.custom.b.m.a(this, var2);
         if (var3 != null) {
            com.corrodinggames.rts.gameFramework.l.b(
               "attachRequest: a unit is already in slot (parent:" + this.cB() + " slot:" + var2.b() + " existing:" + var3.cC() + ")"
            );
            return false;
         } else {
            com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
            com.corrodinggames.rts.game.units.custom.b.m.a(this, var2, var1);
            var1.cO = this;
            var1.cP = var2;
            var1.cQ = var4.by;
            var1.bT = false;
            return true;
         }
      }
   }

   @Override
   public strictfp boolean b(com.corrodinggames.rts.game.units.y var1) {
      if (var1.cO != this) {
         com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit is not attached");
         return false;
      }

      com.corrodinggames.rts.game.units.custom.b.n var2 = var1.cP;
      if (var2 == null) {
         com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit has no attachedSlotData");
         return false;
      }

      com.corrodinggames.rts.game.units.y var3 = com.corrodinggames.rts.game.units.custom.b.m.a(this, var2);
      if (var3 == null) {
         com.corrodinggames.rts.gameFramework.l.b("deattachRequest: Failed, no unit in slot");
         com.corrodinggames.rts.gameFramework.l.g("deattachRequest");
         return false;
      }

      if (var1 != var3) {
         String var4 = "null";
         if (var3 != null) {
            var4 = var3.cB();
         }

         com.corrodinggames.rts.gameFramework.l.b("deattachRequest: unit and slot don't match - requested:" + var1.cB() + " current:" + var4);
         return false;
      } else {
         if (this.B.remove(var1)) {
            this.D(var1);
         }

         com.corrodinggames.rts.game.units.custom.b.m.a(this, var2, null);
         var1.cO = null;
         var1.cP = null;
         var1.f_();
         this.a(com.corrodinggames.rts.game.units.custom.af.r, this);
         return true;
      }
   }

   public strictfp boolean dH() {
      com.corrodinggames.rts.game.units.custom.b.n var1 = this.dn();
      return var1 != null && !var1.l;
   }

   @Override
   public strictfp boolean J() {
      return this.dH() ? true : this.x.aP;
   }

   @Override
   public strictfp void di() {
      l var1 = this.x;
      if (!var1.cv.c()) {
         var1.cv.a(this);
      }

      if (!var1.cw.c() && this.cm >= 1.0F) {
         var1.cw.a(this);
      }

      super.di();
   }

   @Override
   public strictfp void dj() {
      l var1 = this.x;
      if (!var1.cv.c()) {
         var1.cv.h(this);
      }

      if (!var1.cw.c() && this.cm >= 1.0F) {
         var1.cw.h(this);
      }

      super.dj();
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.au var1) {
      this.a(com.corrodinggames.rts.game.units.custom.af.j);
      com.corrodinggames.rts.game.units.custom.b.n var2 = this.dn();
      if (var2 != null && var2.H) {
         com.corrodinggames.rts.game.units.av var3 = var1.d();
         if (var3 == com.corrodinggames.rts.game.units.av.h || var3 == com.corrodinggames.rts.game.units.av.a) {
            this.bx();
         }
      }
   }

   @Override
   public strictfp boolean c_() {
      l var1 = this.x;
      if (!var1.aR) {
         com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
         if (var2.bs.c(this.bX)) {
            return false;
         }
      }

      return var1.aQ;
   }

   @Override
   public strictfp boolean dk() {
      return this.x.aa;
   }

   @Override
   public strictfp boolean dl() {
      return this.x.eK;
   }

   @Override
   public strictfp boolean dm() {
      return this.x.eL;
   }

   public strictfp boolean G(com.corrodinggames.rts.game.units.am var1) {
      int var2 = this.dI();
      int var3 = var1.cw();
      if (this.x.eO) {
         var3 = 1;
      }

      return var2 + var3 <= this.x.eM;
   }

   public strictfp int dI() {
      int var1 = 0;
      if (this.x.eO) {
         var1 += this.B.size();
      } else if (this.B.a > 0) {
         for (com.corrodinggames.rts.game.units.am var3 : this.B) {
            var1 += var3.cw();
         }
      }

      return var1;
   }

   @Override
   public strictfp void e(com.corrodinggames.rts.game.n var1) {
      if (this.bX != var1) {
         super.e(var1);
         if (this.B != null && !this.x.eX) {
            for (com.corrodinggames.rts.game.units.am var3 : this.B) {
               var3.e(var1);
            }
         }

         if (this.C != null) {
            for (com.corrodinggames.rts.game.units.am var6 : this.C) {
               if (var6 != null) {
                  com.corrodinggames.rts.game.units.custom.b.n var4 = var6.dn();
                  if (var4 != null && !var4.z) {
                     var6.e(var1);
                  }
               }
            }
         }

         this.a(com.corrodinggames.rts.game.units.custom.af.k);
      }
   }

   @Override
   public strictfp com.corrodinggames.rts.game.units.custom.d.b cN() {
      return this.x.ci;
   }

   @Override
   public strictfp void ch() {
      if (this.x.bs) {
         if (this.cu <= -1.0F) {
            this.cu = -1.0F;
         }
      } else {
         super.ch();
      }
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.utility.m bz() {
      return this.B;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.utility.m e(boolean var1) {
      this.eg.clear();
      if (this.x.aA.a > 0) {
         com.corrodinggames.rts.game.units.custom.b.m.a(this, this.eg, var1);
      }

      return this.eg.a > 0 ? this.eg : null;
   }

   @Override
   public strictfp float do() {
      return this.x.de;
   }

   @Override
   public strictfp boolean dp() {
      return this.x.A;
   }

   public strictfp void dJ() {
      if (this.y.a) {
         this.y = this.y.b();
      }
   }

   static {
      for (int var0 = 0; var0 < 10; var0++) {
         dX.add(new k());
      }

      dY = true;
      dZ = new HashMap();
      ea = 0;
      eb = "";
      ec = new PointF();
      ee = new com.corrodinggames.rts.gameFramework.utility.ai();
      ef = new PointF();
   }
}

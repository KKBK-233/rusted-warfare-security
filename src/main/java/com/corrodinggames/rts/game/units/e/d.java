package com.corrodinggames.rts.game.units.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.game.units.ab;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.gameFramework.utility.y;

public class d extends j {
   static com.corrodinggames.rts.gameFramework.m.e a = null;
   static com.corrodinggames.rts.gameFramework.m.e b = null;
   static com.corrodinggames.rts.gameFramework.m.e c = null;
   static com.corrodinggames.rts.gameFramework.m.e[] d = new com.corrodinggames.rts.gameFramework.m.e[10];
   int e;
   float f;
   Rect g = new Rect();

   public strictfp ar b() {
      return com.corrodinggames.rts.game.units.ar.F;
   }

   public static strictfp void f() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.m.e var1 = var0.bO.a(R$drawable.experimental_tank);
      d = com.corrodinggames.rts.game.n.a(var1);
      a = var0.bO.a(R$drawable.experimental_tank_dead);
      b = var0.bO.a(R$drawable.experimental_tank_turret);
      c = a(var1, var1.m() / 2, var1.l());
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d() {
      return this.bV ? a : d[this.bX.R()];
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e k() {
      return c;
   }

   @Override
   public strictfp boolean F() {
      return com.corrodinggames.rts.gameFramework.l.B().bQ.renderExtraShadows && this.eq > -2.0F && this.cm >= 1.0F;
   }

   @Override
   public strictfp float G() {
      return 4.0F;
   }

   @Override
   public strictfp float H() {
      return 4.0F;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d(int var1) {
      return this.R(var1) ? null : b;
   }

   @Override
   public strictfp boolean e() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.a(com.corrodinggames.rts.game.units.ab.e);
      this.M = a;
      this.S(0);
      this.bT = false;
      return true;
   }

   public strictfp d(boolean var1) {
      super(var1);
      this.a(d[7], 2);
      this.cj = 37.0F;
      this.ck = this.cj + 1.0F;
      this.cv = 6000.0F;
      this.cu = this.cv;
      this.M = d[7];
   }

   @Override
   public strictfp void a(float var1) {
      super.a(var1);
      if (!this.bV) {
         if (this.cl != 0.0F) {
            this.S(2);
         } else {
            this.S(4);
         }
      }

      if (this.cK) {
         this.f += var1;
         if (this.f > 5.0F) {
            this.f = 0.0F;
            this.e = 1 - this.e;
         }
      }
   }

   @Override
   public strictfp float bN() {
      return 80000.0F;
   }

   @Override
   public strictfp void a(am var1, int var2) {
      if (!this.R(var2)) {
         PointF var3 = this.E(var2);
         com.corrodinggames.rts.game.f var4 = com.corrodinggames.rts.game.f.a(this, var3.a, var3.b);
         PointF var5 = this.K(var2);
         var4.K = var5.a;
         var4.L = var5.b;
         var4.ar = Color.a(255, 247, 212, 129);
         var4.h = 120.0F;
         var4.t = 5.0F;
         var4.l = var1;
         var4.Y = 60.0F;
         var4.U = 40.0F;
         var4.Z = 45.0F;
         var4.aa = true;
         var4.x = 2.0F;
         var4.aQ = true;
         var4.P = 9;
         var4.x = 1.0F;
         var4.em = this.em;
         com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
         var6.bR.a(var3.a, var3.b, this.eq, 16745216);
         var6.bR.a(var3.a, var3.b, this.eq, this.cL[var2].a);
         var6.bR.a(var4, -1127220);
         var6.bM.a(com.corrodinggames.rts.gameFramework.a.e.v, 0.3F, this.eo, this.ep);
      } else {
         PointF var7 = this.E(var2);
         var7.a(this.eo, this.ep);
         com.corrodinggames.rts.game.f var8 = com.corrodinggames.rts.game.f.a(this, this.eo, this.ep);
         var8.ar = Color.a(255, 230, 230, 50);
         var8.U = 60.0F;
         var8.l = var1;
         var8.h = 190.0F;
         var8.t = 3.0F;
         var8.r = 6.0F;
         var8.aH = true;
         var8.aI = 10.0F;
         var8.aJ = 15.0F;
         var8.aM = true;
         var8.aQ = true;
         var8.aG = true;
         var8.em = this.em;
         com.corrodinggames.rts.gameFramework.l var9 = com.corrodinggames.rts.gameFramework.l.B();
         var9.bM.a(com.corrodinggames.rts.gameFramework.a.e.m, 0.2F, this.eo, this.ep);
         var9.bR.a(var8, -1118720);
         var9.bR.a(var7.a, var7.b, this.eq, -1127220);
      }
   }

   @Override
   public strictfp boolean a(int var1, am var2, boolean var3, boolean var4) {
      if (!var3 && var4 && !this.h(var2)) {
         return false;
      }

      if (this.R(var1)) {
         if (!var2.i()) {
            return false;
         }
      } else if (var2.i()) {
         return false;
      }

      return true;
   }

   @Override
   public strictfp float m() {
      return 310.0F;
   }

   @Override
   public strictfp float b(int var1) {
      if (this.R(var1)) {
         var1 -= 4;
      }

      return 110 - var1 * 20;
   }

   @Override
   public strictfp float e(int var1) {
      if (this.R(var1)) {
         var1 -= 4;
      }

      return var1 * 20;
   }

   @Override
   public strictfp float z() {
      return 0.4F;
   }

   @Override
   public strictfp float bc() {
      return 1.0F;
   }

   @Override
   public strictfp int bh() {
      return 1;
   }

   @Override
   public strictfp float A() {
      return 0.8F;
   }

   @Override
   public strictfp float B() {
      return 0.04F;
   }

   @Override
   public strictfp float w(int var1) {
      return this.R(var1) ? 1.0F : 0.08F;
   }

   @Override
   public strictfp float c(int var1) {
      return this.R(var1) ? 4.5F : 2.5F;
   }

   @Override
   public strictfp float C() {
      return 0.03F;
   }

   @Override
   public strictfp float D() {
      return 0.08F;
   }

   @Override
   public strictfp Rect a_(boolean var1) {
      if (this.bV && !var1) {
         return super.a_(var1);
      }

      if (var1) {
         return super.a_(var1);
      }

      int var2 = 0;
      byte var3 = 0;
      var2 += this.e * this.es;
      this.g.a(var2, var3, var2 + this.es, var3 + this.et);
      return this.g;
   }

   @Override
   public strictfp boolean c(float var1) {
      if (!super.c(var1)) {
         return false;
      }

      com.corrodinggames.rts.gameFramework.utility.y.a(this);
      return true;
   }

   @Override
   public strictfp boolean l() {
      return true;
   }

   @Override
   public strictfp boolean af() {
      return true;
   }

   @Override
   public strictfp float g(int var1) {
      return 20.0F;
   }

   @Override
   public strictfp PointF G(int var1) {
      PointF var2 = super.G(var1);
      float var3 = var2.a;
      float var4 = var2.b;
      if (!this.R(var1)) {
         if (var1 <= 1) {
            var3 += com.corrodinggames.rts.gameFramework.f.k(this.cg) * 5.0F;
            var4 += com.corrodinggames.rts.gameFramework.f.j(this.cg) * 5.0F;
         }

         float var5 = -45 + 90 * var1;
         var3 += com.corrodinggames.rts.gameFramework.f.k(this.cg + var5) * 18.0F;
         var4 += com.corrodinggames.rts.gameFramework.f.j(this.cg + var5) * 18.0F;
      }

      bh.a(var3, var4);
      return bh;
   }

   public strictfp boolean R(int var1) {
      return var1 >= 4;
   }

   @Override
   public strictfp int bl() {
      return 6;
   }

   @Override
   public strictfp void e(float var1) {
      super.e(var1);
      float var2 = this.m();
      com.corrodinggames.rts.gameFramework.utility.y.a(this, var2);
   }

   @Override
   public strictfp int cw() {
      return 5;
   }

   @Override
   public strictfp boolean dd() {
      return true;
   }

   @Override
   public strictfp float H(int var1) {
      return -2.0F;
   }

   @Override
   public strictfp float I(int var1) {
      return 4.0F;
   }

   @Override
   public strictfp float J(int var1) {
      return 12.0F;
   }
}

package com.corrodinggames.rts.game.units.h;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.y;

public class a extends f {
   static com.corrodinggames.rts.gameFramework.m.e a = null;
   static com.corrodinggames.rts.gameFramework.m.e b = null;
   static com.corrodinggames.rts.gameFramework.m.e c = null;
   static com.corrodinggames.rts.gameFramework.m.e d = null;
   static com.corrodinggames.rts.gameFramework.m.e[] e = new com.corrodinggames.rts.gameFramework.m.e[10];
   Rect f = new Rect();

   public strictfp ar b() {
      return com.corrodinggames.rts.game.units.ar.u;
   }

   @Override
   public strictfp float bN() {
      return 9000.0F;
   }

   public static strictfp void f() {
      l var0 = com.corrodinggames.rts.gameFramework.l.B();
      b = var0.bO.a(R$drawable.battle_ship_t2);
      a = var0.bO.a(R$drawable.battle_ship_t2_dead);
      c = var0.bO.a(R$drawable.battle_ship_t2_turret);
      e = com.corrodinggames.rts.game.n.a(b);
      d = a(b, b.m(), b.l());
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d() {
      return this.bV ? a : e[this.bX.R()];
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d(int var1) {
      return c;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e k() {
      return d;
   }

   @Override
   public strictfp boolean F() {
      return com.corrodinggames.rts.gameFramework.l.B().bQ.renderExtraShadows && this.eq > -2.0F;
   }

   @Override
   public strictfp float G() {
      return 3.0F;
   }

   @Override
   public strictfp float H() {
      return 3.0F;
   }

   @Override
   public strictfp boolean e() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      var1.bR.b(this.eo, this.ep, this.eq);
      this.M = a;
      this.S(0);
      this.bT = false;
      return true;
   }

   public strictfp a(boolean var1) {
      super(var1);
      this.b(b);
      this.cj = 20.0F;
      this.ck = this.cj;
      this.cv = 1200.0F;
      this.cu = this.cv;
      this.M = b;
   }

   @Override
   public strictfp void a(float var1) {
      super.a(var1);
   }

   @Override
   public strictfp float q(int var1) {
      return 65.0F;
   }

   @Override
   public strictfp void a(am var1, int var2) {
      PointF var3 = this.E(var2);
      com.corrodinggames.rts.game.f var4 = com.corrodinggames.rts.game.f.a(this, var3.a, var3.b, this.eq, var2);
      PointF var5 = this.K(var2);
      var4.K = var5.a;
      var4.L = var5.b;
      var4.U = this.q(var2);
      var4.l = var1;
      var4.h = 80.0F;
      var4.x = 2.0F;
      var4.t = 4.0F;
      var4.S = true;
      var4.ar = Color.a(255, 180, 180, 0);
      var4.aQ = true;
      l var6 = com.corrodinggames.rts.gameFramework.l.B();
      var6.bM.a(com.corrodinggames.rts.gameFramework.a.e.r, 0.2F, var3.a, var3.b);
      var6.bR.a(var4, -1118720);
      com.corrodinggames.rts.gameFramework.d.e var7 = var6.bR.a(var3.a, var3.b, this.eq, this.cL[var2].a);
      if (var7 != null) {
         com.corrodinggames.rts.gameFramework.d.c.a(var7, this);
      }

      var6.bR.a(var3.a, var3.b, this.eq, -1118720);
   }

   @Override
   public strictfp float m() {
      return 240.0F;
   }

   @Override
   public strictfp float z() {
      return 0.8F;
   }

   @Override
   public strictfp float bc() {
      return 1.0F;
   }

   @Override
   public strictfp float C(int var1) {
      if (!this.ci || !(this.bc() > 0.95)) {
         return this.cg;
      } else {
         return var1 == 0 ? this.cg + 140.0F : this.cg - 140.0F;
      }
   }

   @Override
   public strictfp float A() {
      return 1.8F;
   }

   @Override
   public strictfp float B() {
      return 0.08F;
   }

   @Override
   public strictfp float c(int var1) {
      return 2.5F;
   }

   @Override
   public strictfp float w(int var1) {
      return 0.08F;
   }

   @Override
   public strictfp float C() {
      return 0.03F;
   }

   @Override
   public strictfp float D() {
      return 0.1F;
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
      return false;
   }

   @Override
   public strictfp float g(int var1) {
      return 15.0F;
   }

   @Override
   public strictfp int bl() {
      return 2;
   }

   @Override
   public strictfp PointF G(int var1) {
      PointF var2 = super.G(var1);
      float var3 = var2.a;
      float var4 = var2.b;
      float var5;
      if (var1 == 0) {
         var5 = 22.0F;
      } else {
         var5 = 4.0F;
      }

      var3 += com.corrodinggames.rts.gameFramework.f.k(this.cg) * var5;
      var4 += com.corrodinggames.rts.gameFramework.f.j(this.cg) * var5;
      bh.a(var3, var4);
      return bh;
   }

   @Override
   public strictfp float b(int var1) {
      return 120 - var1 * 28;
   }

   @Override
   public strictfp float e(int var1) {
      return var1 * 30;
   }

   @Override
   public strictfp void e(float var1) {
      super.e(var1);
      float var2 = this.m();
      com.corrodinggames.rts.gameFramework.utility.y.a(this, var2);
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

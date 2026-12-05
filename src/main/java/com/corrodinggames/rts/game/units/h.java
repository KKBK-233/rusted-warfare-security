package com.corrodinggames.rts.game.units;

import android.graphics.Paint;
import android.graphics.Paint$Cap;
import android.graphics.PointF;
import com.corrodinggames.rts.R$drawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class h extends com.corrodinggames.rts.game.units.e.j implements d {
   PointF[] a = new PointF[6];
   PointF[] b = new PointF[this.a.length];
   boolean c;
   static Paint d;
   static Paint e;
   static Paint f;
   static com.corrodinggames.rts.gameFramework.m.e g;
   static com.corrodinggames.rts.game.units.a.s h = new h$1("reloadUnits");
   static com.corrodinggames.rts.game.units.a.s i = new h$12("reloadOnlyActiveUnits");
   static com.corrodinggames.rts.game.units.a.s j = new h$17("unitClone");
   static com.corrodinggames.rts.game.units.a.s k = new h$18("removeUnits");
   static com.corrodinggames.rts.game.units.a.s l = new h$19("killUnits");
   static com.corrodinggames.rts.game.units.a.s m = new h$20("finishQueue");
   static com.corrodinggames.rts.game.units.a.s n = new h$21("nukeAt");
   static com.corrodinggames.rts.game.units.a.s o = new h$22("freezeAI");
   static com.corrodinggames.rts.game.units.a.s p = new h$23("changeAlliance");
   static com.corrodinggames.rts.game.units.a.s q = new h$2("startRecording");
   String r;
   static com.corrodinggames.rts.game.units.a.s s = new h$3("startReplayPlayback");
   static com.corrodinggames.rts.game.units.a.s t = new h$4("hideInterface");
   static com.corrodinggames.rts.game.units.a.s u = new h$5("freezeAllAI");
   static com.corrodinggames.rts.game.units.a.s v = new h$6("pauseGame");
   static com.corrodinggames.rts.game.units.a.s w = new h$7("slowGame");
   static com.corrodinggames.rts.game.units.a.s x = new h$8("fastForward");
   static com.corrodinggames.rts.game.units.a.s y = new h$9("search");
   static com.corrodinggames.rts.game.units.a.s z = new h$10("enableDebug");
   static com.corrodinggames.rts.game.units.a.s A = new h$11("enableAIDebug");
   static com.corrodinggames.rts.game.units.a.s B = new h$13("enableTriggerDebug");
   static com.corrodinggames.rts.game.units.a.s C = new h$14("clearSaveHistory");
   static ArrayList D;
   com.corrodinggames.rts.gameFramework.i.b E;
   o F;
   n G;
   String H;
   boolean I;
   String J;
   static com.corrodinggames.rts.game.units.a.b K = new h$16();

   public strictfp ar f() {
      return com.corrodinggames.rts.game.units.ar.Y;
   }

   public static strictfp boolean w() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      return var0.cb.i();
   }

   @Override
   public strictfp PointF[] b() {
      return this.a;
   }

   @Override
   public strictfp PointF[] e_() {
      return this.b;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e v() {
      return this.bX.k == -1 ? null : dN[this.bX.R()];
   }

   public static strictfp void K() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      g = var0.bO.a(R$drawable.icon_search);
   }

   @Override
   public strictfp boolean a(am var1) {
      return true;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d() {
      return this.bV ? com.corrodinggames.rts.game.units.e.b.b : com.corrodinggames.rts.game.units.e.b.d[this.bX.R()];
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e k() {
      return null;
   }

   @Override
   public strictfp com.corrodinggames.rts.gameFramework.m.e d(int var1) {
      return null;
   }

   @Override
   public strictfp boolean e() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      var1.bR.b(this.eo, this.ep, this.eq);
      this.M = com.corrodinggames.rts.game.units.e.b.b;
      this.S(0);
      this.bT = false;
      var1.bM.a(com.corrodinggames.rts.gameFramework.a.e.o, 0.8F, this.eo, this.ep);
      this.bq();
      return true;
   }

   public strictfp h(boolean var1) {
      super(var1);
      d = new Paint();
      d.a(40, 0, 255, 0);
      d.a(true);
      d.a(2.0F);
      d.a(Paint$Cap.b);
      e = new Paint();
      e.a(d);
      e.a(55, 255, 60, 60);
      f = new Paint();
      f.a(60, 255, 255, 255);
      this.E = null;
      this.F = com.corrodinggames.rts.game.units.o.a;
      this.G = com.corrodinggames.rts.game.units.n.a;
      this.I = true;
      this.T(20);
      this.U(20);
      this.cj = 10.0F;
      this.eo = -1000.0F;
      this.ep = -1000.0F;
      this.ck = this.cj;
      this.cv = 170000.0F;
      this.cu = this.cv;
      this.M = com.corrodinggames.rts.game.units.e.b.b;

      for (int var2 = 0; var2 < this.a.length; var2++) {
         this.a[var2] = new PointF();
         this.b[var2] = new PointF();
      }
   }

   public static strictfp void a(float var0, d var1) {
      y var2 = (y)var1;
      PointF[] var3 = var1.b();
      PointF[] var4 = var1.e_();
      am var5 = var2.X();
      var2.aN = var5 != null;
      if (var5 != null) {
         for (int var6 = 0; var6 < var3.length; var6++) {
            PointF var7 = var3[var6];
            PointF var8 = var4[var6];
            var7.a = com.corrodinggames.rts.gameFramework.f.a(var7.a, var8.a, 0.1F * var0);
            var7.b = com.corrodinggames.rts.gameFramework.f.a(var7.b, var8.b, 0.1F * var0);
            var7.a = var7.a + (var8.a - var7.a) * 0.04F * var0;
            var7.b = var7.b + (var8.b - var7.b) * 0.04F * var0;
            float var9 = var5.cj * 0.75F;
            if (com.corrodinggames.rts.gameFramework.f.c(var7.a - var8.a) < 1.0F) {
               var8.a = com.corrodinggames.rts.gameFramework.f.d(-var9, var9);
            }

            if (com.corrodinggames.rts.gameFramework.f.c(var7.b - var8.b) < 1.0F) {
               var8.b = com.corrodinggames.rts.gameFramework.f.d(-var9, var9);
            }
         }
      } else if (var3[0].a != 0.0F || var3[0].b != 0.0F) {
         for (int var10 = 0; var10 < var3.length; var10++) {
            PointF var11 = var3[var10];
            PointF var12 = var4[var10];
            var11.a = 0.0F;
            var11.b = 0.0F;
            var12.a = 0.0F;
            var12.b = 0.0F;
         }
      }
   }

   @Override
   public strictfp void a(float var1) {
      if (var1 < 0.3F) {
         var1 = 0.3F;
      }

      if (this.ax && this.bX.b()) {
         for (int var2 = 0; var2 < com.corrodinggames.rts.game.n.c; var2++) {
            com.corrodinggames.rts.game.n var3 = com.corrodinggames.rts.game.n.k(var2);
            if (var3 != null && !var3.b()) {
               this.e(var3);
               break;
            }
         }
      }

      super.a(var1);
      if (!this.bV) {
         a(var1, this);
      }

      this.cu = this.cv;
   }

   @Override
   public strictfp void a(float var1, boolean var2) {
      if (!this.bV) {
      }
   }

   @Override
   public strictfp float e(int var1) {
      return 0.0F;
   }

   @Override
   public strictfp float f(int var1) {
      return 0.0F;
   }

   @Override
   public strictfp boolean c(float var1) {
      if (!super.c(var1)) {
         return false;
      }

      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      return true;
   }

   @Override
   public strictfp void a(am var1, int var2) {
   }

   @Override
   public strictfp boolean b_() {
      return false;
   }

   @Override
   public strictfp int y() {
      return 850000;
   }

   @Override
   public strictfp float b(am var1) {
      return 1.0E7F;
   }

   @Override
   public strictfp float c(am var1) {
      return 1.0E7F;
   }

   @Override
   public strictfp float m() {
      return 30.0F;
   }

   @Override
   public strictfp float b(int var1) {
      return 100.0F;
   }

   @Override
   public strictfp float z() {
      return 0.0F;
   }

   @Override
   public strictfp float A() {
      return 9.8F;
   }

   @Override
   public strictfp float B() {
      return 9.35F;
   }

   @Override
   public strictfp float c(int var1) {
      return 99.0F;
   }

   @Override
   public strictfp boolean l() {
      return false;
   }

   @Override
   public strictfp float C() {
      return 0.04F;
   }

   @Override
   public strictfp float D() {
      return 0.1F;
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1, boolean var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (var1 instanceof k) {
         k var4 = (k)var1;
         boolean var5 = true;
         if (var2) {
            var5 = !var5;
         }

         if (var4.a) {
            var5 = !var5;
         }

         if (var5) {
            com.corrodinggames.rts.game.n var6 = null;

            for (int var7 = this.bX.k + 1; var7 < com.corrodinggames.rts.game.n.c; var7++) {
               com.corrodinggames.rts.game.n var8 = com.corrodinggames.rts.game.n.k(var7);
               if (var8 != null && !var8.b()) {
                  var6 = var8;
                  break;
               }
            }

            if (var6 == null && this.bX.k < 4) {
               var6 = com.corrodinggames.rts.game.n.k(this.bX.k + 1);
               if (var6 == null) {
                  com.corrodinggames.rts.gameFramework.l.e("Sandbox adding new team:" + this.bX.k);
                  com.corrodinggames.rts.game.a.a var18 = new com.corrodinggames.rts.game.a.a(this.bX.k + 1);
                  var6 = var18;
                  var6.r = 1;
                  var6.F = true;
                  var6.G = true;
                  if (!this.c) {
                     var18.bG = 0.0F;
                  } else {
                     var18.bG = Float.MAX_VALUE;
                  }
               }
            }

            if (var6 == null) {
               for (int var19 = 0; var19 < com.corrodinggames.rts.game.n.c; var19++) {
                  com.corrodinggames.rts.game.n var24 = com.corrodinggames.rts.game.n.k(var19);
                  if (var24 != null && !var24.b()) {
                     var6 = var24;
                     break;
                  }
               }
            }

            if (var6 != null) {
               this.e(var6);
               if (!var3.cb.j()) {
                  var3.bs = var6;
               }
            }
         } else {
            com.corrodinggames.rts.game.n var16 = null;

            for (int var20 = this.bX.k - 1; var20 >= 0; var20--) {
               com.corrodinggames.rts.game.n var25 = com.corrodinggames.rts.game.n.k(var20);
               if (var25 != null && !var25.b()) {
                  var16 = var25;
                  break;
               }
            }

            if (var16 == null) {
               for (int var21 = com.corrodinggames.rts.game.n.c - 1; var21 >= 0; var21--) {
                  com.corrodinggames.rts.game.n var26 = com.corrodinggames.rts.game.n.k(var21);
                  if (var26 != null && !var26.b()) {
                     var16 = var26;
                     break;
                  }
               }
            }

            if (var16 != null) {
               this.e(var16);
               if (!var3.cb.j()) {
                  var3.bs = var16;
               }
            }
         }
      }

      if (var1 instanceof j) {
         j var12 = (j)var1;
         boolean var14 = true;
         if (var2) {
            var14 = !var14;
         }

         if (var12.a) {
            var14 = !var14;
         }

         ArrayList var17 = var3.bZ.j();
         if (var17.size() == 0) {
            this.E = null;
         } else if (var14) {
            if (this.E == null) {
               this.E = (com.corrodinggames.rts.gameFramework.i.b)var17.get(0);
            } else {
               com.corrodinggames.rts.gameFramework.i.b var22 = null;
               boolean var27 = false;

               for (com.corrodinggames.rts.gameFramework.i.b var10 : var17) {
                  if (var27) {
                     var22 = var10;
                     break;
                  }

                  if (var10 == this.E) {
                     var27 = true;
                  }
               }

               this.E = var22;
            }
         } else if (this.E == null) {
            this.E = (com.corrodinggames.rts.gameFramework.i.b)var17.get(var17.size() - 1);
         } else {
            com.corrodinggames.rts.gameFramework.i.b var23 = null;
            boolean var28 = false;
            ArrayList var29 = new ArrayList();
            var29.addAll(var17);
            Collections.reverse(var29);

            for (com.corrodinggames.rts.gameFramework.i.b var11 : var29) {
               if (var28) {
                  var23 = var11;
                  break;
               }

               if (var11 == this.E) {
                  var28 = true;
               }
            }

            this.E = var23;
         }
      }

      if (var1 instanceof l) {
         l var13 = (l)var1;
         boolean var15 = true;
         if (var2) {
            var15 = !var15;
         }

         if (var13.a) {
            var15 = !var15;
         }

         this.F = this.F.a(!var15);
      }

      if (var1 instanceof i) {
         this.bX.d(10000.0F);
      }

      if (var1 instanceof m) {
         ((m)var1).n();
      }
   }

   static strictfp h L() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      return var0.bS.i();
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.a.s var1, boolean var2, PointF var3, am var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      if (var1 instanceof com.corrodinggames.rts.game.units.a.h) {
         var1 = ((com.corrodinggames.rts.game.units.a.h)var1).q_();
      }

      if (var1 == h) {
         if (w()) {
            com.corrodinggames.rts.gameFramework.l.b("Not reloading units: Need to keep network sync");
            var5.bS.b("Not reloading units: Need to keep network sync");
            return;
         }

         if (var2) {
            return;
         }

         if (var5.bZ.h() == 0) {
            var5.bS.b("No custom units to reload");
            return;
         }

         com.corrodinggames.rts.gameFramework.l.e("Reload units requested");
         var5.bZ.a(true, false);

         for (com.corrodinggames.rts.game.n var7 : com.corrodinggames.rts.game.n.c()) {
            if (var7 instanceof com.corrodinggames.rts.game.a.a) {
               ((com.corrodinggames.rts.game.a.a)var7).al();
            }
         }

         var5.bS.b("All custom unit files reloaded");
      }

      if (var1 == i) {
         if (w()) {
            com.corrodinggames.rts.gameFramework.l.b("Not reloading units: Need to keep network sync");
            return;
         }

         if (var2) {
            return;
         }

         if (var5.bZ.h() == 0) {
            var5.bS.b("No custom units to reload");
            return;
         }

         com.corrodinggames.rts.gameFramework.l.e("Reload active only requested");
         var5.bZ.a(true, true);

         for (com.corrodinggames.rts.game.n var22 : com.corrodinggames.rts.game.n.c()) {
            if (var22 instanceof com.corrodinggames.rts.game.a.a) {
               ((com.corrodinggames.rts.game.a.a)var22).al();
            }
         }

         int var14 = com.corrodinggames.rts.game.units.custom.ag.d;
         short var23 = 100;
         String var8 = "Quick reloaded changed data for " + var14 + " units active on map.";
         if (var5.bQ.liveReloading && var14 == 0) {
            var8 = var8 + " (Note: Live reloading is currently enabled, so changed units may have already be reloaded)";
            var23 = 170;
         }

         var5.bS.a(var8, var23);
      }

      if (var1 != k && var1 != l && var1 != j) {
         if (var1 == n) {
            if (var2) {
               return;
            }

            com.corrodinggames.rts.game.f var16 = com.corrodinggames.rts.game.units.d.q.a(this, var3.a, var3.b, var3.a, var3.b);
            if (var16 != null) {
               var16.eq = 100.0F;
               var16.j = null;
            }
         }

         if (var1 == m) {
            if (!var2) {
               for (com.corrodinggames.rts.gameFramework.w var27 : com.corrodinggames.rts.game.units.am.bF()) {
                  if (var27 instanceof y
                     && var27 instanceof com.corrodinggames.rts.game.units.d.l
                     && com.corrodinggames.rts.gameFramework.f.a(var27.eo, var27.ep, var3.a, var3.b) < 2500.0F) {
                     com.corrodinggames.rts.game.units.d.l var31 = (com.corrodinggames.rts.game.units.d.l)var27;
                     var31.dz();
                  }
               }
            }
         } else {
            if (var1 == o) {
               com.corrodinggames.rts.game.n var17 = this.bX;
               if (var17 instanceof com.corrodinggames.rts.game.a.a) {
                  com.corrodinggames.rts.game.a.a var25 = (com.corrodinggames.rts.game.a.a)var17;
                  if (var25.bG > 0.0F) {
                     var25.bG = 0.0F;
                  } else {
                     var25.bG = 10800.0F;
                  }
               }
            }

            if (var1 == p) {
               com.corrodinggames.rts.game.n var18 = this.bX;
               var18.r++;
               if (var18.r > 4) {
                  var18.r = 0;
               }
            }

            if (var1 == u) {
               boolean var19 = false;
               boolean var26 = false;

               for (com.corrodinggames.rts.game.n var32 : com.corrodinggames.rts.game.n.c()) {
                  if (var32 instanceof com.corrodinggames.rts.game.a.a) {
                     com.corrodinggames.rts.game.a.a var33 = (com.corrodinggames.rts.game.a.a)var32;
                     if (var33.bG > 0.0F) {
                        var19 = true;
                     }

                     var26 = true;
                  }
               }

               boolean var30 = !var19;
               if (!var26) {
                  var30 = !this.c;
               }

               this.c = var30;
               this.M();
            }

            if (var1 == v) {
            }

            if (var1 == w) {
            }

            if (var1 == x) {
            }

            if (var1 == z) {
               var5.bl = !var5.bl;
            }

            if (var1 == A) {
               com.corrodinggames.rts.game.a.a.as = !com.corrodinggames.rts.game.a.a.as;
            }

            if (var1 == B) {
               var5.bn = !var5.bn;
            }

            if (var1 == C) {
               var5.bY.a();
            }

            if (var1 instanceof q) {
               q var20 = (q)var1;
               com.corrodinggames.rts.game.units.p.a(var20.a, var3);
            }

            super.a(var1, var2, var3, var4);
         }
      } else {
         int var15 = 0;
         if (!var2) {
            for (am var28 : com.corrodinggames.rts.game.units.am.bF()) {
               if (var28 instanceof am) {
                  am var9 = var28;
                  if (com.corrodinggames.rts.gameFramework.f.a(var28.eo, var28.ep, var3.a, var3.b) < 2500.0F) {
                     if (var1 == k) {
                        if (var9.cN == null && var9.cO == null) {
                           var9.ci();
                           if (var9 instanceof y && var9.bI()) {
                              var5.bU.a((y)var9);
                           }
                        }
                     } else if (var1 == l) {
                        if (var9.cN == null && var9.cO == null) {
                           var9.cu = -1.0F;
                        }
                     } else if (var1 == j) {
                        if (var15 > 4) {
                           break;
                        }

                        if (!var9.bI() && !(var9 instanceof al) && !var9.bV && var9.cN == null && var9.cO == null) {
                           var15++;
                           as var10 = var9.r();

                           for (int var11 = -25; var11 < 25; var11++) {
                              am var12 = var10.a();
                              var12.eo = var9.eo + var11 * 0.5F + 1.0F;
                              var12.ep = var9.ep + var11 * 0.5F + 1.0F;
                              var12.b(var9.bX);
                              com.corrodinggames.rts.game.n.c(var12);
                              var12.cg = com.corrodinggames.rts.gameFramework.f.a(var9, -180, 180, 25 + var11);
                              if (var12 instanceof y) {
                                 ((y)var12).ay = true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public strictfp void M() {
      for (com.corrodinggames.rts.game.n var2 : com.corrodinggames.rts.game.n.c()) {
         if (var2 instanceof com.corrodinggames.rts.game.a.a) {
            com.corrodinggames.rts.game.a.a var3 = (com.corrodinggames.rts.game.a.a)var2;
            if (!this.c) {
               var3.bG = 0.0F;
            } else {
               var3.bG = Float.MAX_VALUE;
            }
         }
      }
   }

   public static strictfp boolean a(com.corrodinggames.rts.game.units.a.s var0, am var1) {
      if (var0 instanceof com.corrodinggames.rts.game.units.a.h) {
         var0 = ((com.corrodinggames.rts.game.units.a.h)var0).q_();
      }

      if (var0 == o) {
         return true;
      } else if (var0 == w) {
         return true;
      } else if (var0 == x) {
         return true;
      } else if (var0 == m) {
         return true;
      } else if (var0 == k) {
         return true;
      } else if (var0 == j) {
         return true;
      } else if (var0 == z) {
         return true;
      } else if (var0 == p) {
         return true;
      } else if (var0 == q) {
         return true;
      } else if (var0 == s) {
         return true;
      } else if (var0 == t) {
         return true;
      } else {
         return var0 == B ? true : var0 == C;
      }
   }

   public static strictfp void a(ArrayList var0, int var1) {
      if (var1 == 1) {
         D = new ArrayList();
         D.add(new k(true, false));
         D.add(new k(true, true));
         D.add(new k(false, false));
         D.add(new m(true, false));
         m var2 = new m(true, true);
         D.add(var2);
         D.add(new m(false, false));
         D.add(new j(true, false));
         D.add(new j(true, true));
         D.add(new j(false, false));
         D.add(new l(true, false));
         D.add(new l(true, true));
         D.add(new l(false, false));
         D.add(new q(com.corrodinggames.rts.game.units.r.a));
         D.add(new q(com.corrodinggames.rts.game.units.r.b));
         D.add(new q(com.corrodinggames.rts.game.units.r.c));
         D.add(new q(com.corrodinggames.rts.game.units.r.d));
         ArrayList var3 = new ArrayList();
         var3.add(new i());
         var3.add(y);
         var3.add(h);
         var3.add(i);
         var3.add(k);
         var3.add(j);
         var3.add(l);
         var3.add(n);
         var3.add(m);
         var3.add(u);
         var3.add(v);
         var3.add(w);
         var3.add(x);
         var3.add(z);
         var3.add(p);
         var3.add(q);
         var3.add(s);
         var3.add(t);
         if (com.corrodinggames.rts.gameFramework.l.at) {
            var3.add(A);
         }

         var3.add(B);
         var3.add(C);

         for (com.corrodinggames.rts.game.units.a.s var5 : var3) {
            boolean var6 = true;
            com.corrodinggames.rts.game.units.a.h var7 = new com.corrodinggames.rts.game.units.a.h(var5, K, var6);
            D.add(var7);
         }

         ArrayList var12 = new ArrayList();
         var12.addAll(com.corrodinggames.rts.game.units.ar.ae);
         Collections.sort(var12, new h$15());
         Iterator var13 = var12.iterator();

         while (true) {
            as var14;
            while (true) {
               if (!var13.hasNext()) {
                  return;
               }

               var14 = (as)var13.next();
               if (var14 != com.corrodinggames.rts.game.units.ar.I
                  && !var14.i().equals("test_tank")
                  && !var14.i().equals("missing")
                  && var14 != com.corrodinggames.rts.game.units.ar.v
                  && var14 != com.corrodinggames.rts.game.units.ar.q
                  && var14 != com.corrodinggames.rts.game.units.ar.R
                  && var14 != com.corrodinggames.rts.game.units.ar.H
                  && var14 != com.corrodinggames.rts.game.units.ar.W
                  && var14 != com.corrodinggames.rts.game.units.ar.X
                  && var14 != com.corrodinggames.rts.game.units.ar.Y
                  && var14 != com.corrodinggames.rts.game.units.ar.Z
                  && var14 != com.corrodinggames.rts.game.units.ar.N) {
                  am var15 = com.corrodinggames.rts.game.units.am.c(var14);
                  if (var15 instanceof y) {
                     if (!(var14 instanceof com.corrodinggames.rts.game.units.custom.l)) {
                        break;
                     }

                     com.corrodinggames.rts.game.units.custom.l var8 = (com.corrodinggames.rts.game.units.custom.l)var14;
                     if (var8.aF) {
                        break;
                     }
                  }
               }
            }

            com.corrodinggames.rts.game.units.a.v var16 = new com.corrodinggames.rts.game.units.a.v(var14, 1, null);
            com.corrodinggames.rts.game.units.a.h var17 = new com.corrodinggames.rts.game.units.a.h(var16, K);
            boolean var9 = false;

            for (com.corrodinggames.rts.game.units.a.s var11 : D) {
               if (var11.equals(var17)) {
                  var9 = true;
               }
            }

            if (!var9) {
               D.add(var17);
            }
         }
      }
   }

   @Override
   public strictfp ArrayList N() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return D;
   }

   @Override
   public strictfp boolean E() {
      return true;
   }

   @Override
   public strictfp float g(int var1) {
      return 10.0F;
   }

   @Override
   public strictfp boolean F() {
      return com.corrodinggames.rts.gameFramework.l.B().bQ.renderExtraShadows && !this.bV;
   }

   @Override
   public strictfp float G() {
      return 1.0F;
   }

   @Override
   public strictfp float H() {
      return 1.0F;
   }

   @Override
   public strictfp boolean u() {
      return true;
   }

   @Override
   public strictfp boolean I() {
      return false;
   }

   @Override
   public strictfp boolean d(am var1) {
      return false;
   }

   @Override
   public strictfp boolean J() {
      return true;
   }

   @Override
   public strictfp float a(am var1, float var2, com.corrodinggames.rts.game.f var3) {
      var2 = 0.0F;
      return super.a(var1, var2, var3);
   }

   @Override
   public strictfp void O() {
   }

   @Override
   public strictfp boolean P() {
      return true;
   }

   public strictfp void a(h var1) {
      this.r = var1.r;
      this.c = var1.c;
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.gameFramework.j.as var1) {
      var1.c(1);
      var1.a(this.G);
      var1.b(this.H);
      super.a(var1);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.gameFramework.j.k var1) {
      byte var2 = var1.d();
      this.G = (n)var1.b(n.class);
      if (this.G == null) {
         this.G = com.corrodinggames.rts.game.units.n.a;
      }

      if (var2 >= 1) {
         this.H = var1.j();
      }

      super.a(var1);
   }
}

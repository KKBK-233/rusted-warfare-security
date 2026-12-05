package com.corrodinggames.rts.game;

import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.af;
import com.corrodinggames.rts.game.units.custom.ay;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.game.units.custom.z;
import com.corrodinggames.rts.gameFramework.az;
import com.corrodinggames.rts.gameFramework.w;
import com.corrodinggames.rts.gameFramework.j.as;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.utility.ai;

public class f extends az {
   public static final com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();
   private static final f bm = new f(true);
   static com.corrodinggames.rts.gameFramework.m.e b = null;
   static com.corrodinggames.rts.gameFramework.m.e c = null;
   static com.corrodinggames.rts.gameFramework.m.e d = null;
   static final Rect e = new Rect();
   static final RectF f = new RectF();
   public g g = com.corrodinggames.rts.game.g.a;
   public float h;
   public float i;
   public am j;
   public short k = -1;
   public am l;
   public boolean m;
   public float n;
   public float o;
   public float p;
   public f q;
   public float r = -1.0F;
   public float s = 0.1F;
   public float t;
   public float u;
   public float v;
   public float w;
   public float x = 2.0F;
   public float y = -1.0F;
   public boolean z = true;
   public boolean A;
   public boolean B;
   public boolean C;
   public boolean D;
   public boolean E;
   public float F;
   public boolean G;
   public float H = 1.0F;
   public float I;
   public float J;
   public float K;
   public float L;
   public boolean M;
   public float N;
   public float[] O;
   public short P = -1;
   public short Q = -1;
   public short R = 0;
   public boolean S = true;
   public boolean T;
   public float U;
   public boolean V = false;
   public float W = 0.0F;
   public float X = 0.0F;
   public float Y;
   public float Z;
   public boolean aa;
   public boolean ab = false;
   public boolean ac = false;
   public boolean ad = false;
   public boolean ae = true;
   public boolean af;
   public float ag;
   public float ah;
   public float ai = 1.0F;
   public float aj = 1.0F;
   public float ak = 1.0F;
   public float al = 1.0F;
   public float am = 1.0F;
   public float an;
   public boolean ao;
   public com.corrodinggames.rts.gameFramework.utility.m ap;
   static final int aq = Color.a(255, 255, 255, 255);
   public int ar = aq;
   public boolean as;
   public boolean at;
   public w au;
   public int av = -1;
   public float aw;
   public float ax;
   public float ay;
   public float az;
   public float aA;
   public boolean aB;
   public boolean aC;
   public int aD;
   public com.corrodinggames.rts.game.units.custom.h aE;
   public float aF;
   public boolean aG;
   public boolean aH;
   public float aI = 40.0F;
   public float aJ = 60.0F;
   public boolean aK = false;
   public float aL = 2.0F;
   public boolean aM;
   public float aN;
   public float aO;
   public com.corrodinggames.rts.gameFramework.d.e aP;
   public boolean aQ;
   public boolean aR = true;
   private boolean bn;
   public boolean aS;
   public float aT = 0.0F;
   public boolean aU;
   float aV;
   float aW;
   float aX;
   public boolean aY;
   public boolean aZ;
   public static final ag ba = new ag();
   public static final Paint bb = new Paint();
   public static final Paint bc = new ag();
   public static final Paint bd = new Paint();
   public static final Paint be = new Paint();
   public static final Paint bf = new Paint();
   public static final Paint bg = new Paint();
   public static final Paint bh = new Paint();
   public static final com.corrodinggames.rts.gameFramework.utility.u bi = new com.corrodinggames.rts.gameFramework.utility.u();
   public ag bj;
   public static ag bk = null;
   public static int bl = 0;

   public strictfp f(boolean var1) {
      super(var1);
      if (!var1) {
         a.add(this);
      }
   }

   @Override
   public strictfp void a() {
      a.remove(this);
      super.a();
   }

   public static strictfp f a(f var0) {
      f var1 = bm;
      var1.aD = -1;
      if (var0 == null) {
         var1.am = 1.0F;
         var1.ak = 1.0F;
         var1.al = 1.0F;
         var1.an = 0.0F;
      } else {
         var1.am = var0.am;
         var1.ak = var0.ak;
         var1.al = var0.al;
         var1.an = var0.an;
      }

      return var1;
   }

   public strictfp void a(am var1, float var2, float var3, float var4) {
      this.j = var1;
      this.eo = var2;
      this.ep = var3;
      this.eq = var4;
      this.bn = false;
      this.V = false;
   }

   public strictfp void b() {
      if (this.D) {
         com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
         com.corrodinggames.rts.gameFramework.d.e var2 = var1.bR.d(this.eo, this.ep, this.eq, 0);
         if (var2 != null) {
            var2.G = 0.7F;
            var2.F = 2.1F;
            var2.ar = 2;
            var2.V = 90.0F;
            var2.W = var2.V;
         }

         var1.bM.a(com.corrodinggames.rts.gameFramework.a.e.p, 0.8F, this.eo, this.ep);
      }

      this.a();
   }

   @Override
   public strictfp void a(as var1) {
      var1.a(this.h);
      var1.a(this.j);
      var1.a(this.l);
      var1.a(this.t);
      var1.a(99);
      var1.a(this.A);
      var1.a(this.B);
      var1.a(this.S);
      var1.a(this.T);
      var1.a(this.U);
      var1.a(this.Y);
      var1.a(this.Z);
      var1.a(this.ar);
      var1.a(this.aH);
      var1.a(this.aI);
      var1.a(this.aJ);
      var1.a(this.aK);
      var1.a(this.aL);
      var1.a(this.aM);
      var1.a(this.aN);
      var1.a(this.aQ);
      var1.a(this.aR);
      var1.a(this.bn);
      var1.a(this.aS);
      var1.a(this.M);
      var1.a(this.P);
      var1.a(this.r);
      var1.a(this.s);
      var1.a(this.as);
      var1.a(this.at);
      var1.a(this.az);
      var1.a(this.aA);
      var1.a(this.aB);
      var1.a(this.aC);
      var1.a(false);
      var1.a(0.0F);
      var1.a(0.0F);
      var1.a(this.E);
      var1.a(this.F);
      var1.a(this.J);
      var1.a(this.K);
      var1.a(this.L);
      var1.a(this.m);
      var1.a(this.n);
      var1.a(this.o);
      var1.a(this.C);
      var1.a(this.D);
      var1.a(this.q);
      var1.a(this.aV);
      var1.a(this.aW);
      var1.a(this.aX);
      var1.a(this.V);
      var1.a(this.W);
      var1.a(this.X);
      var1.a(this.aU);
      var1.a(this.R);
      var1.a(this.ao);
      var1.a(this.ap);
      var1.a(this.Q);
      var1.a(this.x);
      var1.a(this.aa);
      var1.a(this.ad);
      var1.a(this.G);
      var1.a(this.H);
      var1.a(this.ae);
      var1.a(this.aG);
      var1.a(this.z);
      var1.a(this.y);
      var1.a(this.aO);
      var1.a(this.i);
      var1.a(this.aY);
      var1.a(this.af);
      var1.a(this.ag);
      var1.a(this.ah);
      var1.a(this.ai);
      var1.a(this.aj);
      var1.a(0);
      var1.a(0.0F);
      var1.a(0.0F);
      var1.a((com.corrodinggames.rts.game.units.as)null);
      var1.a(0);
      var1.a(false);
      com.corrodinggames.rts.game.units.custom.g.a(this.aE, var1);
      var1.a(this.ak);
      var1.a(this.al);
      var1.a(this.ab);
      var1.a(this.ac);
      var1.a(this.an);
      var1.a(false);
      com.corrodinggames.rts.game.g.a(this.g, var1);
      boolean var2 = this.au != null && !this.au.ej;
      var1.a(var2);
      if (var2) {
         var1.a(this.au);
         var1.a(this.aw);
         var1.a(this.ax);
         var1.a(this.ay);
      }

      var1.a(this.k);
      var1.a(this.aD);
      var1.a(this.am);
      var1.a(this.p);
      var1.a(this.av);
      super.a(var1);
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.gameFramework.j.k var1) {
      this.h = var1.g();
      this.j = var1.o();
      this.l = var1.a(com.corrodinggames.rts.gameFramework.j.m.a);
      this.t = var1.g();
      this.x = var1.f();
      this.A = var1.e();
      this.B = var1.e();
      this.S = var1.e();
      this.T = var1.e();
      this.U = var1.g();
      this.Y = var1.g();
      this.Z = var1.g();
      this.ar = var1.f();
      this.aH = var1.e();
      this.aI = var1.g();
      this.aJ = var1.g();
      this.aK = var1.e();
      this.aL = var1.g();
      this.aM = var1.e();
      this.aN = var1.g();
      this.aQ = var1.e();
      this.aR = var1.e();
      this.bn = var1.e();
      if (var1.b() >= 7) {
         this.aS = var1.e();
      }

      if (var1.b() >= 13) {
         this.M = var1.e();
         this.P = var1.v();
      }

      if (var1.b() >= 16) {
         this.r = var1.g();
         this.s = var1.g();
      }

      if (var1.b() >= 17) {
         this.as = var1.e();
         this.at = var1.e();
         this.az = var1.g();
         this.aA = var1.g();
         this.aB = var1.e();
         this.aC = var1.e();
      }

      if (var1.b() >= 18) {
         var1.e();
         var1.g();
         var1.g();
      }

      if (var1.b() >= 28) {
         this.E = var1.e();
         this.F = var1.g();
         this.J = var1.g();
         this.K = var1.g();
         this.L = var1.g();
      }

      if (var1.b() >= 29) {
         this.m = var1.e();
         this.n = var1.g();
         this.o = var1.g();
         this.C = var1.e();
         this.D = var1.e();
         this.q = (f)var1.a(f.class);
         this.aV = var1.g();
         this.aW = var1.g();
         this.aX = var1.g();
         this.V = var1.e();
         this.W = var1.g();
         this.X = var1.g();
         this.aU = var1.e();
         this.R = var1.v();
         this.ao = var1.e();
         com.corrodinggames.rts.gameFramework.utility.m var2 = new com.corrodinggames.rts.gameFramework.utility.m();
         var1.a(var2, am.class);
         if (var2.size() > 0) {
            this.ap = var2;
         }

         this.Q = var1.v();
      }

      if (var1.b() >= 35) {
         this.x = var1.g();
         this.aa = var1.e();
         this.ad = var1.e();
         this.G = var1.e();
      }

      if (var1.b() >= 38) {
         this.H = var1.g();
      }

      if (var1.b() >= 39) {
         this.ae = var1.e();
      }

      if (var1.b() >= 41) {
         this.aG = var1.e();
      }

      if (var1.b() >= 43) {
         this.z = var1.e();
         this.y = var1.g();
      }

      if (var1.b() >= 44) {
         this.aO = var1.g();
      }

      if (var1.b() >= 47) {
         this.i = var1.g();
      }

      if (var1.b() >= 48) {
         this.aY = var1.e();
      }

      if (var1.b() >= 59) {
         this.af = var1.e();
         this.ag = var1.g();
         this.ah = var1.g();
         this.ai = var1.g();
      }

      if (var1.b() >= 60) {
         this.aj = var1.g();
         var1.f();
         var1.g();
         var1.g();
      }

      if (var1.b() >= 62) {
         var1.q();
         var1.f();
         var1.e();
      }

      if (var1.b() >= 63) {
         this.aE = com.corrodinggames.rts.game.units.custom.g.a(var1);
      }

      if (var1.b() >= 64) {
         this.ak = var1.g();
         this.al = var1.g();
      }

      if (var1.b() >= 66) {
         this.ab = var1.e();
         this.ac = var1.e();
      }

      if (var1.b() >= 67 && var1.b() < 78) {
         bp.a(var1, true);
      }

      if (var1.b() >= 68) {
         this.an = var1.g();
      }

      if (var1.b() >= 77) {
         var1.e();
      }

      if (var1.b() >= 78) {
         this.g = com.corrodinggames.rts.game.g.a(var1);
      }

      if (var1.b() >= 81) {
         boolean var3 = var1.e();
         if (var3) {
            this.au = var1.a(w.class);
            this.aw = var1.g();
            this.ax = var1.g();
            this.ay = var1.g();
         }
      }

      if (var1.b() >= 83) {
         this.k = var1.v();
         this.aD = var1.f();
      }

      if (var1.b() >= 88) {
         this.am = var1.g();
      }

      if (var1.b() >= 89) {
         this.p = var1.g();
         this.av = var1.f();
      }

      super.a(var1);
   }

   public static strictfp void c() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      b = var0.bO.a(R$drawable.projectiles);
      c = var0.bO.a(R$drawable.projectiles2);
      d = var0.bO.a(R$drawable.projectiles_large);
   }

   public strictfp void d() {
      this.aS = true;
   }

   public static strictfp f a(am var0, float var1, float var2) {
      f var3 = new f(false);
      var3.j = var0;
      var3.eo = var1;
      var3.ep = var2;
      var3.ar = Color.a(255, 100, 30, 30);
      var3.en = var0.en + 1;
      var3.em = 4;
      return var3;
   }

   public static strictfp f a(am var0, float var1, float var2, float var3, int var4) {
      f var5 = a(var0, var1, var2);
      var5.eq = var3;
      var5.k = (short)var4;
      var5.I = com.corrodinggames.rts.gameFramework.f.b(var0, 0.0F, 1.0F, var0.bC);
      var0.bC++;
      return var5;
   }

   public strictfp void a(am var1) {
      if (this.ag != 0.0F || this.ah != 0.0F) {
         if (var1.bI()) {
            return;
         }

         float var2 = com.corrodinggames.rts.gameFramework.f.a(this.aV, this.aW, var1.eo, var1.ep);
         float var3;
         if (var2 > 100.0F) {
            var3 = com.corrodinggames.rts.gameFramework.f.d(this.aV, this.aW, var1.eo, var1.ep);
         } else {
            var3 = this.az;
         }

         float var4 = this.ah;
         var4 += this.ag / var1.bN();
         var1.cc = var1.cc + com.corrodinggames.rts.gameFramework.f.k(var3) * var4;
         var1.cd = var1.cd + com.corrodinggames.rts.gameFramework.f.j(var3) * var4;
      }
   }

   public static strictfp void a(am var0, am var1, float var2, f var3, boolean var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      if (var5.bw && var2 > 0.0F) {
         var2 = 0.0F;
      }

      if (var1 != null && !var1.bV) {
         if (var3 != null && var3.g.bc && var0 != null) {
            var1.e(var0.bX);
         }

         if (var3 != null) {
            if (var3.ai != 1.0F && var1.bI()) {
               var2 *= var3.ai;
            }

            if (var3.aj != 1.0F && var1.i()) {
               var2 *= var3.aj;
            }
         }

         if (var2 < 0.0F) {
            float var9 = var1.b(var0, -var2, var3);
         } else {
            boolean var6 = !var1.bV && var1.cu > 0.0F;
            float var7 = var1.a(var0, var2, var3);
            float var8 = var2;
            if (var1.J()) {
               var8 = 0.0F;
            }

            if (var8 > 0.0F) {
               var5.bY.a(var0, var1, var8);
            }

            if (var0 != null) {
               var0.cV += var8;
               if (var6 && (var1.bV || var1.cu < 0.0F)) {
                  var0.cU++;
                  var0.a(com.corrodinggames.rts.game.units.custom.af.d, var1);
               }
            }
         }

         if (var3 != null && !var1.bV) {
            float var10 = var1.bQ();
            if (var10 != -1.0F) {
               float var11 = 100.0F;
               float var13 = com.corrodinggames.rts.gameFramework.f.d(var3.eo, var3.ep, var1.eo, var1.ep);
               var11 /= var10;
               var1.cc = var1.cc + com.corrodinggames.rts.gameFramework.f.k(var13) * var11;
               var1.cd = var1.cd + com.corrodinggames.rts.gameFramework.f.j(var13) * var11;
            }
         }
      }
   }

   public strictfp float e() {
      float var1 = 1.0F;
      if (this.J < this.F) {
         var1 = this.J / this.F;
      }

      return var1;
   }

   @Override
   public strictfp void a(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.aS) {
         this.a();
      }

      if (this.l == null && !this.aC) {
         this.a();
      } else {
         if (this.i > 0.0F) {
            this.i = com.corrodinggames.rts.gameFramework.f.a(this.i, var1);
            if (this.i > 0.0F) {
               return;
            }
         }

         g var3 = this.g;
         if (this.i == 0.0F) {
            this.i = -1.0F;
            if (var3.al != null) {
               Object var4 = null;
               boolean var5 = false;
               am var6 = this.j;
               f var7 = this;
               Object var8 = null;
               var3.al.a(this.eo, this.ep, this.eq, this.az, var6, (com.corrodinggames.rts.gameFramework.utility.m)var4, var5, this.aD + 1, var7, (am)var8);
            }
         }

         this.h = com.corrodinggames.rts.gameFramework.f.a(this.h, var1);
         boolean var28 = false;
         if (this.aG) {
            if (this.l == null) {
               var28 = true;
            } else if (this.l.bV) {
               var28 = true;
            }
         }

         if (var28) {
            this.a(var3.ax, var3.ay, null);
         }

         if (var3.az) {
            this.aF = com.corrodinggames.rts.gameFramework.f.a(this.aF, var1);
            if (this.aF == 0.0F) {
               this.aF = var3.aA;
               var28 = true;
               this.a(var3.aB, var3.aC, var3.aD);
            }
         }

         if (var3.R != 0.0F || var3.S != 0.0F) {
            float var30 = var3.R;
            if (this.l != null) {
               var30 += this.l.cj * var3.S;
            }

            this.K = com.corrodinggames.rts.gameFramework.f.j((360.0F * this.I + this.J * 1.0F) % 360.0F) * var30;
            this.L = com.corrodinggames.rts.gameFramework.f.j((360.0F * this.I + this.J * 1.5F) % 360.0F) * var30;
         }

         if (this.E && this.l != null) {
            this.K = com.corrodinggames.rts.gameFramework.f.j(this.J * 1.0F % 360.0F) * this.l.cj * 0.4F;
            this.L = com.corrodinggames.rts.gameFramework.f.j(this.J * 1.5F % 360.0F) * this.l.cj * 0.4F;
            float var31 = this.l.eo + this.K;
            float var34 = this.l.ep + this.L;
            if (this.el) {
               this.aN += var1;
               this.aO += var1;
               if (this.aN > 11.0F) {
                  this.aN = com.corrodinggames.rts.gameFramework.f.c(1.0F, 4.0F);
                  boolean var37 = false;
                  com.corrodinggames.rts.gameFramework.d.e var40 = var2.bR
                     .b(var31, var34, this.l.eq, com.corrodinggames.rts.gameFramework.d.d.a, var37, com.corrodinggames.rts.gameFramework.d.h.b);
                  if (var40 != null) {
                     var40.aq = 0;
                     var40.ap = 0;
                     var40.ar = 2;
                     var40.r = true;
                     var40.E = 0.5F;
                     var40.W = 60.0F;
                     var40.V = 60.0F;
                     var40.G = 0.7F;
                     var40.F = 0.3F;
                     var40.as = false;
                     var40.P = com.corrodinggames.rts.gameFramework.f.c(-0.3F, 0.3F);
                     var40.Q = -0.9F + com.corrodinggames.rts.gameFramework.f.c(-0.3F, 0.3F);
                  }
               }

               if (this.aO > 75.0F) {
                  this.aO = com.corrodinggames.rts.gameFramework.f.c(1.0F, 20.0F);
                  var2.bR.b(var31, var34, this.l.eq);
               }
            }
         }

         float var9 = 5.0F;
         boolean var10 = false;
         boolean var11 = false;
         float var32;
         float var35;
         float var38;
         float var41;
         if (!this.aC) {
            float var12 = this.l.eo + this.K;
            float var13 = this.l.ep + this.L;
            float var14 = this.l.eq;
            var32 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var12, var13);
            var35 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var12, var13);
            var41 = var14;
            var38 = var41 - this.eq;
            var9 = this.l.cj;
            var10 = this.l instanceof com.corrodinggames.rts.game.units.d.d;
            var11 = this.l.cx > 10.0F + this.U;
         } else {
            var35 = 999.0F;
            var38 = 0.0F;
            var32 = this.az;
            var41 = 0.0F;
            if (this.q != null) {
               float var43 = this.q.eo + this.K;
               float var48 = this.q.ep + this.L;
               float var54 = this.q.eq;
               var32 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var43, var48);
               var35 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var43, var48);
               var41 = var54;
               var38 = var41 - this.eq;
            } else if (this.l != null) {
               float var44 = this.l.eo + this.K;
               float var49 = this.l.ep + this.L;
               float var55 = this.l.eq;
               var32 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var44, var49);
               var35 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var44, var49);
               var41 = var55;
               var38 = var41 - this.eq;
               var9 = this.l.cj;
               var10 = this.l instanceof com.corrodinggames.rts.game.units.d.d;
               var11 = this.l.cx > 10.0F + this.U;
            } else if (this.m) {
               float var45 = this.n + this.K;
               float var50 = this.o + this.L;
               float var56 = this.p;
               var32 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var45, var50);
               var35 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var45, var50);
               var41 = var56;
               var38 = var41 - this.eq;
            } else {
               float var46 = this.n + this.K;
               float var51 = this.o + this.L;
               float var57 = 0.0F;
               var32 = com.corrodinggames.rts.gameFramework.f.d(this.eo, this.ep, var46, var51);
               var35 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var46, var51);
               var41 = var57;
               var38 = var41 - this.eq;
            }
         }

         float var47 = var3.O;
         if (var35 < 225.0F) {
            var47 = var3.P;
         }

         if (var47 >= 0.0F) {
            float var52 = com.corrodinggames.rts.gameFramework.f.c(this.az, var32, var47 * var1);
            this.az += var52;
            var32 = this.az;
         } else {
            this.az = var32;
         }

         boolean var53 = false;
         boolean var58 = false;
         float var15 = var32;
         if (this.au != null && !this.au.ej) {
            float var16;
            float var17;
            float var18;
            if (this.av >= 0) {
               y var19 = (y)this.au;
               if (this.av >= var19.bl()) {
                  this.av = 0;
               }

               ai var20 = var19.D(this.av);
               var16 = var20.a;
               var17 = var20.b;
               var18 = this.j.eq + var20.c;
            } else {
               var16 = this.au.eo;
               var17 = this.au.ep;
               var18 = this.au.eq;
            }

            float var77 = var16 - this.aw;
            float var80 = var17 - this.ax;
            float var21 = var18 - this.ay;
            this.eo += var77;
            this.ep += var80;
            this.eq += var21;
            this.aw = var16;
            this.ax = var17;
            this.ay = var18;
         }

         if (!this.A) {
            this.eo = this.eo + this.u * var1;
            this.ep = this.ep + this.v * var1;
            if (this.w != 0.0F) {
               float var59 = this.w * var1;
               this.eq += var59;
               var38 = var41 - this.eq;
            }

            if (this.eq > 0.0F) {
               if (var3.G != 0.0F) {
                  this.eq = this.eq - var3.G * var1;
                  var38 = var41 - this.eq;
               }

               if (var3.H != 0.0F) {
                  this.w = this.w - var3.H * var1;
               }
            }

            if (!this.aH || this.aI < this.eq || this.aK) {
               float var60 = this.t * var1;
               var53 = true;
               if (var35 < var60 * var60) {
                  var60 = com.corrodinggames.rts.gameFramework.f.a(var35);
                  var35 = 0.0F;
               }

               this.eo = this.eo + com.corrodinggames.rts.gameFramework.f.k(var32) * var60;
               this.ep = this.ep + com.corrodinggames.rts.gameFramework.f.j(var32) * var60;
            }

            if (this.aH) {
               float var61;
               if (this.aL < 0.0F) {
                  var61 = this.t * var1;
                  var53 = true;
               } else {
                  var61 = this.aL * var1;
               }

               if (!this.aK) {
                  this.eq = com.corrodinggames.rts.gameFramework.f.a(this.eq, this.aJ, var61);
                  if (this.eq < this.aI) {
                     var15 = -90.0F;
                  }

                  if (this.eq >= this.aJ) {
                     this.aK = true;
                  }
               } else if (var35 < 400.0F) {
                  this.eq = com.corrodinggames.rts.gameFramework.f.a(this.eq, var41, var61);
                  if (com.corrodinggames.rts.gameFramework.f.c(this.eq - var41) > 0.5F) {
                     var15 = 90.0F;
                     var58 = true;
                  }
               }
            } else {
               float var62 = var38;
               float var70 = this.t * var1;
               var53 = true;
               if (var62 != 0.0F) {
                  if (var35 > 0.1) {
                     var70 = com.corrodinggames.rts.gameFramework.f.c(var62) / com.corrodinggames.rts.gameFramework.f.a(var35) * this.t * var1;
                     var70 = com.corrodinggames.rts.gameFramework.f.b(var70, this.t * var1);
                  }

                  this.eq = this.eq + com.corrodinggames.rts.gameFramework.f.b(var38, var70);
                  var38 = var41 - this.eq;
               }
            }
         }

         if (var53 && this.r > 0.0F) {
            this.t = com.corrodinggames.rts.gameFramework.f.a(this.t, this.r, this.s * var1);
         }

         if (var3.am != 0.0F) {
            float var63 = com.corrodinggames.rts.gameFramework.f.j((this.J * 360.0F / var3.an + 360.0F * this.I) % 360.0F);
            var63 = var63 * var3.am * var1;
            this.eo = this.eo + com.corrodinggames.rts.gameFramework.f.k(var32 + 90.0F) * var63;
            this.ep = this.ep + com.corrodinggames.rts.gameFramework.f.j(var32 + 90.0F) * var63;
         }

         if (this.el && (this.aM || var3.ah != null) && !this.bn) {
            this.aN += var1;
            if (this.aN > var3.ag) {
               this.aN = 0.0F;
               boolean var65 = false;
               if (this.D) {
                  var65 = true;
               }

               if (var3.ah != null) {
                  var3.ah.a(this.eo, this.ep, this.eq, this.aT, this);
               }

               if (this.aM) {
                  com.corrodinggames.rts.gameFramework.d.e var72 = var2.bR
                     .b(this.eo, this.ep, this.eq, com.corrodinggames.rts.gameFramework.d.d.a, var65, com.corrodinggames.rts.gameFramework.d.h.b);
                  if (var72 != null) {
                     if (this.eq >= 0.0F) {
                        var72.aq = 0;
                        var72.ap = 0;
                        var72.ar = 2;
                        var72.r = true;
                        var72.E = 0.5F;
                        var72.V = 70.0F;
                        var72.W = var72.V;
                        var72.as = true;
                        if (var58) {
                           var72.as = false;
                        }

                        var72.Q = 0.1F;
                        var72.s = true;
                        var72.t = 5.0F;
                        var72.G = 0.5F;
                        var72.F = 1.2F;
                        var72.Y = com.corrodinggames.rts.gameFramework.f.c(-180.0F, 180.0F);
                        if (this.D) {
                           var72.G = 0.5F;
                           var72.F = 2.1F;
                        }
                     } else {
                        var72.aq = 9;
                        var72.ap = 1;
                        var72.ar = 1;
                        var72.r = true;
                        var72.E = 0.5F;
                        var72.W = 60.0F;
                        var72.V = 60.0F;
                        var72.Q = 0.1F;
                     }
                  }
               }
            }
         }

         if (!this.bn) {
            boolean var66 = false;
            am var73 = null;
            boolean var75 = false;
            float var78 = 6.0F;
            if (var10) {
               var78 = var9 * 0.8F;
               if (var78 < 6.0F) {
                  var78 = 6.0F;
               }
            }

            if (var11) {
               var78 = var9 * 1.1F;
            }

            float var81 = 3.0F;
            if (this.w != 0.0F || var3.G != 0.0F) {
               var81 += com.corrodinggames.rts.gameFramework.f.c(this.w * var1) + com.corrodinggames.rts.gameFramework.f.c(var3.G * var1);
            }

            if (var35 < var78 * var78 && com.corrodinggames.rts.gameFramework.f.c(var38) < var81) {
               var66 = true;
               var73 = this.l;
            }

            if (this.A) {
               var66 = true;
               var73 = this.l;
            }

            if (this.af && this.h == 0.0F) {
               var66 = true;
            }

            if (this.as) {
               float var83 = this.aA + 50.0F;
               am[] var22 = com.corrodinggames.rts.game.units.am.bE.a();
               int var23 = 0;

               for (int var24 = com.corrodinggames.rts.game.units.am.bE.size(); var23 < var24; var23++) {
                  am var25 = var22[var23];
                  if (var25.eo + var83 > this.eo
                     && var25.eo - var83 < this.eo
                     && var25.ep + var83 > this.ep
                     && var25.ep - var83 < this.ep
                     && var25.bT
                     && !var25.i()
                     && var25.cN == null) {
                     float var26 = com.corrodinggames.rts.gameFramework.f.a(this.eo, this.ep, var25.eo, var25.ep);
                     float var27 = this.aA + var25.cj;
                     if (var26 < var27 * var27) {
                        var66 = true;
                        var73 = var25;
                     }
                  }
               }
            }

            if (this.at) {
               var2.bL.a(this.eo, this.ep);
               int var84 = var2.bL.T;
               int var87 = var2.bL.U;
               if (var2.bU.a(com.corrodinggames.rts.game.units.ao.f, var84, var87)) {
                  var66 = true;
                  var75 = true;
               }
            }

            if (this.aC) {
            }

            if (this.aY && (this.aH && var58 && this.eq < 30.0F || var66) && this.j != null) {
               this.aY = false;
               com.corrodinggames.rts.game.units.u var85 = new com.corrodinggames.rts.game.units.u(false);
               var85.eo = this.eo;
               var85.ep = this.ep;
               var85.b(this.j.bX);
               var85.a = 15;
               var85.b = 360.0F;
               com.corrodinggames.rts.game.n.c(var85);
            }

            if (var66) {
               this.bn = true;
               this.aV = this.eo;
               this.aW = this.ep;
               this.aX = this.eq;
               if (this.A) {
                  if (this.aC) {
                     this.aV = this.n;
                     this.aW = this.o;
                     this.aX = 0.0F;
                  }

                  if (this.l != null) {
                     this.aV = this.l.eo + this.K;
                     this.aW = this.l.ep + this.L;
                     this.aX = this.l.eq;
                  }
               }

               if (!this.B && !this.M && !var3.X) {
                  this.S = false;
               }

               boolean var86 = false;
               if (this.l != null) {
                  var86 = this.l.cx > 10.0F;
               }

               z var88 = var3.aX;
               if (var86) {
                  var88 = var3.aY;
               }

               if (this.l != null) {
                  z var89 = var3.a(this.l);
                  if (var89 != null) {
                     var88 = var89;
                  }
               }

               if (var88 != null) {
                  var88.a(this.aV, this.aW, this.aX, this.aT, this.l);
               }

               if (var3.aj != null) {
                  Object var90 = null;
                  boolean var97 = false;
                  am var104 = this.j;
                  f var121 = this;
                  am var129 = this.l;
                  var3.aj
                     .a(this.eo, this.ep, this.eq, this.az, var104, (com.corrodinggames.rts.gameFramework.utility.m)var90, var97, this.aD + 1, var121, var129);
               }

               if (var3.aZ != null && this.j != null) {
                  var3.aZ.a(this.aV, this.aW, 0.0F, this.az, this.j.bX, false, this.j);
               }

               if (var3.ba > 0 && this.j != null && this.j instanceof com.corrodinggames.rts.game.units.custom.j) {
                  com.corrodinggames.rts.game.units.custom.j var91 = (com.corrodinggames.rts.game.units.custom.j)this.j;

                  for (int var98 = 0; var98 < var3.ba; var98++) {
                     if (var91.B != null && var91.B.size() > 0) {
                        am var105 = (am)var91.B.remove(var91.B.size() - 1);
                        com.corrodinggames.rts.gameFramework.utility.y.a(var105, var91);
                        var105.eo = this.aV;
                        var105.ep = this.aW;
                        var105.cg = this.az;
                        var105.cd = 0.0F;
                        var105.cc = 0.0F;
                        var105.bZ = 0.0F;
                        var105.ca = 0.0F;
                        if (var105 instanceof y) {
                           y var122 = (y)var105;
                           var122.az();
                           var122.j(var105.cg);
                           if (var105 instanceof com.corrodinggames.rts.game.units.custom.j) {
                              ((com.corrodinggames.rts.game.units.custom.j)var105).dF();
                           }
                        }

                        var91.D(var105);
                     }
                  }
               }

               if (var3.bb && this.j != null) {
                  this.j.f(this.aV, this.aW);
               }

               if (!var75 && var73 != null) {
                  if (this.E) {
                     this.bn = false;
                     float var92 = this.U / 60.0F * var1 * this.e();
                     if (this.Z == 0.0F) {
                        this.a(var73);
                     }

                     var92 = var3.a(var73, var92, true);
                     a(this.j, var73, var92, this, false);
                  } else {
                     if (this.Z == 0.0F) {
                        this.a(var73);
                     }

                     float var94 = this.U;
                     var94 = var3.a(var73, var94, false);
                     a(this.j, var73, var94, this, false);
                  }
               }

               if (this.q != null) {
                  if (var3.d) {
                     this.q.h = 0.0F;
                  } else {
                     this.q.b();
                  }

                  this.a();
               }

               if (!this.E) {
                  boolean var96 = true;
                  if (this.l != null && this.l.cx > 10.0F) {
                     var96 = false;
                     if (var3.aY == null) {
                        com.corrodinggames.rts.gameFramework.d.e var99 = var2.bR.d(this.aV, this.aW, this.aX, -1127220);
                        if (var99 != null) {
                           var99.V = 10.0F;
                           var99.F = 0.5F;
                           if (this.aQ) {
                              var99.V = 25.0F;
                              var99.F = 1.0F;
                           }

                           var99.ar = 2;
                           var99.W = var99.V;
                        }
                     }
                  }

                  if (this.G) {
                     var96 = false;
                     com.corrodinggames.rts.gameFramework.d.f var100 = com.corrodinggames.rts.gameFramework.d.f.b(this.eo, this.ep);
                     var100.a = 21.0F;
                  }

                  if (var96) {
                     if (!this.aQ) {
                        if (var3.aX == null) {
                           var2.bR.c(this.aV, this.aW, this.aX);
                        }
                     } else if (var3.aX == null) {
                        if (this.Z > 10.0F) {
                           com.corrodinggames.rts.gameFramework.d.e var101 = var2.bR.d(this.aV, this.aW, this.aX, 0);
                           if (var101 != null) {
                              var101.F = this.Z / 25.0F;
                              var101.E = 0.7F;
                              if (this.aX > 5.0F) {
                                 var101.ar = 2;
                              }
                           }
                        }

                        var2.bR.b(this.aV, this.aW, this.aX);
                        if (this.aR && !this.D) {
                           float var102 = 1.0F + com.corrodinggames.rts.gameFramework.f.c(-0.06F, 0.06F);
                           var2.bM.a(com.corrodinggames.rts.gameFramework.a.e.n, 0.5F, var102, this.aV, this.aW);
                        }
                     }

                     if (this.D && var3.aX == null) {
                        float var103 = 0.7F;
                        var2.bM.a(com.corrodinggames.rts.gameFramework.a.e.C, 1.6F, var103, this.aV, this.aW);
                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        com.corrodinggames.rts.gameFramework.d.e var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 255, 255));
                        if (var106 != null) {
                           var106.G = 14.0F;
                           var106.F = 8.0F;
                           var106.E = 0.9F;
                           var106.V = 35.0F;
                           var106.W = var106.V;
                           var106.r = true;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.c(this.aV, this.aW, this.aX, -1127220);
                        if (var106 != null) {
                           var106.G = 1.5F;
                           var106.F = 3.0F;
                           var106.ar = 2;
                           var106.V = 20.0F;
                           var106.W = var106.V;
                           var106.U = 0.0F;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.c(this.aV, this.aW, this.aX, -1127220);
                        if (var106 != null) {
                           var106.G = 0.2F;
                           var106.F = 5.0F;
                           var106.ar = 2;
                           var106.V = 65.0F;
                           var106.W = var106.V;
                           var106.U = 0.0F;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 255, 255));
                        if (var106 != null) {
                           var106.G = 3.0F;
                           var106.F = 6.0F;
                           var106.E = 0.9F;
                           var106.V = 290.0F;
                           var106.W = var106.V;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 244, 230));
                        if (var106 != null) {
                           var106.G = 2.0F;
                           var106.F = 6.0F;
                           var106.E = 0.5F;
                           var106.V = 370.0F;
                           var106.W = var106.V;
                           var106.U = 10.0F;
                        }

                        for (int var123 = 0; var123 < 1; var123++) {
                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 244, 230));
                           if (var106 != null) {
                              var106.G = 0.2F;
                              var106.F = 9.0F;
                              var106.E = 0.7F;
                              var106.V = 210.0F;
                              var106.W = var106.V;
                              var106.U = 20 + var123 * 110;
                           }
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 255, 255));
                        if (var106 != null) {
                           var106.G = 3.0F;
                           var106.F = 4.0F;
                           var106.E = 0.2F;
                           var106.V = 870.0F;
                           var106.W = var106.V;
                           var106.r = true;
                           var106.U = 70.0F;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 206, 255, 239));
                        if (var106 != null) {
                           var106.G = 4.0F;
                           var106.F = 1.0F;
                           var106.E = 0.9F;
                           var106.V = 320.0F;
                           var106.W = var106.V;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(255, 255, 242, 129));
                        if (var106 != null) {
                           var106.G = 2.0F;
                           var106.F = 1.0F;
                           var106.E = 1.0F;
                           var106.V = 340.0F;
                           var106.W = var106.V;
                           var106.s = true;
                           var106.t = 20.0F;
                        }

                        var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                        var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(245, 255, 182, 110));
                        if (var106 != null) {
                           var106.G = 1.5F;
                           var106.F = 1.5F;
                           var106.E = 0.3F;
                           var106.V = 1340.0F;
                           var106.W = var106.V;
                           var106.s = true;
                           var106.t = 40.0F;
                           var106.U = 140.0F;
                        }

                        for (int var124 = 0; var124 < 4; var124++) {
                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(225, 255, 242, 129));
                           if (var106 != null) {
                              var106.G = 1.5F;
                              var106.F = 1.4F;
                              var106.E = 1.3F;
                              var106.V = 340.0F;
                              var106.W = var106.V;
                              var106.Q = -0.29F;
                              var106.s = true;
                              var106.t = 50.0F;
                              var106.U = 30 + var124 * 40;
                           }
                        }

                        for (int var125 = 0; var125 < 2; var125++) {
                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW, this.eq, Color.a(185, 255, 242, 129));
                           if (var106 != null) {
                              var106.G = 1.3F;
                              var106.F = 1.0F;
                              var106.E = 1.0F;
                              var106.V = 340.0F;
                              var106.W = var106.V;
                              var106.Q = -0.14F;
                              var106.s = true;
                              var106.t = 50.0F;
                              var106.U = 70 + var125 * 70;
                           }
                        }

                        for (int var126 = 0; var126 < 4; var126++) {
                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW - 30.0F, this.eq, -16711936);
                           if (var106 != null) {
                              var106.G = 1.5F;
                              var106.F = 2.6F;
                              var106.E = 1.3F;
                              var106.V = 510.0F;
                              var106.W = var106.V;
                              var106.Q = -0.2F;
                              var106.s = true;
                              var106.t = 50.0F;
                              var106.B = null;
                              var106.x = Color.a(175, 235, 235, 235);
                              var106.U = 20 + var126 * 40;
                           }
                        }

                        for (int var127 = 0; var127 < 2; var127++) {
                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW - 30.0F, this.eq, -16711936);
                           if (var106 != null) {
                              var106.G = 1.5F;
                              var106.F = 3.8F;
                              var106.E = 0.8F;
                              var106.V = 590.0F;
                              var106.W = var106.V;
                              var106.Q = -0.2F;
                              var106.s = true;
                              var106.t = 50.0F;
                              var106.B = null;
                              var106.x = Color.a(105, 115, 115, 115);
                              var106.U = 20 + var127 * 40;
                           }
                        }

                        for (int var128 = 0; var128 < 1; var128++) {
                           com.corrodinggames.rts.gameFramework.d.f var130 = com.corrodinggames.rts.gameFramework.d.f.a(
                              this.aV + com.corrodinggames.rts.gameFramework.f.a(-10.0F, 10.0F, (int)this.eh),
                              this.aW + com.corrodinggames.rts.gameFramework.f.a(-10.0F, 10.0F, (int)this.eh + var128)
                           );
                           if (var130 != null) {
                              var130.t = 200 + var128 * 70;
                              var130.a = 980 + var128 * 800;
                           }
                        }

                        if (!com.corrodinggames.rts.gameFramework.utility.y.d(this.aV, this.aW)) {
                           com.corrodinggames.rts.game.l.a(this.aV, this.aW, com.corrodinggames.rts.game.m.b);
                        }

                        if (com.corrodinggames.rts.gameFramework.l.aB()) {
                           if (var2.bR.m == null) {
                              var2.bR.m = var2.bO.a(R$drawable.shockwave_normal_256, true);
                           }

                           var2.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
                           var106 = var2.bR.a(this.aV, this.aW, this.eq, -1);
                           if (var106 != null && var2.bR.m != null) {
                              var106.a = new ay(null);
                              var106.a.imageStrip = new com.corrodinggames.rts.gameFramework.d.g();
                              var106.a.imageStrip.k = true;
                              var106.a.imageStrip.i = var2.bR.m;
                              var106.a.imageStrip.b = var106.a.imageStrip.i.m();
                              var106.a.imageStrip.c = var106.a.imageStrip.i.l();
                              var106.ar = 3;
                              var106.G = 0.5F;
                              var106.F = 3.5F;
                              var106.E = 0.5F;
                              var106.V = 60.0F;
                              var106.W = var106.V;
                              var106.Q = -0.2F;
                              var106.s = true;
                              var106.t = 1.0F;
                              var106.B = null;
                              var106.U = 0.0F;
                           }
                        }
                     }
                  }
               }
            }
         }

         if (this.bn && !this.V) {
            this.W = com.corrodinggames.rts.gameFramework.f.a(this.W, var1);
            if (this.ao) {
               float var67 = 1.0F - this.W / this.X;
               this.b(var67);
            }

            if (this.W == 0.0F) {
               this.V = true;
               this.b(1.0F);
               if (!this.B && !this.M && !var3.X) {
                  this.a();
               }
            }
         }

         this.J += var1;
         if (this.h == 0.0F && (!this.bn || this.V)) {
            if (var3.ak != null) {
               Object var68 = null;
               boolean var74 = false;
               am var76 = this.j;
               f var79 = this;
               Object var82 = null;
               var3.ak
                  .a(this.eo, this.ep, this.eq, this.az, var76, (com.corrodinggames.rts.gameFramework.utility.m)var68, var74, this.aD + 1, var79, (am)var82);
            }

            this.a();
         }

         if (!this.aU) {
            this.aT = var15;
            this.aU = true;
         }

         float var69 = com.corrodinggames.rts.gameFramework.f.c(this.aT, var15, 12.0F * var1);
         this.aT += var69;
      }
   }

   public strictfp void b(float var1) {
      boolean var2 = false;
      if (!this.g.f) {
         if (this.g.e) {
            var2 = true;
         }

         if (!var2) {
            if (this.Y != 0.0F && this.Z > 0.0F) {
               var2 = true;
            }

            if ((this.ag != 0.0F || this.ah != 0.0F) && this.Z > 0.0F) {
               var2 = true;
            }
         }

         if (var2) {
            float var3 = this.Z * var1;
            float var4 = var3;
            if (this.g.h) {
               var4 += 150.0F;
            }

            com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
            bi.clear();
            var5.cc.b(this.aV, this.aW, var4, bi);
            am[] var6 = bi.a();
            int var7 = bi.size();

            for (int var8 = 0; var8 < var7; var8++) {
               am var9 = var6[var8];
               this.b(var9, var1, var3);
            }

            bi.clear();
         }
      }
   }

   public strictfp void b(am var1, float var2, float var3) {
      if (var1.cN == null) {
         if (this.ap == null || !this.ap.contains(var1)) {
            if (this.j != null) {
               n var4 = this.j.bX;
               n var5 = var1.bX;
               if (var5 != var4 && var4.d(var5)) {
                  return;
               }

               if (this.aa && !var4.c(var5)) {
                  return;
               }

               if (this.ab && var4.c(var5)) {
                  return;
               }
            }

            if (!(var1.eq < -5.0F) || !(this.aX >= -2.0F) || this.ac) {
               if (this.ae) {
                  boolean var6 = this.aX >= 5.0F;
                  if (var1.i() != var6) {
                     return;
                  }
               } else if (!this.ad && var1.i()) {
                  return;
               }

               float var7 = com.corrodinggames.rts.gameFramework.f.a(this.aV, this.aW, var1.eo, var1.ep);
               if (!(var7 > var3 * var3) || this.g.h) {
                  float var8 = (float)StrictMath.sqrt(var7);
                  if (this.g.h) {
                     var8 -= var1.cj;
                     if (var8 < 0.0F) {
                        var8 = 0.0F;
                     }
                  }

                  if (!(var8 > var3)) {
                     if (!(var8 < this.g.j)) {
                        this.a(var2, var1, var8);
                     }
                  }
               }
            }
         }
      }
   }

   public strictfp void a(float var1, am var2, float var3) {
      float var4 = 1.0F - var3 / this.Z;
      var4 = (float)(var4 + 0.1);
      if (var4 > 1.0F) {
         var4 = 1.0F;
      }

      if (this.g.g) {
         var4 = 1.0F;
      }

      float var5 = var4 * this.Y;
      this.a(var2);
      var5 = this.g.a(var2, var5, true);
      a(this.j, var2, var5, this, true);
      if (this.ao) {
         if (this.ap == null) {
            this.ap = new com.corrodinggames.rts.gameFramework.utility.m();
         }

         this.ap.add(var2);
      }
   }

   @Override
   public strictfp boolean a(com.corrodinggames.rts.gameFramework.l var1) {
      return var1.cO.b(this.eo, this.ep) ? true : (this.B || this.E || this.g.X) && this.l != null && var1.cO.b(this.l.eo, this.l.ep);
   }

   @Override
   public strictfp boolean c(float var1) {
      if (!this.S) {
         return false;
      }

      if (this.i > 0.0F) {
         return false;
      }

      g var2 = this.g;
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.m.y var4 = var3.bO;
      float var5 = this.eo - var3.cw;
      float var6 = this.ep - var3.cx;
      float var7;
      float var8;
      float var9;
      if (this.l != null) {
         var7 = this.l.eo;
         var8 = this.l.ep;
         var9 = this.l.eq;
      } else {
         var7 = this.n;
         var8 = this.o;
         var9 = this.p;
      }

      if (!this.aZ && !this.D) {
         boolean var10 = false;
         if (this.A) {
            if (this.l != null) {
               if (!var3.bL.a(this.l.eo, this.l.ep, var3.bs)) {
                  var10 = true;
               }
            } else if (this.m && !var3.bL.a(this.n, this.o, var3.bs)) {
               var10 = true;
            }
         }

         if (!var3.bL.a(this.eo, this.ep, var3.bs) && !var10) {
            return false;
         }

         this.aZ = true;
      }

      if (!this.E && !var2.X) {
         if (this.B) {
            float var28 = var7 - var3.cw + this.K;
            float var33 = var8 - var9 - var3.cx + this.L;
            bd.b(this.ar);
            be.b(this.ar);
            be.c((int)(be.f() * 0.5F));
            var4.a(this.eo - var3.cw, this.ep - var3.cx - this.eq, var28, var33, be);
            var4.a(this.eo - var3.cw, this.ep - var3.cx - this.eq, var28, var33, bd);
            var4.a(var28, var33, 5.0F, bd);
         } else if (this.M) {
            this.N = com.corrodinggames.rts.gameFramework.f.a(this.N, var1);
            if (this.O == null) {
               this.O = new float[20];
               this.N = 0.0F;
            }

            if (this.N == 0.0F) {
               this.N = 4.0F;

               for (int var29 = 0; var29 < this.O.length; var29++) {
                  this.O[var29] = com.corrodinggames.rts.gameFramework.f.c(-10.0F, 10.0F);
               }
            }

            float var30 = this.eo - var3.cw;
            float var34 = this.ep - var3.cx - this.eq;
            float var36 = var7 - var3.cw;
            float var38 = var8 - var9 - var3.cx;
            float var42 = com.corrodinggames.rts.gameFramework.f.c(var30, var34, var36, var38);
            int var45 = this.O.length;
            if (var42 < 200.0F) {
               var45 = com.corrodinggames.rts.gameFramework.f.b(0, var45 - 5);
            } else if (var42 < 100.0F) {
               var45 = com.corrodinggames.rts.gameFramework.f.b(0, var45 - 10);
            }

            float var48 = var42 / (var45 - 1);
            float var50 = com.corrodinggames.rts.gameFramework.f.d(var30, var34, var36, var38);
            float var51 = var30;
            float var52 = var34;
            float var53 = com.corrodinggames.rts.gameFramework.f.k(var50);
            float var21 = com.corrodinggames.rts.gameFramework.f.j(var50);

            for (int var22 = 0; var22 < var45; var22++) {
               float var23 = this.O[var22];
               float var24 = var30 + var53 * var22 * var48;
               float var25 = var34 + var21 * var22 * var48;
               if (var22 != var45 - 1) {
                  var24 -= var21 * var23;
                  var25 += var53 * var23;
               }

               var4.a(var51, var52, var24, var25, bg);
               var51 = var24;
               var52 = var25;
            }
         } else if (this.P != -1) {
            com.corrodinggames.rts.gameFramework.m.e var31 = b;
            int var35 = 20;
            int var37 = 20;
            if (this.R == 1) {
               var31 = d;
               var35 = 60;
               var37 = 60;
            } else if (this.R == 2) {
               var31 = c;
               var35 = 20;
               var37 = 20;
            }

            if (var2.C != null) {
               com.corrodinggames.rts.gameFramework.m.e var39 = var2.C;
               int var43 = var2.C.p;
               int var46 = var2.C.q;
               byte var49 = 0;
               com.corrodinggames.rts.gameFramework.utility.y.a(var39, var5, var6, 0.0F, this.aT, this.x, bc, var43, var46, var49);
            } else if (this.Q != -1 && this.z) {
               com.corrodinggames.rts.gameFramework.m.e var40 = var31;
               int var44 = var35;
               int var47 = var37;
               com.corrodinggames.rts.gameFramework.utility.y.a(var40, var5, var6, 0.0F, this.aT, this.x, bc, var44, var47, this.Q);
            }

            if (var2.B != null) {
               var31 = var2.B;
               var35 = var2.B.p;
               var37 = var2.B.q;
            }

            Paint var41 = this.f();
            com.corrodinggames.rts.gameFramework.utility.y.a(var31, var5, var6, this.eq, this.aT, this.x, var41, var35, var37, this.P);
         } else {
            bb.b(this.ar);
            if (this.eq > 0.0F && this.z) {
               var4.a(var5, var6, this.x, bc);
            }

            var4.a(var5, var6 - this.eq, this.x, bb);
            if (this.y > 0.0F) {
               bb.c(bb.f() / 3);
               var4.a(var5, var6 - this.eq, this.y, bb);
            }
         }
      } else if (var2.Y != null) {
         Paint var26 = this.f();
         float var11 = 0.0F;
         float var12 = 0.0F;
         if (var2.ad != 0.0F) {
            var12 += var2.ad * this.J;
         }

         float var13 = this.eo - var3.cw;
         float var14 = this.ep - var3.cx - this.eq;
         float var15 = var7 - var3.cw + this.K;
         float var16 = var8 - var9 - var3.cx + this.L;
         float var17 = (var15 + var13) * 0.5F;
         float var18 = (var16 + var14) * 0.5F;
         float var19 = com.corrodinggames.rts.gameFramework.f.b(var17, var18, var15, var16);
         float var20 = com.corrodinggames.rts.gameFramework.f.d(var17, var18, var15, var16);
         var4.k();
         f.a(var17 - var2.Y.r, var18 - var19, var17 + var2.Y.r, var18 + var19);
         var4.a(var20 + 90.0F, var17, var18);
         var4.a(var2.Y, f, var26, var11, var12, 0, 0);
         var4.l();
         if (var2.Z != null) {
            if (var2.aa) {
               var4.k();
               var4.a(var20 + 90.0F, var13, var14);
               var4.a(var2.Z, var13, var14, var26);
               var4.l();
            } else {
               var4.a(var2.Z, var13, var14, var26);
            }
         }

         if (var2.ab != null) {
            if (var2.ac) {
               var4.k();
               var4.a(var20 + 90.0F, var15, var16);
               var4.a(var2.ab, var15, var16, var26);
               var4.l();
            } else {
               var4.a(var2.ab, var15, var16, var26);
            }
         }
      } else {
         bf.c((int)(60.0F + this.e() * 60.0F));
         float var27 = var7 - var3.cw + this.K;
         float var32 = var8 - var9 - var3.cx + this.L;
         bf.a(6.0F);
         var4.a(this.eo - var3.cw, this.ep - var3.cx - this.eq, var27, var32, bf);
         bf.a(3.0F);
         var4.a(this.eo - var3.cw, this.ep - var3.cx - this.eq, var27, var32, bf);
         var4.a(var27, var32, 8.0F, bf);
         var4.a(var27, var32, 5.0F, bf);
      }

      return true;
   }

   @Override
   public strictfp void a(float var1, boolean var2) {
   }

   @Override
   public strictfp void d(float var1) {
   }

   @Override
   public strictfp void e(float var1) {
   }

   @Override
   public strictfp boolean f(float var1) {
      return false;
   }

   public strictfp Paint f() {
      Paint var1;
      if (this.ar != aq) {
         if (com.corrodinggames.rts.gameFramework.l.at()) {
            var1 = this.a(this.ar);
         } else {
            var1 = bb;
            var1.b(this.ar);
         }
      } else {
         var1 = ba;
      }

      return var1;
   }

   public strictfp ag a(int var1) {
      if (this.bj != null) {
         return this.bj;
      } else if (bk != null && bl == var1) {
         this.bj = bk;
         return this.bj;
      } else {
         ag var2 = new ag();
         var2.a(new LightingColorFilter(var1, 0));
         var2.b(var1);
         bk = var2;
         bl = var1;
         this.bj = var2;
         return this.bj;
      }
   }

   public strictfp void a(float var1, float var2, com.corrodinggames.rts.game.units.custom.h var3) {
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.j == null) {
         com.corrodinggames.rts.gameFramework.l.b("Projectile: cannot Retarget: source==null");
      } else {
         float var5 = this.eo + com.corrodinggames.rts.gameFramework.f.k(this.az) * var2;
         float var6 = this.ep + com.corrodinggames.rts.gameFramework.f.j(this.az) * var2;
         float var7 = var1;
         float var8 = var7 * var7;
         float var9 = -1.0F;
         y var10 = null;
         am var11 = null;
         if (this.j instanceof y) {
            var10 = (y)this.j;
            var11 = var10.ab();
         }

         for (am var13 : var4.cc.a(var5, var6, var7)) {
            if (this.j.bX != var13.bX) {
               boolean var14 = true;
               if (var10 != null) {
                  var14 = var10.b(var13, true);
               }

               if (var14 && this.k >= 0 && var10 != null && this.k < var10.bl() && !var10.a(this.k, var13, true, false)) {
                  var14 = false;
               }

               if (var3 != null && !com.corrodinggames.rts.game.units.custom.g.a(var3, var13.de())) {
                  var14 = false;
               }

               if (var14) {
                  float var15 = com.corrodinggames.rts.gameFramework.f.a(var5, var6, var13.eo, var13.ep);
                  boolean var16 = false;
                  if (var9 == -1.0F || var15 < var9) {
                     var16 = true;
                  }

                  if (var11 == var13) {
                     var16 = true;
                  }

                  if (var16 && var15 < var8) {
                     var9 = var15;
                     this.l = var13;
                  }
               }
            }
         }
      }
   }

   static {
      bc.b(-16777216);
      bc.c(108);
      bd.a(80, 255, 0, 0);
      bd.a(true);
      bd.a(5.0F);
      be.a(30, 255, 0, 0);
      be.a(true);
      be.a(8.0F);
      bf.a(80, 128, 166, 255);
      bf.a(true);
      bf.a(5.0F);
      bg.a(150, 224, 239, 255);
      bg.a(true);
      bg.a(3.0F);
      bh.a(110, 224, 239, 255);
      bh.a(true);
      bh.a(8.0F);
   }
}

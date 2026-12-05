package com.corrodinggames.rts.game;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint$Align;
import android.graphics.Paint$Style;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Debug;
import android.util.DisplayMetrics;
import android.util.Log;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.game.units.al;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.game.units.custom.ag;
import com.corrodinggames.rts.gameFramework.SettingsEngine;
import com.corrodinggames.rts.gameFramework.aa;
import com.corrodinggames.rts.gameFramework.ac;
import com.corrodinggames.rts.gameFramework.ba;
import com.corrodinggames.rts.gameFramework.be;
import com.corrodinggames.rts.gameFramework.bf;
import com.corrodinggames.rts.gameFramework.bg;
import com.corrodinggames.rts.gameFramework.br;
import com.corrodinggames.rts.gameFramework.bs;
import com.corrodinggames.rts.gameFramework.w;
import com.corrodinggames.rts.gameFramework.j.ad;
import com.corrodinggames.rts.gameFramework.m.x;
import com.corrodinggames.rts.gameFramework.m.y;
import com.corrodinggames.rts.gameFramework.m.z;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;

public class i extends com.corrodinggames.rts.gameFramework.l {
   public static String a;
   public static boolean b;
   public static boolean c;
   int d;
   public float e = 1.0F;
   public static String f = null;
   k[] g = new k[6];
   String h;
   public boolean i = false;
   public int j = 0;
   public ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
   Paint l;
   Paint m;
   Paint n;
   Paint o;
   Paint p;
   int q = 0;
   int r = 0;
   int s = 0;
   float t = 16.0F;
   public String u = "0fps";
   Rect v = new Rect();
   public ArrayList w = new ArrayList();
   Paint x;
   Paint y;
   Paint z;
   public Paint A = new Paint();
   public bf B;
   public be C;
   public com.corrodinggames.rts.gameFramework.d.b D = new com.corrodinggames.rts.gameFramework.d.b();
   a E;
   boolean F;
   float G = 0.0F;
   public float H = 1.0F;
   public float I;
   public float J;
   j K;
   j L;
   boolean M;
   y N;
   com.corrodinggames.rts.gameFramework.m.e O;
   com.corrodinggames.rts.gameFramework.m.e P;
   com.corrodinggames.rts.gameFramework.m.e Q;
   float R = 0.0F;
   Rect S = new Rect();
   RectF T = new RectF();
   public com.corrodinggames.rts.gameFramework.m.e U = null;
   public com.corrodinggames.rts.gameFramework.m.e V = null;
   com.corrodinggames.rts.gameFramework.utility.s W = new com.corrodinggames.rts.gameFramework.utility.s("allOnScreenObjects");
   com.corrodinggames.rts.gameFramework.utility.s X = new com.corrodinggames.rts.gameFramework.utility.s("allOnScreenObjectsDirty");
   Matrix Y = new Matrix();
   public ArrayList Z = new ArrayList();
   public ArrayList aa = new ArrayList();
   Timer ab;
   boolean ac;
   Object ad = new Object();
   int ae = 0;
   am af;
   am ag;
   float ah;
   boolean ai;

   public strictfp i(Context var1) {
      super(var1);
   }

   @Override
   public strictfp boolean a() {
      return this.bS.u ? true : this.dH != null && this.dH.b();
   }

   @Override
   public strictfp boolean a(boolean var1) {
      if (!var1 || this.cb.j()) {
         if (this.bS.u) {
            return true;
         }

         if (this.bp) {
            return true;
         }

         if (this.aq && !this.bH) {
            return true;
         }

         if (this.bF && this.dH != null && this.dH.b()) {
            return true;
         }
      }

      return var1 && !this.bX.aW ? true : this.bX.I();
   }

   @Override
   public strictfp int b() {
      return this.s;
   }

   @Override
   public strictfp boolean c() {
      return this.eh;
   }

   @Override
   public strictfp boolean d() {
      return this.ei;
   }

   @Override
   public strictfp synchronized void a(Context var1) {
      Log.d("RustedWarfare", "--- ----------------- ----");
      Log.d("RustedWarfare", "--- GameEngine:init() ----");
      Log.d("RustedWarfare", "--- ----------------- ----");
      if (this.bi) {
         Log.d("RustedWarfare", "GameEngine init has already been called");
      } else {
         com.corrodinggames.rts.gameFramework.l.e("Version:" + this.r());
         if (C() && this.getClass().equals(i.class)) {
            throw new RuntimeException("inSpace but class is:" + this.getClass());
         }

         System.gc();
         this.h("Asset Index");
         this.bK = new com.corrodinggames.rts.gameFramework.utility.i(var1);
         long var2 = com.corrodinggames.rts.gameFramework.br.a();
         this.cd = new br(this);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.C);
         if (aU) {
            this.ci = 1.0F;
         } else {
            DisplayMetrics var4 = var1.e().getDisplayMetrics();
            this.ci = var1.e().getDisplayMetrics().density;
            com.corrodinggames.rts.gameFramework.l.e("densityScaleRaw: " + this.ci);
            this.a(var4.widthPixels, var4.heightPixels);
         }

         this.ci = this.ci * this.e;
         com.corrodinggames.rts.gameFramework.l.e("densityScaleRaw*densityScaleMultiplier: " + this.ci);
         if (com.corrodinggames.rts.gameFramework.l.b(var1)) {
            this.ar = true;
         }

         this.E = new b();
         this.bo = false;
         this.h("InputController");
         this.bT = new ac();
         this.bT.a();
         this.h("SettingsEngine");
         this.bQ = SettingsEngine.getInstance(var1);
         this.bQ.loadMainExternalFolder(true);
         com.corrodinggames.rts.gameFramework.e.a.b();
         byte var20 = 3;
         if (aZ) {
            var20 = 1;
         }

         if (this.bQ.numIncompleteLoadAttempts > 1 || this.bQ.numLoadsSinceRunningGameOrNormalExit > var20) {
            this.ee = true;
            if (this.bQ.numIncompleteLoadAttempts > 2 || this.bQ.numLoadsSinceRunningGameOrNormalExit > 4) {
               this.bQ.forceEnglish = true;
               this.ef = true;
            }

            if (this.bQ.numIncompleteLoadAttempts > 3) {
               this.bQ.newRender = false;
            }

            if (this.bQ.numIncompleteLoadAttempts > 4 || this.bQ.numLoadsSinceRunningGameOrNormalExit > 5) {
               com.corrodinggames.rts.gameFramework.l.e("Extra safe mode");
               this.eh = true;
            }

            if (this.bQ.numIncompleteLoadAttempts > 5) {
               com.corrodinggames.rts.gameFramework.l.e("Extra safe mode x2");
               this.ei = true;
            }

            if (this.bQ.numIncompleteLoadAttempts > 6) {
               com.corrodinggames.rts.gameFramework.l.e("Extra safe mode x3");
               this.bQ.newRender = false;
               this.bQ.shaderEffects = false;
               this.bQ.teamShaders = false;
            }

            if (this.bQ.newRender && this.bQ.numLoadsSinceRunningGameOrNormalExit > 15) {
               com.corrodinggames.rts.gameFramework.l.e("Disabling opengl mode");
               this.bQ.newRender = false;
            }

            com.corrodinggames.rts.gameFramework.l.e(
               "starting game in safe mode, numIncompleteLoadAttempts:"
                  + this.bQ.numIncompleteLoadAttempts
                  + " numLoadsSinceRunningGameOrNormalExit:"
                  + this.bQ.numLoadsSinceRunningGameOrNormalExit
            );
         }

         if (aO) {
            this.ee = true;
            this.eg = "<forced by command line>";
         }

         if (aP) {
            this.ee = true;
            this.eh = true;
            this.ei = true;
            this.eg = "<forced by command line>";
         }

         this.bQ.numLoadsSinceRunningGameOrNormalExit++;
         this.bQ.numIncompleteLoadAttempts++;
         boolean var5 = this.bQ.save();
         if (!var5 && aZ) {
            com.corrodinggames.rts.gameFramework.l.e("starting game in safe mode, failed to save settings");
            this.eg = "failing to write preferences data";
            this.ee = true;
         }

         com.corrodinggames.rts.gameFramework.c.a.a();
         this.cj = this.W();
         com.corrodinggames.rts.gameFramework.l.e("densityScale(): " + this.cj);
         long var6 = com.corrodinggames.rts.gameFramework.br.a();
         com.corrodinggames.rts.gameFramework.h.a.a();
         com.corrodinggames.rts.gameFramework.br.a("Locale.init took:", var6);
         com.corrodinggames.rts.game.n.L();
         this.l = new Paint();
         this.m = new Paint();
         this.m.a(255, 255, 255, 255);
         this.m.a(true);
         this.a(this.m, 16.0F);
         this.n = new Paint();
         this.n.a(255, 255, 255, 255);
         this.n.a(true);
         this.a(this.n, 16.0F);
         this.o = new Paint();
         this.o.a(100, 255, 0, 0);
         this.a(this.o, 16.0F);
         this.p = new Paint();
         this.p.a(100, 0, 255, 0);
         this.a(this.p, 16.0F);
         this.dn = new Paint();
         this.do = new Paint();
         this.do.a(Paint$Align.b);
         this.do.a(true);
         this.do.a(Typeface.a(Typeface.c, 0));
         this.a(this.do, 16.0F);
         this.dp = new Paint();
         this.dp.a(255, 230, 255, 230);
         this.dp.a(true);
         this.dp.a(Paint$Align.b);
         this.a(this.dp, 18.0F);
         this.x = new Paint();
         this.x.b(-1);
         this.x.c(100);
         this.y = new Paint();
         this.y.b(-7829368);
         this.y.c(240);
         this.y.a(Paint$Style.b);
         this.y.a(1.0F);
         long var8 = com.corrodinggames.rts.gameFramework.br.a();
         this.h("AudioEngine");
         com.corrodinggames.rts.gameFramework.a.e.b();
         this.bM = new com.corrodinggames.rts.gameFramework.a.e();
         this.bM.a(var1);
         com.corrodinggames.rts.gameFramework.br.a("AudioEngine took:", var8);
         this.h("MusicController");
         this.bN = new com.corrodinggames.rts.gameFramework.am();
         this.bN.a(var1);
         if (bh != null) {
            e("init(): using Graphics instance");
            this.bO = bh;
         } else if (bg != null) {
            e("init(): using GraphicsSlick2d");

            try {
               this.bO = (y)bg.newInstance();
            } catch (InstantiationException var18) {
               throw new RuntimeException(var18);
            } catch (IllegalAccessException var19) {
               throw new RuntimeException(var19);
            }
         } else if (aU) {
            this.bO = new z();
         } else {
            this.bO = new x();
         }

         this.h("graphics.init");
         this.bO.a(var1);
         this.bO.b();
         com.corrodinggames.rts.gameFramework.j.a();
         this.h("Fonts");
         this.Y();
         this.h("effects.init");
         this.bR = new com.corrodinggames.rts.gameFramework.d.c();
         this.bR.a(var1);
         this.h("minimapHandler");
         this.bW = new com.corrodinggames.rts.gameFramework.f.o();
         this.bW.a(var1);
         if (ck != null) {
            com.corrodinggames.rts.gameFramework.l.e("We have an initial screen size, can do early setup of image buffers");
            this.h("Map Buffers");
            this.b(ck.a, ck.b);
            this.k();
            com.corrodinggames.rts.game.b.b.d();
            com.corrodinggames.rts.game.b.b.f();
            this.bW.e();
            boolean var10 = com.corrodinggames.rts.gameFramework.l.aA();
            if (var10) {
               this.h("Setting up postprocessing");
               boolean var11 = this.i();
               if (!var11) {
                  com.corrodinggames.rts.gameFramework.l.e("Failed to setup postprocessing");
               }
            }
         }

         this.h("PathEngine");
         this.bU = new com.corrodinggames.rts.gameFramework.k.l();
         this.h("GroupController");
         this.bV = new aa();
         this.h("CollisionEngine");
         this.bP = new com.corrodinggames.rts.gameFramework.a();
         this.h("InterfaceEngine");
         this.bS = new com.corrodinggames.rts.gameFramework.f.g();
         this.bS.a(var1);
         this.C = com.corrodinggames.rts.gameFramework.be.c(var1);
         this.h("NetworkEngine");
         this.bX = new ad();
         this.bX.F();
         this.h("StatsHandler");
         this.bY = new bg();
         this.h("ModEngine");
         this.bZ = new com.corrodinggames.rts.gameFramework.i.a();
         this.bZ.a();
         if (this.ee) {
            this.bZ.g();
         }

         this.h("CommandController");
         this.cf = new com.corrodinggames.rts.gameFramework.c();
         this.h("GameSaver");
         this.ca = new com.corrodinggames.rts.gameFramework.y();
         this.h("ReplayEngine");
         this.cb = new ba();
         this.cb.a(var1);
         this.h("UnitGeoIndex");
         this.cc = new com.corrodinggames.rts.game.units.f.c();
         this.h("Precalculating map fog");
         com.corrodinggames.rts.game.b.b.c();
         this.h("ScorchMark.load");
         com.corrodinggames.rts.game.l.b();
         this.h("Projectile.load");
         com.corrodinggames.rts.game.f.c();
         this.h("Emitter.load");
         com.corrodinggames.rts.gameFramework.d.f.b();
         this.h("Unit.loadAllUnits");
         long var21 = com.corrodinggames.rts.gameFramework.br.a();
         com.corrodinggames.rts.game.units.am.bH();
         com.corrodinggames.rts.gameFramework.br.a("loadAllUnits took:", var21);
         this.h("Loading custom unit data");
         long var12 = com.corrodinggames.rts.gameFramework.br.a();
         com.corrodinggames.rts.game.units.custom.ag.h();
         this.h("getAllUnitsChecksum");
         com.corrodinggames.rts.gameFramework.br.a("CustomUnits took:", var12);
         long var14 = com.corrodinggames.rts.gameFramework.br.a();
         this.d = com.corrodinggames.rts.game.units.am.bM();
         com.corrodinggames.rts.gameFramework.br.a("allUnitsChecksum took:", var14);
         this.z = new Paint();
         this.z.a(50, 255, 255, 255);
         this.F();
         System.gc();
         this.bi = true;
         com.corrodinggames.rts.gameFramework.l.e("Init completed");
         com.corrodinggames.rts.gameFramework.br.a("Loading took:", var2);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.C);
         this.cd.a(true, true);
         long var16 = com.corrodinggames.rts.gameFramework.br.a();
         this.h("Loading map data");
         if (!com.corrodinggames.rts.gameFramework.l.ay) {
            this.x();
         }

         com.corrodinggames.rts.gameFramework.br.a("loadAMenuMap took:", var16);
         this.h("Last setup");
         ap();
         this.bX.m();
         this.h("init complete");
         if (aE) {
            com.corrodinggames.rts.game.units.ar.s();
            System.exit(0);
         }

         if (aF) {
            com.corrodinggames.rts.game.units.ar.r();
            System.exit(0);
         }

         this.bj = true;
      }
   }

   public strictfp void a(int var1, int var2) {
      float var3 = 1.0F;
      float var4 = com.corrodinggames.rts.gameFramework.f.b(0.0F, 0.0F, var1, var2);
      float var5 = 1131.0F;
      var3 = var4 / var5;
      com.corrodinggames.rts.gameFramework.l.e("defaultViewpointZoomDensity: " + var3);
      if (var3 < 0.5F) {
         var3 = 0.5F;
      }

      if (var3 > 3.0F) {
         var3 = 3.0F;
      }

      com.corrodinggames.rts.gameFramework.l.e("defaultViewpointZoomDensity after limit: " + var3);
      this.cY = 1.0F;
      if (com.corrodinggames.rts.gameFramework.f.c(var3 - 1.0F) > 0.1) {
         this.cY = var3;
         if (this.cY > 2.0F) {
            this.cY = 2.0F;
         }

         if (this.cY < 0.5F) {
            this.cY = 0.5F;
         }

         this.cX = this.cV * this.cY;
      }
   }

   @Override
   public strictfp void e() {
      this.K();
      this.f();
   }

   public strictfp void f() {
      this.b(false);
      this.bG = false;
      this.bH = false;
      this.bF = false;
      this.bp = false;
      this.bS.u = false;
   }

   @Override
   public strictfp synchronized void a(boolean var1, com.corrodinggames.rts.gameFramework.s var2) {
      this.K();
      this.a(var1, false, var2);
   }

   @Override
   public strictfp void a(boolean var1, boolean var2, com.corrodinggames.rts.gameFramework.s var3) {
      this.bC = this.bQ.teamUnitCapSinglePlayer;
      if (this.bC < 1) {
         this.bC = 1;
      }

      this.bB = this.bC;
      this.b(var2);
      com.corrodinggames.rts.game.n.X();
      this.bo = false;
      System.gc();
      this.bI = true;
      this.bG = false;
      this.bp = false;
      this.bF = false;
      this.by = 0;
      this.ch = false;
      this.bX.a(1L);
      this.bx = 0;
      this.bJ = 0;
      com.corrodinggames.rts.gameFramework.f.a();
      this.bX.t();
      if (!var2) {
         this.dq = false;
         this.dr = false;
         this.ds = 0.0F;
         this.du = false;
         this.dt = false;
      }

      this.j = 0;
      if (!var2) {
         this.cV = 1.0F;
      }

      this.dx = 0.0F;
      if (!this.cb.j()) {
         if (!this.bX.B) {
            com.corrodinggames.rts.game.units.custom.ag.b(true);
         } else {
            com.corrodinggames.rts.game.units.custom.ag.d();
         }
      }

      if (!this.bX.B) {
         if (!this.cb.j() && var1) {
            this.bs = new e(0);
            this.bs.v = "Player";

            for (int var4 = 1; var4 < 8; var4++) {
               new com.corrodinggames.rts.game.a.a(var4);
            }

            this.bX.aq();
         }
      } else {
         this.bs = this.bX.z;
         if (this.bs == null) {
            throw new RuntimeException("cannot find player's team");
         }

         if (this.bs != com.corrodinggames.rts.game.n.k(this.bs.k)) {
            com.corrodinggames.rts.gameFramework.l.g("Stale playerTeam");
         }
      }

      this.ce = null;
      this.bL = new com.corrodinggames.rts.game.b.b();

      try {
         if (this.dm != null) {
            InputStream var24 = this.dm.w();

            try {
               var24.reset();
            } catch (IOException var22) {
               var22.printStackTrace();
            }

            this.bL.a(var24, var2);
         } else {
            this.bL.a(this.ak(), var2);
         }
      } catch (com.corrodinggames.rts.game.b.f var23) {
         var23.printStackTrace();
         this.a("Error loading map: " + var23.getMessage(), 1);
         if (aT) {
            com.corrodinggames.rts.gameFramework.l.e("Crashing on allowed map error because automated testing is active");
            throw new RuntimeException(var23);
         }

         if (!this.bX.B && this.ao != null) {
            com.corrodinggames.rts.appFramework.g var5 = this.ao.i();
            if (var5 != null) {
               var5.m();
            }
         }

         String var30 = a(var23);
         e("Map Load Warning", var30);
         this.bI = false;
         return;
      }

      if (!this.bL.W) {
         e("map did not load, returning");
         this.bI = false;
      } else {
         this.bL.G = false;
         com.corrodinggames.rts.game.n.e();

         for (int var25 = 0; var25 < com.corrodinggames.rts.game.n.c; var25++) {
            n var31 = com.corrodinggames.rts.game.n.k(var25);
            if (var31 != null) {
               var31.J();
            }
         }

         if (!var2) {
            com.corrodinggames.rts.game.units.custom.l.F();
         }

         if (!this.bX.B && !this.cb.j()) {
            this.bX.ay.h = 1.0F;
            this.bX.ay.q = com.corrodinggames.rts.gameFramework.f.a(1, 1000000000);
         }

         this.bJ = this.bX.ay.q;
         e("global Seed: " + this.bJ);
         if (this.bX.B || this.cb.j()) {
            if (!this.bX.F) {
               this.bB = this.bX.aw;
               this.bC = this.bX.ax;
            }

            com.corrodinggames.rts.gameFramework.l.e("Unit cap is now: " + this.bC);
            if (this.bX.ay.d == 0) {
               this.bL.E = false;
               this.bL.F = false;
            } else if (this.bX.ay.d == 1) {
               this.bL.E = true;
               this.bL.F = false;
            } else if (this.bX.ay.d == 2) {
               this.bL.E = true;
               this.bL.F = true;
            }

            this.bL.G = this.bX.ay.e;
            byte var26 = 10;
            if (this.bX.ay.e) {
               var26 = 10;
            }

            for (int var32 = 0; var32 < com.corrodinggames.rts.game.n.c; var32++) {
               n var6 = com.corrodinggames.rts.game.n.k(var32);
               if (var6 != null) {
                  if (var6.N == null) {
                     com.corrodinggames.rts.gameFramework.l.e("Fog null for team: " + var6.k);
                  } else {
                     for (int var7 = 0; var7 < this.bL.C; var7++) {
                        for (int var8 = 0; var8 < this.bL.D; var8++) {
                           var6.N[var7][var8] = var26;
                        }
                     }
                  }
               }
            }

            int var33 = this.bX.k();

            for (int var36 = 0; var36 < com.corrodinggames.rts.game.n.c; var36++) {
               n var39 = com.corrodinggames.rts.game.n.k(var36);
               if (var39 != null) {
                  var39.o = var33;
                  if (var39.w) {
                     if (!var39.y) {
                        if (var39.z != null) {
                           var39.x = var39.z;
                        } else {
                           var39.x = this.bX.ay.f;
                        }
                     } else {
                        var39.c("aiDifficulty is locked");
                     }
                  }

                  var39.I = this.bX.ay.l;
                  boolean var42 = false;
                  boolean var9 = false;
                  int var10 = this.bX.ay.g;
                  if (var39.A != null) {
                     var10 = var39.A;
                  }

                  if (var10 != 1) {
                     boolean var11 = true;
                     boolean var12 = true;
                     Float var13 = null;
                     Float var14 = null;
                     Float var15 = null;
                     Float var16 = null;
                     if (var10 == 5 || var10 == 4 || var10 > 10) {
                        var12 = false;
                     }

                     if (var10 == 5 || var10 == 4 || var10 == 3 || var10 > 10) {
                        var11 = false;
                     }

                     if (var10 == 9) {
                        var12 = false;
                        var11 = false;
                     }

                     for (am var18 : com.corrodinggames.rts.game.units.am.bF()) {
                        if (var18 instanceof am) {
                           am var19 = var18;
                           if (!var19.bV && var19.bX == var39) {
                              if (var19.bO && !var42) {
                                 var42 = true;
                                 var13 = var19.eo;
                                 var14 = var19.ep;
                                 if (!var11) {
                                    var19.ci();
                                    continue;
                                 }
                              }

                              if (var19.bP && !var9) {
                                 var9 = true;
                                 var15 = var19.eo;
                                 var16 = var19.ep;
                                 if (!var12) {
                                    var19.ci();
                                 }
                              }
                           }
                        }
                     }

                     if (var13 == null) {
                        var13 = var15;
                        var14 = var16;
                     }

                     if (var13 == null) {
                        com.corrodinggames.rts.gameFramework.l.e("placementLocation==null for team:" + var39.k);
                     } else {
                        float var45 = var13;
                        float var46 = var14;
                        if (var10 == 2) {
                           for (int var47 = 0; var47 <= 2; var47++) {
                              if (var47 != 1) {
                                 am var20 = com.corrodinggames.rts.game.units.ar.h.a();
                                 var20.b(var39);
                                 var20.eo = var45 - 50.0F + var47 * 50;
                                 var20.ep = var46;
                                 com.corrodinggames.rts.game.n.c(var20);
                              }
                           }

                           for (int var48 = 0; var48 <= 2; var48++) {
                              am var52 = com.corrodinggames.rts.game.units.ar.w.a();
                              var52.b(var39);
                              var52.eo = var45 - 50.0F + var48 * 50;
                              var52.ep = var46 + 50.0F;
                              com.corrodinggames.rts.game.n.c(var52);
                           }
                        } else if (var10 == 3 || var10 == 4) {
                           for (int var49 = 0; var49 <= 2; var49++) {
                              as var53 = com.corrodinggames.rts.game.units.ar.a("combatEngineer");
                              if (var53 == null) {
                                 com.corrodinggames.rts.gameFramework.j.ad.g("Could not find: combatEngineer on network.setup.startingUnits==3");
                              } else {
                                 am var21 = var53.a();
                                 var21.b(var39);
                                 var21.eo = var45 - 50.0F + var49 * 50;
                                 var21.ep = var46 + 50.0F;
                                 com.corrodinggames.rts.game.n.c(var21);
                              }
                           }
                        } else if (var10 == 5) {
                           as var50 = com.corrodinggames.rts.game.units.ar.a("experimentalSpider");
                           if (var50 == null) {
                              com.corrodinggames.rts.gameFramework.j.ad.g("Could not find: experimentalSpider on network.setup.startingUnits==5");
                           } else {
                              am var54 = var50.a();
                              var54.b(var39);
                              var54.eo = var45;
                              var54.ep = var46;
                              var54.cg = 90.0F;
                              var54.eq = 2.0F;
                              var54.dc();
                              com.corrodinggames.rts.game.n.c(var54);
                           }
                        } else if (var10 != 9 && var10 > 10) {
                           com.corrodinggames.rts.game.units.custom.l var51 = com.corrodinggames.rts.game.units.custom.l.c(var10);
                           if (var51 == null) {
                              com.corrodinggames.rts.gameFramework.j.ad.g("Could not find starting unit on startingUnits==" + var10);
                           } else {
                              am var55 = var51.a();
                              var55.b(var39);
                              var55.eo = var45;
                              var55.ep = var46;
                              if (!var55.bI()) {
                                 var55.cg = 90.0F;
                              }

                              if (var51.eI) {
                                 var55.dc();
                                 if (var55 instanceof com.corrodinggames.rts.game.units.custom.j) {
                                    ((com.corrodinggames.rts.game.units.custom.j)var55).dB();
                                 }
                              }

                              com.corrodinggames.rts.game.n.c(var55);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (!var2 && (this.ce == null || !this.ce.q)) {
            this.a(0.0F, 0.0F);
            int var27 = 0;
            int var34 = 0;
            boolean var37 = false;

            for (am var43 : com.corrodinggames.rts.game.units.am.bE) {
               if (var43 instanceof al) {
                  var34++;
               } else {
                  var27++;
               }

               if (var43.bX == this.bs && var43.bP) {
                  this.b(var43.eo, var43.ep);
                  var37 = true;
               }
            }

            if (!var37) {
               for (am var44 : com.corrodinggames.rts.game.units.am.bE) {
                  if (var44.bX == this.bs && !var44.t() && !var44.u()) {
                     this.b(var44.eo, var44.ep);
                  }
               }
            }

            e("there are " + var27 + " units on this map and " + var34 + " trees");
         }

         this.B = com.corrodinggames.rts.gameFramework.be.c(this.am).b(this.ak());
         this.bU.a(this.bL, var2);
         this.bW.a(this.bL, var2);
         this.cf.a();
         this.bV.a();
         if (!var2) {
            com.corrodinggames.rts.gameFramework.d.a.a();
         }

         this.ca.a(var2);
         this.bS.a(var2);
         if (!var2) {
            this.bS.y();
            this.aG();
            if (this.bv) {
               this.bS.y();
            }
         } else {
            this.bS.y();
         }

         this.cc.a(this.bL);
         if (!var2) {
            this.bN.c();
         }

         this.bY.a();

         for (am var35 : com.corrodinggames.rts.game.units.am.bE) {
            if (var35 instanceof com.corrodinggames.rts.game.units.y) {
               com.corrodinggames.rts.game.units.y var38 = (com.corrodinggames.rts.game.units.y)var35;
               var38.c(false);
            }
         }

         this.B.e = true;
         this.C.a(this.am);
         this.bG = true;
         this.bH = false;
         this.bI = false;
         if (var3 != com.corrodinggames.rts.gameFramework.s.a && !this.bQ.hasPlayedGameOrSeenHelp) {
            this.bQ.hasPlayedGameOrSeenHelp = true;
            this.bQ.save();
         }

         for (int var29 = 0; var29 < 5; var29++) {
            System.gc();
         }

         if (!com.corrodinggames.rts.gameFramework.l.aU) {
            Log.a("RustedWarfare", "getNativeHeapSize" + String.valueOf(Debug.getNativeHeapSize()));
            Log.a("RustedWarfare", "getNativeHeapAllocatedSize" + String.valueOf(Debug.getNativeHeapAllocatedSize()));
            Log.a("RustedWarfare", "getNativeHeapFreeSize" + String.valueOf(Debug.getNativeHeapFreeSize()));
            Log.a("RustedWarfare", "Runtime.getRuntime().maxMemory()" + String.valueOf(Runtime.getRuntime().maxMemory()));
         }

         if (this.dk != null) {
            this.dk.a();
         }

         this.G = 0.0F;
         if (this.bX.F && this.bX.B) {
            com.corrodinggames.rts.gameFramework.l.e("Disabling network for singleplayer");
            this.bX.B = false;
         }

         if (!ax()) {
            if (var3 == com.corrodinggames.rts.gameFramework.s.c) {
               com.corrodinggames.rts.gameFramework.l.e("Not starting replay recording as we are loading a save");
            } else {
               this.cb.a(var2);
            }
         }

         if (com.corrodinggames.rts.gameFramework.k.l.m) {
         }
      }
   }

   private strictfp void aG() {
      this.bS.y();

      for (am var2 : com.corrodinggames.rts.game.units.am.bE) {
         if (var2.bX == this.bs && var2 instanceof com.corrodinggames.rts.game.units.y && var2.ak() && var2.s_() && var2.bT() && !var2.u() && !var2.t()) {
            com.corrodinggames.rts.gameFramework.l.e("selectAnyOnScreenBuilder: found builder");
            this.bS.j(var2);
            return;
         }
      }

      com.corrodinggames.rts.gameFramework.l.e("selectAnyOnScreenBuilder: no builder found");
   }

   @Override
   public strictfp void g() {
      com.corrodinggames.rts.gameFramework.utility.o var1 = com.corrodinggames.rts.gameFramework.w.dK();

      for (w var3 : var1) {
         var3.a();
      }

      com.corrodinggames.rts.game.units.am.bF();
      com.corrodinggames.rts.gameFramework.w.dK();
      int var6 = var1.size();
      if (var6 != 0) {
         com.corrodinggames.rts.gameFramework.l.a("SHOULD_NOT_HAPPEN: we still had " + var6 + " objects in gameObjectListForLogic after removeAll");

         for (w var4 : var1) {
            String var5 = "Object: " + var4.eh;
            if (var4 instanceof am) {
               var5 = ((am)var4).c();
            }

            com.corrodinggames.rts.gameFramework.l.a("Remaining object: " + var5);
         }

         if (com.corrodinggames.rts.gameFramework.l.B().aa()) {
            throw new RuntimeException("We still had " + var6 + " objects in gameObjectListForLogic after removeAll");
         }
      }

      com.corrodinggames.rts.game.units.am.bF().clear();
      com.corrodinggames.rts.gameFramework.w.dK().clear();
      com.corrodinggames.rts.game.units.custom.j.dD();
      this.W.clear();
   }

   public strictfp void b(boolean var1) {
      synchronized (this.aj) {
         if (this.ao != null) {
            this.ao.l();
         }

         this.bq = false;
         if (!var1) {
            this.cb.g();
         }

         this.bU.c();
         this.g();
         if (!av()) {
            this.bN.f();
         }

         this.bR.a(var1);
         if (this.bL != null) {
            this.bL.h();
            this.bL = null;
         }

         if (this.ce != null) {
            this.ce = null;
         }

         if (this.cc != null) {
            this.cc.b();
         }

         this.af = null;
         this.ag = null;
         this.j = 0;
         com.corrodinggames.rts.game.n.Y();
         this.a(com.corrodinggames.rts.gameFramework.g.f.a, com.corrodinggames.rts.gameFramework.g.c.a);
      }
   }

   @Override
   public strictfp void a(float var1, int var2) {
      synchronized (this.aj) {
         this.b(var1, var2);
      }
   }

   public strictfp void b(float var1, int var2) {
      if (this.bx == 2) {
         this.aF();
      } else if (this.bx % 10000 == 0 && this.bx != 0) {
         this.aF();
      }

      if (aL && !this.aS && at() && Debug.getNativeHeapAllocatedSize() > 209715200L) {
         com.corrodinggames.rts.gameFramework.l.e(
            "getNativeHeapAllocatedSize: " + com.corrodinggames.rts.gameFramework.f.g((int)Debug.getNativeHeapAllocatedSize())
         );
         this.aS = true;
      }

      this.aE();
      this.eb.a();
      this.ec.b();
      this.cd.a(com.corrodinggames.rts.gameFramework.bs.a);
      this.bX.b(var1);
      this.ao = this.ap;
      if (this.ao.b()) {
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.b);

         while (this.k.peek() != null) {
            Runnable var3 = (Runnable)this.k.poll();
            var3.run();
         }

         if (!this.bG) {
            if (!this.aq) {
               Log.d("RustedWarfare", "game running without a loaded level!!!");
               this.h();

               try {
                  Thread.sleep(10L);
               } catch (InterruptedException var21) {
                  var21.printStackTrace();
               }
            }
         } else {
            this.bq = true;
            if (!this.F && this.bx > 5) {
               this.F = true;
               boolean var25 = false;
               if (this.bQ.numIncompleteLoadAttempts > 1) {
                  var25 = true;
               }

               this.bQ.numIncompleteLoadAttempts = 0;
               if (this.ee) {
                  this.bQ.numLoadsSinceRunningGameOrNormalExit = 0;
               }

               this.bQ.save();
               if (this.ee && (this.ef || this.bZ.c() > 0)) {
                  if (this.eg != null) {
                     this.c("Safe mode", "Started game in safe mode due to " + this.eg + ". Mods have been disabled.");
                  } else if (var25) {
                     this.c("Safe mode", "Started game in safe mode due to failed loading attempts. Mods have been disabled.");
                  } else {
                     this.c("Safe mode", "Started game in safe mode due to multiple loads without starting a game or exiting. Mods have been disabled.");
                  }
               }
            }

            if (!this.bH && this.bG && this.bQ.numLoadsSinceRunningGameOrNormalExit != 0) {
               this.bQ.numLoadsSinceRunningGameOrNormalExit = 0;
               this.bQ.save();
            }

            this.ca.b();
            float var26 = this.cV * this.cY;
            if (var26 != this.cX) {
               float var4 = this.da / this.cX + this.cy;
               float var5 = this.db / this.cX + this.cz;
               this.cX = var26;
               this.k();
               if (this.cZ) {
                  float var6 = this.da / this.cX + this.cy;
                  float var7 = this.db / this.cX + this.cz;
                  this.a(this.cy - (var6 - var4), this.cz - (var7 - var5));
                  this.cZ = false;
               }
            }

            if (this.cr != 0.0F || this.cs != 0.0F) {
               float var27 = 3.0F * var1;
               float var34 = 0.0F;
               if (this.cr > 0.0F) {
                  var34 = com.corrodinggames.rts.gameFramework.f.g(this.cr, var27);
               }

               if (this.cr < 0.0F) {
                  var34 = com.corrodinggames.rts.gameFramework.f.f(this.cr, -var27);
               }

               var34 += 0.15F * this.cr;
               float var37 = 0.0F;
               if (this.cs > 0.0F) {
                  var37 = com.corrodinggames.rts.gameFramework.f.g(this.cs, var27);
               }

               if (this.cs < 0.0F) {
                  var37 = com.corrodinggames.rts.gameFramework.f.f(this.cs, -var27);
               }

               var37 += 0.15F * this.cs;
               if (com.corrodinggames.rts.gameFramework.f.c(this.cr) <= var27) {
                  var34 = this.cr;
                  this.cr = 0.0F;
               } else {
                  this.cr -= var34;
               }

               if (com.corrodinggames.rts.gameFramework.f.c(this.cs) <= var27) {
                  var37 = this.cs;
                  this.cs = 0.0F;
               } else {
                  this.cs -= var37;
               }

               this.cy += var34;
               this.cz += var37;
               this.a(this.cy, this.cz);
               this.Q();
            }

            if (this.cR != this.cS) {
               this.k();
            }

            if (var1 > 3.0F) {
               var1 = 3.0F;
            }

            if (var1 < 0.0F) {
               var1 = 0.0F;
            }

            if (this.bu >= 0.0F) {
               var1 = this.bu;
            }

            this.bA = (int)(this.bA + var1 * 16.666666F);
            this.d(var1);
            this.q += var2;
            this.r++;
            if (this.r >= 40) {
               if (this.q == 0) {
                  this.q = 1;
               }

               this.s = (int)(this.r * 1000 / this.q + 0.5F);
               this.t = (float)this.q / this.r;
               this.q = 0;
               this.r = 0;
               if (this.bQ.showFps) {
                  this.u = this.s + "fps";
               }
            }

            this.aj();

            for (int var28 = 0; var28 < this.dM.length; var28++) {
               this.dM[var28] = true;
            }

            this.dh = com.corrodinggames.rts.gameFramework.f.a(this.dh, 0.1F * var1);
            this.di = com.corrodinggames.rts.gameFramework.f.a(this.di, 0.1F * var1);
            this.dh = com.corrodinggames.rts.gameFramework.f.b(this.dh, 5.0F);
            this.di = com.corrodinggames.rts.gameFramework.f.b(this.di, 5.0F);
            this.bS.a(var1);
            this.Q();
            com.corrodinggames.rts.game.b.b.f();
            if (this.bX.B) {
               float var29 = var1;
               if (this.cb.v != 1) {
                  var29 *= this.cb.v;
               }

               this.bX.a(var29);
               if (!this.a(true) && !this.bX.Y) {
                  this.G += var29;

                  while (this.G > this.bX.c()) {
                     if (this.bX.I()) {
                        this.bX.Y = true;
                        break;
                     }

                     this.G = this.G - this.bX.c();
                     this.bX.a(this.bX.c(), false);
                     if (this.bX.Y) {
                        break;
                     }

                     this.a(this.bX.c());
                  }

                  if (!this.bX.C) {
                     if (this.bX.af || this.bX.ad) {
                        if (this.bX.af && this.bX.ad && this.bx < this.bX.X - this.bX.Q - 5) {
                           this.bX.d("nearly within frame range");
                           this.bX.af = false;
                        }

                        if (this.bx > this.bX.X - 6) {
                           this.bX.d("we have back within frame range");
                           this.bX.af = false;
                           this.bX.ad = false;
                        }
                     }

                     if (!this.bX.ad && this.bx < this.bX.X - this.bX.Q - 10) {
                        this.bX.d("we are slightly out of frame range, speeding up");
                        this.bX.ad = true;
                     }

                     if (!this.bX.af && this.bx < this.bX.X - this.bX.Q - 30) {
                        this.bX.d("we are out of frame range, fast forwarding (" + this.bx + "->" + this.bX.X + ")");
                        this.bX.af = true;
                     }

                     if (!this.bX.af && this.bX.ad) {
                        this.bX.ae += var1;
                        if (this.bX.ae > this.bX.c() * 3.0F) {
                           this.bX.ae = 0.0F;
                           this.bX.a(this.bX.c(), true);
                           if (!this.bX.Y) {
                              this.a(this.bX.c());
                           }
                        }
                     }

                     if (this.bX.af) {
                        this.bX.a(this.bX.c(), true);
                        if (!this.bX.Y) {
                           this.a(this.bX.c());
                        }
                     }

                     if (this.bx < this.bX.X - 90) {
                        this.bX.a(this.bX.c(), true);
                        if (!this.bX.Y) {
                           this.a(this.bX.c());
                        }
                     }

                     if (this.bx < this.bX.X - 120) {
                        this.bX.a(this.bX.c(), true);
                        if (!this.bX.Y) {
                           this.a(this.bX.c());
                        }
                     }

                     if (this.bx < this.bX.X - 600) {
                        this.bX.a(this.bX.c(), true);
                        if (!this.bX.Y) {
                           this.a(this.bX.c());
                        }
                     }
                  }
               }
            } else if (this.cb.i()) {
               float var30 = var1;
               if (this.cb.v != 1) {
                  var30 *= this.cb.v;
               }

               if (this.bt != 1.0F) {
                  var30 *= this.bt;
               }

               if (!this.a(false)) {
                  this.G += var30;

                  while (this.G > this.bX.c()) {
                     this.G = this.G - this.bX.c();
                     if (this.bX.I()) {
                        break;
                     }

                     this.a(this.bX.c());
                  }
               }

               if (this.G > 100.0F) {
                  this.G = 100.0F;
               }

               if (this.G < 0.0F) {
                  this.G = 0.0F;
               }
            } else if (!this.a(false)) {
               this.a(var1);
            }

            if (this.a(false)) {
               try {
                  Thread.sleep(2L);
               } catch (Exception var22) {
               }
            }

            this.bU.a(var1);
            this.bM.b(var1);
            this.bN.a(var1);
            this.bT.b();
            com.corrodinggames.rts.gameFramework.o.a.a().a(var1);
            this.cd.b(com.corrodinggames.rts.gameFramework.bs.b);
            this.cd.a(com.corrodinggames.rts.gameFramework.bs.c);
            if (!this.dv) {
               if (this.bO.a()) {
                  this.a(null, var1);
               } else if (this.ao.n()) {
                  com.corrodinggames.rts.gameFramework.m.l var31 = this.ao.b(true);
                  this.a(var31, var1);
               } else {
                  com.corrodinggames.rts.appFramework.f var32 = this.ao;
                  this.ao.a(var1, var2);
                  if (var32.c() && !var32.e()) {
                     synchronized (var32.g()) {
                        if (var32.c() && !var32.e()) {
                           this.cd.a(com.corrodinggames.rts.gameFramework.bs.w);
                           com.corrodinggames.rts.gameFramework.m.l var39 = var32.b(true);
                           this.cd.b(com.corrodinggames.rts.gameFramework.bs.w);

                           try {
                              if (!var32.e()) {
                                 if (var39 != null) {
                                    if (var39.c()) {
                                       com.corrodinggames.rts.gameFramework.l.e("gameengine draw: bufferedCanvas drawn on");
                                    }

                                    var39.a(true);
                                 }

                                 if (var39 == null) {
                                    com.corrodinggames.rts.gameFramework.l.f("GameEngine gameViewCanvas is null after lockCanvas - " + var32.hashCode());
                                 }

                                 this.a(var39, var1);
                                 this.bO.a((com.corrodinggames.rts.gameFramework.m.l)null);
                              }
                           } finally {
                              if (var39 != null) {
                                 try {
                                    var32.a(var39, true);
                                 } catch (IllegalArgumentException var19) {
                                    var19.printStackTrace();
                                    com.corrodinggames.rts.gameFramework.l.f("GameEngine catch currentGameView - " + var32.hashCode());
                                    com.corrodinggames.rts.gameFramework.l.f("GameEngine catch currentGameView.gameThreadSync - " + var32.g().hashCode());
                                    var32.h();
                                 } catch (IllegalStateException var20) {
                                    var20.printStackTrace();
                                    com.corrodinggames.rts.gameFramework.l.f("GameEngine catch currentGameView - " + var32.hashCode());
                                    com.corrodinggames.rts.gameFramework.l.f("GameEngine catch currentGameView.gameThreadSync - " + var32.g().hashCode());
                                 }
                              }
                           }
                        }
                     }
                  }

                  this.ao.b(var1, var2);
               }
            }

            this.dv = false;
            this.Z();
            this.cd.b(com.corrodinggames.rts.gameFramework.bs.c);
            if (this.du) {
               this.du = false;
               Integer var33 = l(this.dl);
               String var36 = null;
               if (var33 != null) {
                  var36 = m(this.dl);
               }

               if (this.bX.B) {
                  var36 = null;
                  new i$a(this).start();
               }

               if (var36 != null) {
                  com.corrodinggames.rts.gameFramework.l.e("gotoNextLevel: Loading next level: " + var36);
                  this.dl = var36;
                  this.bS.h.b();
                  this.a(true, false, com.corrodinggames.rts.gameFramework.s.b);
               } else {
                  com.corrodinggames.rts.gameFramework.l.e("gotoNextLevel: No next level, finishing");
                  this.bG = false;
                  com.corrodinggames.rts.appFramework.g var40 = this.ao.i();
                  if (var40 != null) {
                     var40.b();
                     var40.m();
                  } else {
                     com.corrodinggames.rts.gameFramework.l.e("gotoNextLevel: Error getInGameActivity==null");
                  }
               }
            }

            if (!this.aq && this.bE && !this.i) {
               e("starting method trace");
               Debug.startMethodTracing("lukeTrace", 110000000);
               this.i = true;
            }

            this.bF = true;
            this.ed.a();
            this.cd.b(com.corrodinggames.rts.gameFramework.bs.a);
            this.cd.b();
         }
      }
   }

   public strictfp void h() {
      com.corrodinggames.rts.appFramework.g var1 = this.ao.i();
      if (var1 != null) {
         if (!var1.c()) {
            var1.b();
         } else {
            com.corrodinggames.rts.gameFramework.l.b("stopAndClose: inGameActivity is isFinishing");
         }
      } else {
         com.corrodinggames.rts.gameFramework.l.b("stopAndClose: Error getInGameActivity==null");
      }
   }

   public strictfp void a(float var1) {
      if (this.ay() && var1 < 0.1F) {
         com.corrodinggames.rts.gameFramework.j.ad.g("updateAllGame1: deltaSpeed:" + var1 + " frame:" + this.bx + " network.currentStepRate:" + this.bX.c());
      }

      if (this.bt != 1.0F && !this.bX.B && !this.cb.i()) {
         var1 *= this.bt;
      }

      var1 *= this.H;
      this.I = var1 + 2.0F;
      this.J = var1;
      this.bX.c(var1);
      this.by = (int)(this.by + var1 * 16.666666F);
      this.cf.c();
      this.cb.a(var1);
      this.bx++;
      com.corrodinggames.rts.game.n.g(var1);
      if (this.bL != null) {
         this.bL.e(var1);
      }

      if (this.ay() && var1 < 0.1F) {
         com.corrodinggames.rts.gameFramework.j.ad.g("updateAllGame2: deltaSpeed:" + var1 + " frame:" + this.bx);
      }

      com.corrodinggames.rts.game.units.am.bF();
      com.corrodinggames.rts.gameFramework.utility.o var2 = com.corrodinggames.rts.gameFramework.w.dK();
      Object[] var3 = var2.b();
      int var4 = var2.size();
      boolean var5 = this.ay();

      for (int var6 = 0; var6 < var4; var6++) {
         w var7 = (w)var3[var6];
         if (var5 && var1 != this.J) {
            com.corrodinggames.rts.gameFramework.j.ad.h(
               "JIT bug detected, attempting to correct. before object:" + var7.eh + " frame:" + this.bx + " deltaSpeed:" + var1
            );
            var1 = this.J;
         }

         var7.a(var1);
      }

      if (this.ay() && var1 < 0.1F) {
         com.corrodinggames.rts.gameFramework.j.ad.g("updateAllGame3: deltaSpeed:" + var1 + " frame:" + this.bx);
      }

      int var14 = var2.a.size();

      for (int var15 = 0; var15 < var14; var15++) {
         com.corrodinggames.rts.gameFramework.utility.r var8 = (com.corrodinggames.rts.gameFramework.utility.r)var2.a.get(var15);
         if (var8.a == com.corrodinggames.rts.gameFramework.utility.q.a) {
            w var9 = (w)var8.b;
            if (!var9.ej) {
               var9.a(var1);
            }
         }
      }

      this.cd.a(com.corrodinggames.rts.gameFramework.bs.m);
      this.cc.a();
      this.cd.b(com.corrodinggames.rts.gameFramework.bs.m);
      com.corrodinggames.rts.game.units.y.g(var1);
      com.corrodinggames.rts.game.units.custom.j.s(var1);
      com.corrodinggames.rts.game.units.custom.j.a(var1, 0);
      this.j++;
      if (this.j >= 1000) {
         this.j = 0;
         int var16 = 0;

         for (am var19 : com.corrodinggames.rts.game.units.am.bF()) {
            if (var19.bV && !(var19 instanceof al)) {
               var16++;
            }
         }

         byte var18 = 70;
         if (var16 > 70) {
            for (am var11 : com.corrodinggames.rts.game.units.am.bF()) {
               if (var11 instanceof am) {
                  am var12 = var11;
                  if (var12.bV && !(var12 instanceof al) && var12.bW < this.by - 30000 && var16 > 70) {
                     var12.a();
                     var16--;
                  }
               }
            }
         }
      }

      this.cd.a(com.corrodinggames.rts.gameFramework.bs.l);
      com.corrodinggames.rts.game.n.f(var1);
      this.cd.b(com.corrodinggames.rts.gameFramework.bs.l);
      com.corrodinggames.rts.gameFramework.d.a.a(var1);
      this.bR.a(var1);
      this.D.a(var1);
      com.corrodinggames.rts.gameFramework.utility.y.a(var1);
      if (this.ce != null) {
         this.ce.c(var1);
      }

      this.cd.a(com.corrodinggames.rts.gameFramework.bs.o);
      this.bV.a(var1);
      this.cd.b(com.corrodinggames.rts.gameFramework.bs.o);
      this.cd.a(com.corrodinggames.rts.gameFramework.bs.n);
      this.bW.a(var1);
      this.cd.b(com.corrodinggames.rts.gameFramework.bs.n);
      this.bU.b(var1);
      if (this.cg != null) {
         this.cg.b();
      }

      this.bY.b();
   }

   public strictfp void a(com.corrodinggames.rts.gameFramework.m.l var1, float var2) {
      synchronized (this.ak) {
         this.b(var1, var2);
      }
   }

   public strictfp boolean i() {
      if (this.K == null) {
         this.K = new j("assets/shaders/post_base.frag");
      }

      if (this.L == null) {
         this.L = new j("assets/shaders/post_displacement.frag");
      }

      this.K.a(this.bO);
      this.L.a(this.bO);
      if (!this.K.g && !this.L.g) {
         return true;
      }

      if (!this.M) {
         this.M = true;
         com.corrodinggames.rts.gameFramework.l.e("setupPostprocessing: failed");
      }

      return false;
   }

   public strictfp void a(j var1) {
      if (this.N != null) {
         throw new RuntimeException("Layer already enabled");
      }

      this.N = this.bO;
      this.bO = var1.b;
      this.bO.i();
      this.bO.a(new Rect(0, 0, this.bO.m(), this.bO.n()));
      this.bO.b(var1.f, var1.e);
   }

   public strictfp void b(j var1) {
      if (this.N == null) {
         throw new RuntimeException("Layer not enabled");
      }

      this.bO.j();
      this.bO.p();
      this.bO = this.N;
      this.N = null;
      this.bO.b(var1.f, var1.e);
   }

   public strictfp void b(com.corrodinggames.rts.gameFramework.m.l var1, float var2) {
      if (var1 == null) {
         b("drawAll", "canvas is null, not may not be available yet");
      } else if (!aB) {
         this.bO.a(var1);
         this.bO.a(this.ao.d());
         this.bO.g();
         this.bz++;
         com.corrodinggames.rts.gameFramework.m.h.G = 0.0F;
         if (this.du) {
            this.bO.b(Color.a(0, 0, 0));
            this.bO.a("Loading..", this.co, this.cp, this.dp);
         } else {
            float var3 = this.cn;
            if (var3 != 1.0F) {
               this.bO.i();
               this.bO.a(var3, var3);
            }

            boolean var4 = com.corrodinggames.rts.gameFramework.l.aA();
            if (var4 && this.h(113) && this.h(44)) {
               var4 = false;
            }

            if (var4) {
               boolean var5 = this.i();
               if (!var5) {
                  var4 = false;
               }
            }

            if (var4) {
               this.a(this.K);

               try {
                  this.bO.b(Color.a(0, 0, 0));
                  this.cd.a(com.corrodinggames.rts.gameFramework.bs.d);
                  this.c(null, var2);
                  this.cd.b(com.corrodinggames.rts.gameFramework.bs.d);
               } finally {
                  this.b(this.K);
               }

               this.K.b();
               if (!this.L.a()) {
                  this.a(this.L);

                  int var14;
                  try {
                     this.bO.b(Color.a(128, 128, 255));
                     this.R();
                     var14 = this.bR.a(var2, 3);
                     this.bR.l = null;
                  } finally {
                     this.b(this.L);
                  }

                  if (var14 > 0) {
                     float var6 = this.bO.s();
                     this.L.d.a("screenBase", this.K.a);
                     this.L.d.b("screenBaseSize", this.K.a);
                     this.L.d.a("u_resolution", this.cl, this.cm);
                     this.L.d.a("u_offsetBy", 0.2F * this.cX);
                     this.L.d.a("u_uiScaling", var6);
                     this.L.b();
                  }
               }
            } else {
               this.cd.a(com.corrodinggames.rts.gameFramework.bs.d);
               this.c(var1, var2);
               this.cd.b(com.corrodinggames.rts.gameFramework.bs.d);
            }

            if (!this.A()) {
               this.cd.a(com.corrodinggames.rts.gameFramework.bs.f);
               this.d(var1, var2);
               this.cd.b(com.corrodinggames.rts.gameFramework.bs.f);
            }

            if (this.bQ.showFps && this.cT == 0.0F && !this.cU && !this.cS) {
               this.bO.a(this.u, 100.0F, 35.0F, this.m);
            }

            if (f != null) {
               this.bO.a(f, 100.0F, 85.0F, this.m);
            }

            if (!this.aq && (this.bO.d() != null || com.corrodinggames.rts.gameFramework.l.aW)) {
               this.bS.c(var2);
            }

            if (!this.A()) {
               this.bR.a(var2, 4);
            }

            com.corrodinggames.rts.game.units.custom.j.dE();
            this.bO.h();
            if (var3 != 1.0F) {
               var1.a();
            }
         }
      }
   }

   public strictfp boolean j() {
      if (!this.bQ.showUnitIcons) {
         return false;
      } else if (this.cX < 0.7 && this.cE >= this.bL.i() - 5.0F && this.cB >= this.bL.j() - 5.0F) {
         return true;
      } else if (C()) {
         return this.cX < 0.1;
      } else {
         return av() ? this.cX < 0.27 : this.cX < 0.4;
      }
   }

   public strictfp void b(float var1) {
      boolean var2 = false;
      if (this.cQ.a < 0 || this.cQ.b < 0 || this.cQ.c > this.bL.i() || this.cQ.d > this.bL.j()) {
         var2 = true;
      }

      if (var2) {
         this.bO.b(Color.a(0, 0, 0));
      }
   }

   public strictfp void c(float var1) {
   }

   public strictfp void c(com.corrodinggames.rts.gameFramework.m.l var1, float var2) {
      if (this.bG) {
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.h);
         this.X.b();
         this.dw = 0;
         boolean var3 = false;
         w[] var4 = com.corrodinggames.rts.game.units.am.er.a();
         int var5 = com.corrodinggames.rts.gameFramework.w.er.size();

         for (int var6 = 0; var6 < var5; var6++) {
            w var7 = var4[var6];
            boolean var8 = var7.el;
            boolean var9 = var7.a(this);
            var7.el = var9;
            if (var8 != var9) {
               var3 = true;
            }

            if (var9) {
               this.X.a(var7);
            }
         }

         if (this.W.size() != this.X.size()) {
            var3 = true;
         }

         this.cd.b(com.corrodinggames.rts.gameFramework.bs.h);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.i);
         if (var3) {
            com.corrodinggames.rts.gameFramework.utility.s var12 = this.W;
            this.W = this.X;
            this.X = var12;
         }

         if (!this.j()) {
            Collections.sort(this.W, com.corrodinggames.rts.gameFramework.w.ei);
         }

         this.cd.b(com.corrodinggames.rts.gameFramework.bs.i);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.q);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.s);
         this.bO.i();
         this.bO.a(this.cK);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.s);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.r);
         this.b(var2);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.r);
         if (this.bQ.renderFancyWater) {
            if (this.O == null) {
               this.O = this.bO.a(R$drawable.water_cloud);
            }

            if (this.P == null) {
               this.P = this.bO.a(R$drawable.water_layer1);
            }

            if (this.Q == null) {
               this.Q = this.bO.a(R$drawable.water_layer2);
            }

            this.S.a(this.cK);
            this.R += 0.05F * var2;
            if (this.R > 100.0F) {
               this.R -= 100.0F;
            }

            this.bO.a(this.O, this.S, null, this.cu / 6, this.cv / 6, 1, 1);
            this.S.a(this.cL);
            this.T.a(this.cL);
            this.bO.i();
            this.R();
            this.bO.a(this.Q, this.T, null, this.cu + this.R, this.cv + this.R, 0, 0);
            this.bO.a(this.P, this.T, null, this.cu, this.cv, 0, 0);
            this.bO.j();
         }

         this.cd.a(com.corrodinggames.rts.gameFramework.bs.t);
         if (this.bL != null && this.ar()) {
            this.bL.d(var2);
         }

         this.cd.b(com.corrodinggames.rts.gameFramework.bs.t);
         this.R();
         this.bO.a(this.cL);
         boolean var13 = this.j();
         this.bU.c(var2);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.q);
         w[] var14 = this.W.a();
         int var15 = this.W.size();
         this.dc = true;
         this.dd = true;
         this.de = true;
         this.df = true;
         this.dg = true;
         if (this.cX < 0.45) {
            this.de = false;
            this.dc = false;
            this.dg = false;
         }

         if (this.cX < 0.3) {
            this.df = false;
            this.dd = false;
         }

         if (!var13) {
            for (int var16 = 0; var16 < var15; var16++) {
               w var10 = var14[var16];
               if (var10.em == 0) {
                  var10.c(var2);
               }
            }
         }

         com.corrodinggames.rts.gameFramework.d.a.b(var2);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.g);
         this.bR.b(var2);
         this.bR.a(var2, 1);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.g);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.p);
         if (var13) {
            if (this.bS.q() == 0) {
               com.corrodinggames.rts.game.units.am.bI.a(255, 195, 195, 195);
               com.corrodinggames.rts.game.units.am.bJ.a(255, 255, 255, 255);
            } else {
               com.corrodinggames.rts.game.units.am.bI.a(175, 175, 175, 175);
               com.corrodinggames.rts.game.units.am.bJ.a(255, 255, 255, 255);
            }

            for (int var17 = 0; var17 < var15; var17++) {
               w var24 = var14[var17];
               if (!var24.f(var2)) {
                  var24.c(var2);
               }
            }

            for (int var18 = 0; var18 < var15; var18++) {
               w var25 = var14[var18];
               var25.a(var2, true);
               var25.p(var2);
            }
         } else {
            for (int var19 = 0; var19 < var15; var19++) {
               w var26 = var14[var19];
               var26.d(var2);
            }

            for (int var20 = 0; var20 < var5; var20++) {
               w var27 = var4[var20];
               if (!var27.el) {
                  if (!(var27 instanceof am)) {
                     continue;
                  }

                  am var11 = (am)var27;
                  if (!var11.cG || var11.bX != this.bs && !var11.cf()) {
                     continue;
                  }
               }

               var27.e(var2);
               if (!var27.el) {
                  var27.p(var2);
               }
            }

            for (int var21 = 0; var21 < var15; var21++) {
               w var28 = var14[var21];
               if (var28.em != 0 && var28.em != 10) {
                  var28.c(var2);
               }
            }

            for (int var22 = 0; var22 < var15; var22++) {
               w var29 = var14[var22];
               var29.a(var2, false);
               var29.p(var2);
            }

            com.corrodinggames.rts.game.n.h(var2);
         }

         this.de = true;
         this.df = true;
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.p);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.g);
         this.bR.a(var2, 2);
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.g);

         for (int var23 = 0; var23 < var15; var23++) {
            w var30 = var14[var23];
            if (var30.em == 10) {
               var30.c(var2);
            }
         }

         this.D.b(var2);
         if (this.ce != null) {
            this.ce.a(var2);
         }

         this.c(var2);
         com.corrodinggames.rts.gameFramework.utility.y.b(var2);
         this.cc.c(var2);
         this.cd.a(com.corrodinggames.rts.gameFramework.bs.e);
         this.bO.j();
         this.cd.b(com.corrodinggames.rts.gameFramework.bs.e);
      }
   }

   public strictfp void d(com.corrodinggames.rts.gameFramework.m.l var1, float var2) {
      this.bS.b(var2);
      if (this.ce != null) {
         this.ce.b(var2);
      }

      this.bW.e(var2);
      if (this.bQ.showFps && this.cT == 0.0F) {
         this.cd.c();
      }

      if (this.ch) {
         this.bO.a("Look Mode", this.co, this.cp, this.dp);
      }

      if (this.bm) {
         byte var3 = 20;

         for (int var4 = 0; var4 < com.corrodinggames.rts.game.n.c; var4++) {
            n var5 = com.corrodinggames.rts.game.n.k(var4);
            if (var5 != null && var5 instanceof com.corrodinggames.rts.game.a.a) {
               com.corrodinggames.rts.game.a.a var6 = (com.corrodinggames.rts.game.a.a)var5;
               this.bO.a(var6.k + "| c:" + var6.o, 20.0F, var3, this.dn);
               var3 += 20;
            }
         }
      }
   }

   public strictfp void k() {
      this.cj = this.W();
      this.X();
      this.co = this.cl / 2.0F;
      this.cp = this.cm / 2.0F;
      this.cq = (int)(this.cm / 3.0F);
      if (av()) {
         this.cq = (int)(this.cm / 2.5F);
      }

      float var1 = (int)(this.cl / 3.0F);
      if (this.cq > var1) {
         this.cq = var1;
      }

      int var2 = (int)(250.0F * this.cj);
      this.cq = com.corrodinggames.rts.gameFramework.f.b((float)this.cq, (float)60.0F, (float)var2);
      float var3 = this.cy + this.cI;
      float var4 = this.cz + this.cJ;
      if (this.cS) {
         this.cF = this.cl;
         this.cG = this.cl;
      } else {
         this.cG = this.cl - this.cq + 1.0F;
         if (com.corrodinggames.rts.gameFramework.f.g.bO) {
            this.cF = this.cl;
         } else {
            this.cF = this.cG;
         }
      }

      if (this.cF < 1.0F) {
         this.cF = 1.0F;
      }

      if (this.cG < 1.0F) {
         this.cG = 1.0F;
      }

      if (this.cR != this.cS) {
         if (!this.cS) {
            var3 -= this.cq / 2.0F / this.cX;
         } else {
            var3 += this.cq / 2.0F / this.cX;
         }
      }

      this.cR = this.cS;
      this.cH = this.cm;
      this.cA = this.cF / this.cX;
      this.cB = this.cH / this.cX;
      this.cE = this.cG / this.cX;
      this.cI = this.cA / 2.0F;
      this.cJ = this.cB / 2.0F;
      this.cK.a(0, 0, (int)this.cF, (int)this.cH);
      this.cL.a(0, 0, (int)this.cA + 1, (int)this.cB + 1);
      this.cM.a(0.0F, 0.0F, this.cA + 1.0F, this.cB + 1.0F);
      this.a(var3 - this.cI, var4 - this.cJ);
   }

   @Override
   public strictfp void b(int var1, int var2) {
      this.a(var1, var2, 1.0F);
   }

   public strictfp void a(int var1, int var2, float var3) {
      this.cl = var1;
      this.cm = var2;
      this.cn = var3;
      this.k();
   }

   @Override
   public strictfp String l() {
      if (com.corrodinggames.rts.gameFramework.l.aX) {
         return "com.corrodinggames.rts.java";
      } else if (com.corrodinggames.rts.gameFramework.l.aY) {
         return "com.corrodinggames.rts.gdx";
      } else if (aU) {
         return "com.corrodinggames.rts.server";
      } else {
         return this.am == null ? "<null context>" : this.am.h();
      }
   }

   @Override
   public strictfp String m() {
      if (com.corrodinggames.rts.gameFramework.l.aX) {
         return "java";
      }

      if (com.corrodinggames.rts.gameFramework.l.aY) {
         return "java-gdx";
      }

      if (aU) {
         return "dedicatedServer";
      }

      if (this.am == null) {
         return "<null context>";
      }

      try {
         PackageManager var1 = this.am.f();
         return var1.getInstallerPackageName(this.l());
      } catch (IllegalArgumentException var3) {
         return "IllegalArgumentException: " + var3.getMessage();
      }
   }

   @Override
   public strictfp boolean n() {
      return this.v().contains("p");
   }

   @Override
   public strictfp int c(boolean var1) {
      if (!aU && !var1) {
         try {
            PackageInfo var2 = this.am.f().getPackageInfo(this.am.h(), 0);
            return var2.versionCode;
         } catch (NameNotFoundException var4) {
            throw new RuntimeException(var4);
         }
      } else {
         return 176;
      }
   }

   public strictfp String o() {
      if (!at()) {
         return null;
      }

      try {
         PackageInfo var1 = this.am.f().getPackageInfo(this.am.h(), 64);
         Signature[] var2 = var1.signatures;
         int var3 = var2.length;
         byte var4 = 0;
         if (var4 < var3) {
            Signature var5 = var2[var4];
            return com.corrodinggames.rts.gameFramework.f.b(var5.toByteArray());
         } else {
            return null;
         }
      } catch (NameNotFoundException var7) {
         throw new RuntimeException(var7);
      }
   }

   @Override
   public strictfp boolean p() {
      if (!com.corrodinggames.rts.gameFramework.l.aZ) {
         if (this.q()) {
            return true;
         }

         if (aV) {
            return true;
         }
      }

      return false;
   }

   public strictfp boolean q() {
      return com.corrodinggames.rts.game.units.y.class.getSimpleName().equals("OrderableUnit");
   }

   @Override
   public strictfp String r() {
      String var1 = this.t();
      if ("" != null && !"".equals("")) {
         var1 = var1 + "-";
      }

      return var1;
   }

   @Override
   public strictfp void s() {
      a = null;
      this.t();
   }

   @Override
   public strictfp String t() {
      if (a != null) {
         return a;
      }

      String var1 = "v" + this.u();
      if (!com.corrodinggames.rts.gameFramework.l.as || aV) {
         var1 = "DEBUG BUILD - " + var1;
      } else if (com.corrodinggames.rts.gameFramework.l.at) {
         var1 = "TESTING BUILD - " + var1;
      } else if (var1.contains("p")) {
         var1 = "BETA VERSION - " + var1;
      }

      if (!com.corrodinggames.rts.gameFramework.l.aZ && this.q()) {
         var1 = "RAW - " + var1;
      }

      a = var1;
      return a;
   }

   @Override
   public strictfp String u() {
      return "1.15";
   }

   @Override
   public strictfp String v() {
      return "1.15";
   }

   public strictfp synchronized void w() {
      this.ac = false;
      if (this.ab != null) {
         this.ab.cancel();
         this.ab = null;
      }
   }

   @Override
   public strictfp synchronized void a(Activity var1, com.corrodinggames.rts.appFramework.f var2, boolean var3) {
      synchronized (this.ad) {
         if (!aU) {
            var2.a();
         }

         this.an = var1;
         this.aq = var3;
         this.cS = this.aq;
         if (var3 && !this.bG && !this.bI && !com.corrodinggames.rts.gameFramework.l.ay && !this.bX.B) {
            this.x();
         }

         com.corrodinggames.rts.appFramework.f var5 = this.ap;
         if (this.ao == null) {
            this.ao = var2;
         }

         this.ap = var2;
         if (var5 != null && var5 != var2) {
            var5.j();
         }

         if (var2 != null) {
            var2.m();
         }

         if (this.bS != null) {
            this.bS.e();
         }

         this.w();
         this.J();
      }
   }

   @Override
   public strictfp synchronized void x() {
      if (this.ae <= 20) {
         byte var1 = 3;
         int var2 = this.bQ.nextBackgroundMap++;
         if (this.bQ.nextBackgroundMap > 3) {
            this.bQ.nextBackgroundMap = 1;
         }

         this.bQ.save();
         var2 = com.corrodinggames.rts.gameFramework.f.b(var2, 1, 3);
         this.dm = null;
         this.dl = "maps/menu_background/menu" + var2 + ".tmx";

         try {
            com.corrodinggames.rts.game.n.b(10, true);
         } catch (IOException var5) {
            throw new RuntimeException(var5);
         }

         for (int var3 = 0; var3 < com.corrodinggames.rts.game.n.c; var3++) {
            com.corrodinggames.rts.game.a.a var4 = new com.corrodinggames.rts.game.a.a(var3);
            if (var3 == 0) {
               this.bs = var4;
            }
         }

         this.a(false, com.corrodinggames.rts.gameFramework.s.a);
         this.bH = true;
         this.bS.y();
         if (!this.bG) {
            com.corrodinggames.rts.gameFramework.l.g("Menu load failed");
            this.ae++;
         }
      }
   }

   strictfp void d(float var1) {
      if (this.aq && !this.bH) {
         if (this.ag == null) {
            this.ag = this.y();
            if (this.af == this.ag) {
               this.ag = null;
            }
         }

         if (this.af == null) {
            this.af = this.ag;
            this.ag = null;
         }

         if (this.ah != 0.0F && this.ag != null) {
            this.a(var1, this.ag.eo, this.ag.ep, this.ah * 0.5F);
         }

         if (this.af != null) {
            boolean var2 = this.a(var1, this.af.eo, this.af.ep, (1.0F - this.ah) * 0.5F);
            float var3 = com.corrodinggames.rts.gameFramework.f.a(this.cy + this.cI, this.cz + this.cJ, this.af.eo, this.af.ep);
            if (var3 < 6400.0F) {
               var2 = true;
            }

            if (var2) {
               this.ai = true;
            }
         }

         if (this.ai) {
            this.ah += 0.01F * var1;
            if (this.ah >= 1.0F) {
               this.ah = 0.0F;
               this.af = null;
               this.ai = false;
            }
         }
      }
   }

   strictfp am a(n var1) {
      int var2 = 0;

      for (am var4 : com.corrodinggames.rts.game.units.am.bE) {
         if (!var4.u() && (var4.bX == var1 || var1 == null)) {
            var2++;
         }
      }

      if (var2 > 0) {
         int var7 = com.corrodinggames.rts.gameFramework.f.a(0, var2 - 1);
         int var8 = 0;

         for (am var6 : com.corrodinggames.rts.game.units.am.bE) {
            if (!var6.u() && (var6.bX == var1 || var1 == null)) {
               if (var8 == var7) {
                  return var6;
               }

               var8++;
            }
         }
      }

      return null;
   }

   strictfp am y() {
      am var1 = this.a(this.bs);
      return var1 != null ? var1 : this.a((n)null);
   }

   public strictfp boolean a(float var1, float var2, float var3, float var4) {
      float var5 = com.corrodinggames.rts.gameFramework.f.d(this.cy + this.cI, this.cz + this.cJ, var2, var3);
      float var6 = com.corrodinggames.rts.gameFramework.f.a(this.cy + this.cI, this.cz + this.cJ, var2, var3);
      float var7 = var4 * var1;
      float var8 = 15.0F;
      if (var8 < var7 + 1.0F) {
         var8 = var7 + 1.0F;
      }

      if (!(var6 < var8 * var8) && !this.ct) {
         this.cC = this.cC + com.corrodinggames.rts.gameFramework.f.k(var5) * var7;
         this.cD = this.cD + com.corrodinggames.rts.gameFramework.f.j(var5) * var7;
         if (com.corrodinggames.rts.gameFramework.f.c(this.cC) >= 1.0F || com.corrodinggames.rts.gameFramework.f.c(this.cD) >= 1.0F) {
            this.cy = this.cy + this.cC;
            this.cz = this.cz + this.cD;
            this.cC = 0.0F;
            this.cD = 0.0F;
            this.a(this.cy, this.cz);
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public strictfp int z() {
      return this.d;
   }
}

package com.corrodinggames.rts.gameFramework.n;

import android.graphics.Paint;
import android.graphics.Paint$Align;
import android.graphics.PointF;
import android.graphics.Typeface;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.al;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.gameFramework.bq;
import com.corrodinggames.rts.gameFramework.j.ad;
import com.corrodinggames.rts.gameFramework.j.as;
import java.util.ArrayList;

public class f extends bq {
   public static boolean a = false;
   int b;
   int c;
   n d;
   l e;
   l f = com.corrodinggames.rts.gameFramework.n.l.b;
   public ArrayList g = new ArrayList();
   public bb h;
   boolean i;
   boolean j;
   public boolean k;
   public boolean l;
   boolean m;
   boolean n;
   boolean o;
   boolean p;
   public boolean q;
   public int r = 0;
   String s = null;
   String t = null;
   int u = 0;
   int v = 2;
   int w = 1;
   int x = 0;
   public int y = 0;
   float z = 3000.0F;
   float A = 0.0F;
   float B = 0.0F;
   h C = com.corrodinggames.rts.gameFramework.n.h.a;
   ArrayList D = new ArrayList();
   public Paint E;
   public Paint F;
   public Paint G;
   public Paint H;
   final boolean I = true;
   public ArrayList J = new ArrayList();
   PointF K = new PointF();
   int L = 0;
   float M = 0.0F;
   public boolean N;
   public ArrayList O = new ArrayList();
   PointF P = new PointF();
   boolean Q = false;
   boolean R = false;
   ArrayList S = new ArrayList();
   ArrayList T = new ArrayList();

   public void a(String var1) {
      com.corrodinggames.rts.gameFramework.l.b("MissionEngine", "Map warning: " + var1);
      ad.a((String)null, "Map error: " + var1);
   }

   @Override
   public void a(as var1) {
      var1.a(this.j);
      var1.a(this.r);
      var1.a(this.u);
      var1.a(this.v);
      var1.a(this.w);
      var1.a(this.x);
      var1.a(this.z);
      var1.a(this.A);
      var1.a(this.B);
      var1.a(this.m);
      var1.a(6);
      var1.a(this.J.size());

      for (a var3 : this.J) {
         var1.c(var3.c);
         var1.a(var3.j);
         var1.a(var3.k);
         var1.a(var3.l);
         var1.a(var3.m);
         var1.a(var3.n);
      }

      var1.a(this.y);
      var1.a(this.l);
   }

   public void a(com.corrodinggames.rts.gameFramework.j.k var1) {
      this.j = var1.e();
      this.r = var1.f();
      this.u = var1.f();
      this.v = var1.f();
      this.w = var1.f();
      this.x = var1.f();
      this.z = var1.g();
      this.A = var1.g();
      this.B = var1.g();
      this.m = var1.e();
      int var2 = var1.f();
      if (var2 >= 1) {
         int var3 = var1.f();

         for (int var4 = 0; var4 < var3; var4++) {
            String var5 = var1.l();
            boolean var6 = var1.e();
            int var7 = 0;
            int var8 = 0;
            boolean var9 = false;
            int var10 = 0;
            if (var2 >= 2) {
               var7 = var1.f();
               var8 = var1.f();
            }

            if (var2 >= 3) {
               var9 = var1.e();
            }

            if (var2 >= 4) {
               var10 = var1.f();
            }

            a var11 = this.e(var5);
            if (var11 == null) {
               com.corrodinggames.rts.gameFramework.l.b("MissionEngine:readIn: Could not find saved trigger:" + var5 + " for de/activation");
            } else {
               var11.j = var6;
               var11.k = var7;
               var11.l = var8;
               var11.m = var9;
               var11.n = var10;
            }
         }
      }

      if (var2 >= 5) {
         this.y = var1.f();
      }

      if (var2 >= 6) {
         this.l = var1.e();
      } else {
         this.l = true;
      }
   }

   public void b(String var1) {
      com.corrodinggames.rts.gameFramework.l.b("MissionEngine:triggerLog", var1);
   }

   public boolean a() {
      return this.n;
   }

   public boolean b() {
      return this.o;
   }

   public void a(boolean var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      this.q = false;
      this.b = var2.by - 1000;
      this.c = var2.by - 1000;
      this.E = new Paint();
      this.E.a(255, 255, 255, 255);
      this.E.a(true);
      this.E.a(Paint$Align.b);
      this.E.a(Typeface.a(Typeface.c, 1));
      var2.a(this.E, 24.0F);
      this.G = new Paint();
      this.G.a(255, 255, 255, 255);
      this.G.a(true);
      this.G.a(Paint$Align.b);
      var2.a(this.G, 18.0F);
      this.H = new Paint();
      this.H.a(255, 255, 255, 255);
      this.H.a(true);
      this.H.a(Paint$Align.b);
      var2.a(this.H, 14.0F);
      this.F = new Paint();
      this.F.a(this.H);
      var2.a(this.F, 18.0F);
      this.j = true;
      boolean var3 = false;
      com.corrodinggames.rts.game.b.a var4 = null;
      if (var2.bL.Q == null) {
         com.corrodinggames.rts.gameFramework.l.b("MissionEngine", "Error: 'triggers' object layer is missing from this map");
         var3 = true;
      } else {
         var4 = var2.bL.Q.a("map_info");
      }

      if (var4 == null) {
         com.corrodinggames.rts.gameFramework.l.b("MissionEngine", "Error: map_info is missing from this map");
         var3 = true;
      }

      if (var4 != null && var4.b("type") == null) {
         this.a("type is missing from map_info");
         var3 = true;
      }

      if (var3) {
         com.corrodinggames.rts.gameFramework.l.b("MissionEngine", "Defaulting to skirmish");
         this.n = true;
         this.e = com.corrodinggames.rts.gameFramework.n.l.f;
      } else {
         this.k = "survival".equalsIgnoreCase(var4.b("type"));
         if (this.k) {
            this.l = "true".equalsIgnoreCase(var4.b("survivalWavesClassic"));
            if (this.l) {
               com.corrodinggames.rts.gameFramework.l.e("Classic survial waves selected");
            }

            this.f();
            this.p = false;
            this.y = var2.bQ.aiDifficulty;
            if (!this.l) {
               this.z = 1200.0F;
               if (this.y < 0) {
                  this.z = 3000.0F;
               }
            } else {
               this.z = 3000.0F;
            }
         }

         String var5 = var4.b("survivalWaves");
         if (var5 != null) {
            this.g(var5);
         }

         String var6 = var4.b("startWithMusic");
         if (var6 != null) {
            var2.bN.a(var6);
         }

         this.n = "skirmish".equalsIgnoreCase(var4.b("type"));
         if (this.n) {
            this.e = com.corrodinggames.rts.gameFramework.n.l.f;
         }

         this.o = "true".equalsIgnoreCase(var4.b("shareFogWithAllies"));
         String var7 = var4.b("winCondition");
         if (var7 == null && !this.n) {
            throw new com.corrodinggames.rts.game.b.f("win condition not set");
         }

         if (var7 != null) {
            if (var7.equalsIgnoreCase("none")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.a;
            } else if (var7.equalsIgnoreCase("allUnitsAndBuildings")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.b;
            } else if (var7.equalsIgnoreCase("allBuildings")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.c;
            } else if (var7.equalsIgnoreCase("mainBuilings")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.d;
            } else if (var7.equalsIgnoreCase("mainBuildings")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.d;
            } else if (var7.equalsIgnoreCase("commandCenter")) {
               this.e = com.corrodinggames.rts.gameFramework.n.l.e;
            } else {
               if (!var7.equalsIgnoreCase("requiredObjectives")) {
                  throw new com.corrodinggames.rts.game.b.f("unknown win condition:" + var7);
               }

               this.e = com.corrodinggames.rts.gameFramework.n.l.g;
            }
         }

         if (this.n) {
            this.f = this.e;
         }

         this.h = var4.a("introText", (bb)null);
         if (this.h != null) {
            this.h.a("\\\\n", "\n");
            if (this.h.a()) {
               this.h = null;
            }
         }

         if (!var2.ay() && !this.n) {
            this.d = com.corrodinggames.rts.game.n.k(3);
            if (this.d != null) {
               this.d.r = 0;
            }
         }

         if (var2.ay()) {
         }

         for (com.corrodinggames.rts.game.b.a var19 : var2.bL.Q.c) {
            if ("team_info".equalsIgnoreCase(var19.d)) {
               int var24 = Integer.parseInt(var19.a("team", "-2"));
               if (var24 == -2) {
                  throw new RuntimeException("cannot find team for:" + var19.b);
               }

               n var35 = com.corrodinggames.rts.game.n.k(var24);
               if (var35 == null) {
                  com.corrodinggames.rts.gameFramework.l.b("No team loaded for:" + var24 + " skipping");
                  continue;
               }

               Integer var46 = var19.c("credits");
               if (var46 != null) {
                  var35.o = var46.intValue();
               }

               String var8 = var19.b("basicAI");
               if (var8 != null && var2.P() && var35 instanceof com.corrodinggames.rts.game.a.a) {
                  com.corrodinggames.rts.gameFramework.l.b("Using basic AI:" + var24 + " by map request");
                  com.corrodinggames.rts.game.a.a var9 = (com.corrodinggames.rts.game.a.a)var35;
                  var9.aY = true;
               }

               String var61 = var19.b("lockAiDifficulty");
               if (var61 != null && var35 instanceof com.corrodinggames.rts.game.a.a) {
                  com.corrodinggames.rts.gameFramework.l.b("Locking lockAiDifficulty:" + var24 + " by map request to: " + var61);
                  com.corrodinggames.rts.game.a.a var10 = (com.corrodinggames.rts.game.a.a)var35;
                  int var11 = Integer.parseInt(var61);
                  var10.x = var11;
                  var10.y = true;
                  var2.bX.aq();
               }

               String var66 = var19.b("disabledAI");
               if (var66 != null && var2.P() && var35 instanceof com.corrodinggames.rts.game.a.a) {
                  com.corrodinggames.rts.gameFramework.l.b("Disabling AI:" + var24 + " by map request");
                  com.corrodinggames.rts.game.a.a var70 = (com.corrodinggames.rts.game.a.a)var35;
                  var70.aX = true;
               }

               String var71 = var19.b("allyGroup");
               if (var71 != null && var2.P()) {
                  int var12 = Integer.parseInt(var71);
                  var35.r = var12;
               }

               String var75 = var19.b("ai");
               if (var75 != null) {
                  var35.U = var75.equalsIgnoreCase("survival");
               }
            }

            if ("camera_start".equalsIgnoreCase(var19.b) && !var1) {
               var2.b(var19.e, var19.f);
               this.q = true;
               Integer var25 = var19.c("zoomTo");
               if (var25 != null) {
                  var2.cV = var25.intValue();
               }
            }

            if ("attack_point".equalsIgnoreCase(var19.b)) {
               this.D.add(new PointF(var19.e, var19.f));
            }

            if ("rotate".equalsIgnoreCase(var19.d)) {
               var5 = var19.b("dir");
               float var36 = Float.parseFloat(var5);

               for (am var54 : am.bE) {
                  if (var54 instanceof y && !var54.bI() && var19.a(var54)) {
                     var54.cg = var36;
                  }
               }
            }

            if ("fall".equalsIgnoreCase(var19.d)) {
               for (am var37 : am.bE) {
                  if (var37 instanceof y && !var37.bI() && var19.a(var37)) {
                     var37.dc();
                  }
               }
            }

            if ("set_team".equalsIgnoreCase(var19.d)) {
               var5 = var19.b("team");
               int var38 = Integer.parseInt(var5);

               for (am var55 : am.bE) {
                  if (var55 instanceof y && var19.a(var55)) {
                     var55.P(var38);
                  }
               }
            }

            if ("ai_allow_full_use".equalsIgnoreCase(var19.d)) {
               for (am var39 : am.bE) {
                  if (var39 instanceof y && var19.a(var39)) {
                     ((y)var39).bM = false;
                  }
               }
            }

            if ("disable_unit_ai".equalsIgnoreCase(var19.d)) {
               for (am var40 : am.bE) {
                  if (var40 instanceof y && var19.a(var40)) {
                     var40.bN = true;
                  }
               }
            }
         }

         for (am var20 : am.bE) {
            if (!var20.u() && !(var20 instanceof al) && !var20.bI() && var20.cN == null && var20.cO == null) {
               am var31 = null;
               float var41 = 4900.0F;

               for (am var56 : am.bE) {
                  if (var56.cr() && var20 != var56 && (var20.bX == com.corrodinggames.rts.game.n.i || var56.bX.d(var20.bX))) {
                     float var62 = com.corrodinggames.rts.gameFramework.f.a(var56.eo, var56.ep, var20.eo, var20.ep);
                     if (var62 < var41 && var56.d(var20, true)) {
                        var31 = var56;
                        var41 = var62;
                     }
                  }
               }

               if (var31 != null) {
                  var31.e(var20, true);
               }
            }
         }

         this.J.clear();

         for (com.corrodinggames.rts.game.b.a var21 : var2.bL.Q.c) {
            if (!"team_info".equalsIgnoreCase(var21.d)
               && !"point".equalsIgnoreCase(var21.d)
               && !"camera_pan".equalsIgnoreCase(var21.d)
               && !"camera_start".equalsIgnoreCase(var21.b)
               && !"map_info".equalsIgnoreCase(var21.b)
               && !"attack_point".equalsIgnoreCase(var21.b)
               && !"rotate".equalsIgnoreCase(var21.d)
               && !"fall".equalsIgnoreCase(var21.d)
               && !"set_team".equalsIgnoreCase(var21.d)
               && !"ai_allow_full_use".equalsIgnoreCase(var21.d)
               && !"disable_unit_ai".equalsIgnoreCase(var21.d)
               && !"info".equalsIgnoreCase(var21.d)) {
               if (var21.n == null) {
                  c("Error: Skipping trigger:" + var21.b + " - no properties found");
               } else {
                  a var32 = com.corrodinggames.rts.gameFramework.n.c.a(this, var21);
                  if (var32 != null) {
                     this.J.add(var32);
                  }
               }
            }
         }

         for (a var22 : this.J) {
            var5 = var22.b("activateIds");
            if (var5 == null) {
               var5 = var22.b("alsoActivate");
            }

            if (var5 != null) {
               String[] var42 = var5.split(",");

               for (String var67 : var42) {
                  a var72 = this.d(var67);
                  if (var72 != null) {
                     var72.d.a(var22);
                  } else {
                     var22.g("linkedTo target not found: " + var5);
                     com.corrodinggames.rts.gameFramework.l.e("Possible IDs:");

                     for (a var13 : this.J) {
                        if (var13.b != null) {
                           com.corrodinggames.rts.gameFramework.l.e(var13.b);
                        }
                     }

                     com.corrodinggames.rts.gameFramework.l.e("--------");
                  }
               }
            }

            var6 = var22.b("whenActivatedIds");
            if (var6 == null) {
               var6 = var22.b("activatedBy");
            }

            if (var6 != null) {
               String[] var51 = var6.split(",");

               for (String var73 : var51) {
                  a var77 = this.d(var73);
                  if (var77 == null) {
                     var22.g("linkedFrom target not found: " + var73);
                  } else {
                     var22.d.a(var77);
                  }
               }
            }

            var6 = var22.b("deactivatedBy");
            if (var6 != null) {
               String[] var52 = var6.split(",");

               for (String var74 : var52) {
                  a var78 = this.d(var74);
                  if (var78 == null) {
                     var22.g("deactivatedBy: target not found: " + var74);
                  } else {
                     var22.e.a(var78);
                  }
               }
            }
         }

         com.corrodinggames.rts.gameFramework.l.e("Found " + this.J.size() + " map triggers");

         for (a var23 : this.J) {
            for (String var60 : var23.t.a()) {
               var23.g("Key was not used: " + var60);
            }
         }

         this.c();
      }
   }

   public void c() {
      for (a var2 : this.J) {
         if (var2.g == com.corrodinggames.rts.gameFramework.n.e.a) {
            boolean var3 = false;

            for (m var5 : this.g) {
               if (var5.a == var2) {
                  var3 = true;
               }
            }

            if (!var3) {
               m var6 = new m();
               var6.a = var2;
               this.g.add(var6);
               com.corrodinggames.rts.gameFramework.l.e("Found objective: " + var6.a());
            }
         }
      }
   }

   public static void c(String var0) {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.l.b("MissionEngine", var0);
      ad.g(var0);
   }

   public a d(String var1) {
      var1 = var1.trim();

      for (a var3 : this.J) {
         if (var3.b != null && var3.b.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public a e(String var1) {
      var1 = var1.trim();

      for (a var3 : this.J) {
         if (var3.c.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public PointF f(String var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.b.i var3 = var2.bL.Q;
      if (var3 != null) {
         for (com.corrodinggames.rts.game.b.a var5 : var3.c) {
            if ("point".equalsIgnoreCase(var5.d) && var5.c != null && var5.c.equalsIgnoreCase(var1)) {
               this.K.a(var5.e, var5.f);
               return this.K;
            }
         }
      }

      return null;
   }

   public void a(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
   }

   public void b(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.i) {
         for (a var4 : this.J) {
            if (var4.g == com.corrodinggames.rts.gameFramework.n.e.g && var4.j) {
               float var5 = var4.b() - var2.cw;
               float var6 = var4.c() - var2.cx;
               var5 *= var2.cX;
               var6 *= var2.cX;
               var5 += var4.w;
               var6 += var4.x;
               if (var4.C) {
                  com.corrodinggames.rts.gameFramework.d.g var7 = com.corrodinggames.rts.gameFramework.d.c.s[9];
                  var7.a(2, var5, var6, var4.B);
                  var6 -= var7.c - 2;
               }

               if (var4.z != null) {
                  String var21 = var4.z.b();
                  if (var21 != null && !var21.equals("")) {
                     var2.bO.a(var21, var5, var6, var4.B);
                  }
               }
            }
         }
      }

      if (this.k && !this.N) {
         boolean var8 = true;
         boolean var10 = false;
         this.B = com.corrodinggames.rts.gameFramework.f.a(this.B, var1);
         if (this.B == 0.0F && this.A != 0.0F) {
            this.A = com.corrodinggames.rts.gameFramework.f.a(this.A, var1);
            var10 = true;
         }

         if (var8) {
            if (var10) {
               int var14 = (int)(23.0F + this.E.k() / 2.0F);
               var2.bO.a("- Wave " + this.r + " -", var2.cF / 2.0F, var14, this.E);
               if (this.s != null) {
                  var2.bO.a(this.s, var2.cF / 2.0F, var14 + this.E.k() + 2.0F, this.F);
               }
            } else {
               int var15 = (int)(23.0F + this.G.k() / 2.0F);
               String var19 = "Wave " + (this.r + 1) + " in " + com.corrodinggames.rts.gameFramework.f.f(String.valueOf((int)(this.z / 60.0)), 3);
               if (this.m) {
                  var19 = "Defeat - Wave " + this.r;
               }

               var2.bO.a(var19, var2.cF / 2.0F, var15, this.G);
               if (this.t == null) {
                  i var22;
                  if (!this.l) {
                     var22 = this.b(false);
                  } else {
                     var22 = this.c(false);
                  }

                  this.t = var22.toString();
               }

               String var23 = this.t;
               var2.bO.a(var23, var2.cF / 2.0F, var15 + this.G.k() + 2.0F, this.H);
            }
         }
      }

      if (this.k && this.N) {
         g var9 = this.d();
         if (var9 != null) {
            int var11 = var9.e - var2.by / 1000;
            int var16 = (int)(23.0F + this.G.k() / 2.0F);
            String var20 = "Wave " + (this.r + 1) + " in " + com.corrodinggames.rts.gameFramework.f.f(String.valueOf(var11), 3);
            if (this.m) {
               var20 = "Defeat - Wave " + this.r;
            }

            var2.bO.a(var20, var2.cF / 2.0F, var16, this.G);
            String var24 = var9.f;
            if (var24 != null) {
               var2.bO.a(var24, var2.cF / 2.0F, var16 + this.G.k() + 2.0F, this.H);
            }
         }
      }
   }

   public void g(String var1) {
      com.corrodinggames.rts.gameFramework.l.e("Loading survival waves");
      this.N = true;
      String[] var2 = var1.split("\n");
      int var3 = 0;
      int var4 = 0;
      boolean var5 = false;

      for (String var9 : var2) {
         var4++;
         g var10 = new g(this);
         if (var10.a(var9)) {
            var10.e = var3 + (int)var10.d;
            var3 = var10.e;
            com.corrodinggames.rts.gameFramework.l.e("Adding wave " + var4 + " at " + var10.e);
            this.O.add(var10);
         }
      }
   }

   public g d() {
      return this.r < this.O.size() ? (g)this.O.get(this.r) : null;
   }

   public void e() {
      this.R = true;
      int var1 = com.corrodinggames.rts.gameFramework.f.a(0, this.D.size() - 1, this.r);
      PointF var2 = (PointF)this.D.get(var1);
      this.P.a(var2);
   }

   public void f() {
      this.S.clear();
      this.a(this.S, "scout", 0.7F);
      this.a(this.S, ar.i, 2.1F);
      this.a(this.S, "mechGun", 1.0F);
      this.a(this.S, "lightGunship", 2.8F);
      this.a(this.S, ar.j, 1.9F);
      this.a(this.S, ar.l, 0.8F);
      this.a(this.S, ar.w, 1.0F);
      this.a(this.S, ar.x, 0.8F);
      this.a(this.S, ar.n, 0.7F);
      this.a(this.S, "plasmaTank", 0.6F);
      this.a(this.S, "missileAirship", 0.4F);
      this.T.clear();
      this.a(this.T, ar.F, 1.0F);
      this.a(this.T, ar.O, 0.5F);
   }

   public void a(ArrayList var1, String var2, float var3) {
      this.a(var1, com.corrodinggames.rts.game.units.custom.l.s(var2), var3);
   }

   public void a(ArrayList var1, com.corrodinggames.rts.game.units.as var2, float var3) {
      if (var2 == null) {
         var2 = ar.i;
      }

      com.corrodinggames.rts.game.units.as var4 = com.corrodinggames.rts.game.units.custom.l.c(var2);
      if (var4 != null) {
         var2 = var4;
      }

      k var5 = new k(this);
      var5.a = var2;
      var5.b = var3;
      var1.add(var5);
   }

   public void a(i var1, int var2, float var3) {
      if (var2 < 0) {
         var2 = 0;
      }

      int var4 = this.S.size();
      if (var4 == 0) {
         com.corrodinggames.rts.gameFramework.l.b("error maxTypeNum: " + var4);
      } else {
         int var5 = var2 % var4;
         k var6 = (k)this.S.get(var5);
         int var7 = (int)((var2 + 3) * 0.5 * var6.b * var3);
         var7 = (int)com.corrodinggames.rts.gameFramework.f.e(var7, 0.8F);
         if (var7 < 1) {
            var7 = 1;
         }

         var1.b(var6.a, var7);
      }
   }

   public i b(boolean var1) {
      i var2 = new i(this);
      boolean var3 = false;
      if (this.u > 50 && (this.u + 1) % 100 == 0) {
         int var4 = this.T.size();
         int var5 = this.u / 100;
         if (var4 == 0) {
            com.corrodinggames.rts.gameFramework.l.b("error maxTypeNum: " + var4);
         } else {
            int var6 = var5 % var4;
            k var7 = (k)this.T.get(var6);
            int var8 = (int)(var5 * var7.b);
            if (var8 < 1) {
               var8 = 1;
            }

            var2.b(var7.a, var8);
         }

         var3 = true;
      }

      int var9 = 0;
      if (this.y > 0) {
         var9 = this.y;
      }

      this.a(var2, this.u + var9, 1.0F);
      if (this.u > 15 && !var3) {
         this.a(var2, (int)((this.u + var9) * 1.1F) - 11, 0.5F);
      }

      if (var1) {
         this.u++;
         this.v++;
      }

      return var2;
   }

   public i c(boolean var1) {
      i var2 = new i(this);
      var2.a = false;
      int var3 = this.v;
      ar var4 = null;
      if (this.p) {
         var4 = ar.t;
      } else {
         if (this.u == 0) {
            var3++;
            var4 = ar.i;
         }

         if (this.u == 1) {
            var4 = ar.j;
         }

         if (this.u == 2) {
            var4 = ar.l;
         }

         if (this.u == 3) {
            var3 = this.w;
            var4 = ar.w;
         }

         if (this.u == 4) {
            var3 = this.w;
            var4 = ar.x;
            if (this.w % 2 == 0) {
               var4 = ar.n;
            }
         }

         if (this.u == 5) {
            var2.a = true;
            var3 = 1;
            var4 = ar.F;
         }

         if (var1) {
            this.u++;
            boolean var5 = false;
            if (this.w == 1) {
               if (this.u > 2) {
                  var5 = true;
               }
            } else if (this.w < 5) {
               if (this.u > 4) {
                  var5 = true;
               }
            } else {
               if (this.u > 5) {
                  var5 = true;
               }

               if (this.u > 4 && this.w % 2 == 0) {
                  var5 = true;
               }
            }

            if (var5) {
               this.u = 0;
               this.v += 2;
               this.w++;
            }
         }
      }

      var2.a(var4, var3);
      return var2;
   }

   public void c(float var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      int var3 = var2.by;
      this.M = com.corrodinggames.rts.gameFramework.f.a(this.M, var1);
      if (var2.aq && var2.bH) {
         com.corrodinggames.rts.game.b.a var4 = null;
         if (var2.bL.Q != null) {
            for (com.corrodinggames.rts.game.b.a var6 : var2.bL.Q.c) {
               if ("camera_pan".equalsIgnoreCase(var6.d) && this.L == Integer.parseInt(var6.a("index", "-1"))) {
                  var4 = var6;
               }
            }
         }

         if (var4 == null) {
            this.L = 0;
         } else {
            float var14 = var4.e;
            float var17 = var4.f;
            if (var14 < var2.cI + 2.0F) {
               var14 = var2.cI + 2.0F;
            }

            if (var17 < var2.cJ + 2.0F) {
               var17 = var2.cJ + 2.0F;
            }

            if (var14 > var2.bL.i() - var2.cI - 2.0F) {
               var14 = var2.bL.i() - var2.cI - 2.0F;
            }

            if (var17 > var2.bL.j() - var2.cJ - 2.0F) {
               var17 = var2.bL.j() - var2.cJ - 2.0F;
            }

            float var7 = com.corrodinggames.rts.gameFramework.f.d(var2.cy + var2.cI, var2.cz + var2.cJ, var14, var17);
            float var8 = com.corrodinggames.rts.gameFramework.f.a(var2.cy + var2.cI, var2.cz + var2.cJ, var14, var17);
            if (this.M == 0.0F && (var8 < 225.0F || var2.ct)) {
               this.L++;
               this.M = 50.0F;
            }

            float var9 = 0.45F * var1;
            var2.cy = var2.cy + com.corrodinggames.rts.gameFramework.f.k(var7) * var9;
            var2.cz = var2.cz + com.corrodinggames.rts.gameFramework.f.j(var7) * var9;
            var2.a(var2.cy, var2.cz);
            var2.Q();
         }
      }

      if (this.k) {
         if (!this.N) {
            if (!this.m) {
               this.z = com.corrodinggames.rts.gameFramework.f.a(this.z, var1);
            }

            if (this.z == 0.0F && !this.m) {
               this.r++;
               this.A = 180.0F;
               int var10 = com.corrodinggames.rts.gameFramework.f.a(0, this.D.size() - 1, this.r);
               PointF var15 = (PointF)this.D.get(var10);
               i var18;
               if (!this.l) {
                  this.s = this.b(false).toString();
                  var18 = this.b(true);
               } else {
                  this.s = this.c(false).toString();
                  var18 = this.c(true);
               }

               this.z = 1800.0F;
               if (!this.l) {
                  if (this.y > 0) {
                     this.z = this.z - this.y * 3 * 60;
                  } else {
                     this.z = this.z - this.y * 9 * 60;
                  }
               }

               var18.a(var15.a, var15.b);
               this.t = null;
            }
         } else if (!this.m) {
            g var11 = this.d();
            if (var11 != null) {
               if (var11.e * 1000 < var2.by) {
                  var11.a();
                  this.r++;
               }
            } else if (!var2.dq && !var2.cb.j()) {
               var2.bS.G();
            }
         }
      }

      if (this.j) {
         this.j = false;
         if (this.h != null) {
            var2.a("Briefing", this.h);
         }
      }

      if (var3 > this.b + 250) {
         this.b = var3;
         this.a(var3);
      }

      if (var3 > this.c + 1000) {
         this.c = var3;
         if (this.h()) {
            this.h();
            this.h();
         }

         boolean var12 = false;
         boolean var16 = false;
         if (var2.bs != null) {
            if (var2.bs.j()) {
               var12 = true;
            }

            if (var2.bs.b()) {
               var16 = true;
            }
         }

         if (!var2.dq && !var2.dt && !var2.cb.j() && !var16) {
            boolean var19 = true;
            boolean var21 = true;
            if (this.e == com.corrodinggames.rts.gameFramework.n.l.a) {
               var19 = false;
            } else if (this.e == com.corrodinggames.rts.gameFramework.n.l.g) {
               for (m var27 : this.g) {
                  if (!var27.b()) {
                     var19 = false;
                  }
               }
            } else if (var2.bs != null) {
               for (am var28 : am.bE) {
                  if (var2.bs.c(var28.bX) && this.a(this.e, var28)) {
                     var19 = false;
                     break;
                  }
               }
            }

            if (this.f == com.corrodinggames.rts.gameFramework.n.l.a) {
               var21 = false;
            } else if (this.f == com.corrodinggames.rts.gameFramework.n.l.g) {
               var21 = false;
            } else if (var2.bs != null) {
               for (am var29 : am.bE) {
                  if (var2.bs.d(var29.bX) && this.a(this.f, var29)) {
                     var21 = false;
                     break;
                  }
               }
            }

            if (var21 && !var19) {
               var2.bS.H();
            }

            if (var19) {
               var2.bS.G();
               if (var2.by > 1500) {
                  var2.bQ.numberOfWins++;
                  var2.bQ.save();
               }
            }
         }

         if (this.k && !this.m) {
            boolean var20 = true;

            for (am var26 : am.bE) {
               if ((var26 instanceof com.corrodinggames.rts.game.units.d.e || var26.bP) && !var26.bV && !var26.u() && var26.bX == var2.bs) {
                  var20 = false;
               }
            }

            if (var20) {
               this.m = true;
               var2.bS.H();
            }
         }
      }
   }

   public boolean a(l var1, am var2) {
      if (!(var2 instanceof y)) {
         return false;
      } else if (var2.bV || var2.cT()) {
         return false;
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.a) {
         return false;
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.b) {
         return true;
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.c) {
         return var2.bI();
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.e) {
         return var2 instanceof com.corrodinggames.rts.game.units.d.e || var2.bP;
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.d) {
         return var2.bI()
            && var2.bJ()
            && !(var2 instanceof com.corrodinggames.rts.game.units.d.a.b)
            && !(var2 instanceof com.corrodinggames.rts.game.units.d.g);
      } else if (var1 == com.corrodinggames.rts.gameFramework.n.l.f) {
         return var2.bJ() ? true : var2.ak();
      } else {
         return var1 == com.corrodinggames.rts.gameFramework.n.l.g ? false : false;
      }
   }

   public void h(String var1) {
      com.corrodinggames.rts.gameFramework.l.e("Map Script: " + var1);
   }

   public void a(a var1) {
      if (this.g()) {
         this.h("Activiated trigger:" + var1.a + " (id:" + var1.b + ")");
      }
   }

   public boolean g() {
      return a && com.corrodinggames.rts.gameFramework.l.B().bl;
   }

   public static void i(String var0) {
      ad.g("Map ScriptError: " + var0);
   }

   public void a(int var1) {
      for (a var3 : this.J) {
         if (var3.j && var3.q != -1 && var1 >= var3.k + var3.q) {
            var3.j = false;
            var3.u = false;
         }

         if (!var3.j && !var3.u && var3.d()) {
            var3.u = true;
         }

         if ((var3.j || var3.u) && var3.e.b()) {
            var3.j = false;
            var3.u = false;
            var3.m = true;
         }

         if (var3.j && var3.p > 0 && var1 >= var3.k + var3.p) {
            var3.u = true;
         }

         if (var3.u) {
            var3.u = false;

            try {
               com.corrodinggames.rts.gameFramework.n.d.a(this, var3);
            } catch (com.corrodinggames.rts.game.b.f var5) {
               var5.printStackTrace();
               var3.g("Error activating trigger: " + var5.getMessage());
            }
         }
      }
   }

   public boolean h() {
      boolean var1 = false;
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      am[] var3 = am.bE.a();
      int var4 = 0;

      for (int var5 = am.bE.size(); var4 < var5; var4++) {
         am var6 = var3[var4];
         if (var6.bX == com.corrodinggames.rts.game.n.i && var6 instanceof y && var6.bT() && !var6.o()) {
            int var7 = 0;

            for (int var8 = am.bE.size(); var7 < var8; var7++) {
               am var9 = var3[var7];
               boolean var10;
               if (!var2.ay()) {
                  var10 = var9.bX == var2.bs;
               } else {
                  var10 = !var9.bX.w;
                  if (var6.cO()) {
                     var10 = true;
                  }
               }

               if (var9.bX != null && var9.bX.k < 0) {
                  var10 = false;
               }

               if (var10
                  && var9.bX != var6.bX
                  && var9 instanceof y
                  && !var9.i()
                  && var9.bT()
                  && com.corrodinggames.rts.gameFramework.f.a(var9.eo, var9.ep, var6.eo, var6.ep) < 28900.0F) {
                  var6.e(var9.bX);
                  var6.cJ = 60.0F;
                  var1 = true;
                  break;
               }
            }
         }
      }

      return var1;
   }
}

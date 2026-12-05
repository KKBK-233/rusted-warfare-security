package com.corrodinggames.rts.game.units.custom.b;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.ba;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.gameFramework.m.aa;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.m.y;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.ai;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;
import java.util.Collections;

public class c extends a {
   static Paint a = new Paint();
   static ag b = new ag();
   com.corrodinggames.rts.gameFramework.utility.m c = new com.corrodinggames.rts.gameFramework.utility.m();
   com.corrodinggames.rts.gameFramework.utility.m d = new com.corrodinggames.rts.gameFramework.utility.m();
   com.corrodinggames.rts.gameFramework.utility.m e = new com.corrodinggames.rts.gameFramework.utility.m();
   com.corrodinggames.rts.gameFramework.utility.m f = new com.corrodinggames.rts.gameFramework.utility.m();
   com.corrodinggames.rts.gameFramework.utility.m g = new com.corrodinggames.rts.gameFramework.utility.m();
   boolean h;
   static final PointF i = new PointF();
   static final g j = new g("");
   static final Rect k = new Rect();
   static final RectF l = new RectF();

   private static strictfp d c(com.corrodinggames.rts.game.units.custom.l var0, String var1) {
      for (d var3 : var0.q) {
         if (var1.equalsIgnoreCase(var3.a)) {
            return var3;
         }
      }

      return null;
   }

   public static strictfp g a(com.corrodinggames.rts.game.units.custom.l var0, String var1) {
      if (var1 == null || var1.equals("")) {
         return null;
      }

      if (var1.equalsIgnoreCase("NONE")) {
         return null;
      }

      g var2 = new g(var1);
      var0.a(var2);
      return var2;
   }

   public static strictfp void a(com.corrodinggames.rts.game.units.custom.l var0, ab var1) {
      c var2 = null;
      String var3 = "decal_";

      for (String var6 : var1.e(var3)) {
         var0.a("1.15p9", 115009, var6, "decals");
         String var7 = var6.substring(var3.length());
         d var8 = new d();
         var8.a = var7;
         if (var7.contains(",")) {
            throw new bo("[" + var6 + "]Decal name: '" + var7 + "' cannot have ','");
         }

         if (var7.contains(" ")) {
            throw new bo("[" + var6 + "]Decal name: '" + var7 + "' cannot have spaces");
         }

         if (var7.contains("(")) {
            throw new bo("[" + var6 + "]Decal name: '" + var7 + "' cannot have '('");
         }

         var8.G = (f)var1.a(var6, "layer", com.corrodinggames.rts.game.units.custom.b.f.d, f.class);
         var8.H = var1.a(var6, "order", 0.0F);
         var8.c = var1.a(var6, "onlyWhenSelectedByOwnPlayer", false);
         var8.d = var1.a(var6, "onlyWhenSelectedByEnemyPlayer", false);
         var8.e = var1.a(var6, "onlyWhenSelectedByAllyNotOwnPlayer", false);
         var8.f = var1.a(var6, "onlyWhenSelectedByAnyPlayer", false);
         int var9 = 0;
         if (var8.c) {
            var9++;
         }

         if (var8.d) {
            var9++;
         }

         if (var8.e) {
            var9++;
         }

         if (var8.f) {
            var9++;
         }

         if (var9 >= 2) {
            throw new bo("[" + var6 + "]Doesn't make sense to set more than one onlyWhenSelectedBy* to true at a time.");
         }

         if (var9 > 0) {
            var8.b = true;
         } else {
            var8.b = false;
         }

         var8.g = var1.a(var6, "includeParentsSelection", false);
         var8.h = (q)var1.a(var6, "onlyTeam", q.f, q.class);
         var8.i = var1.a(var6, "onlyPlayersWithUnitControl", false);
         var8.j = var1.a(var6, "onlyWithZoomLevelOrMore", 0.0F);
         boolean var10 = false;
         if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.e) {
            var10 = true;
         }

         var8.k = var1.a(var6, "onlyWhileActive", false);
         var8.l = var1.a(var6, "onlyWhileAlive", var10);
         var8.m = var1.a(var6, "onlyInPreview", false);
         var8.n = var1.a(var6, "onlyOnNonPreview", false);
         if (var8.m && var8.n) {
            throw new bo("[" + var6 + "]decal with both onlyInPreview and onlyOnNonPreview will never be visible");
         }

         if (var8.j > 5.0F) {
            throw new bo("[" + var6 + "]decal with onlyWithZoomLevelOrMore:" + var8.j + " will never be visible");
         }

         if (var8.j < 0.0F) {
            throw new bo("[" + var6 + "]onlyWithZoomLevelOrMore:" + var8.j + " cannot be less than zero");
         }

         Integer var11 = var1.b(var6, "onlyOnBodyFrameOf", (Integer)null);
         if (var11 != null) {
            var8.o = var11;
            if (var8.o < 0) {
               throw new bo("[" + var6 + "]onlyOnBodyFrameOf cannot be: " + var8.o);
            }
         }

         LogicBoolean var12 = var1.c(var0, var6, "imageScale", null);
         if (var12 != null) {
            if (LogicBoolean.isStaticNumber(var12)) {
               var8.p = LogicBoolean.getKnownStaticNumber(var12);
            } else {
               var8.q = true;
               var8.r = var12;
            }
         }

         LogicBoolean var13 = var1.c(var0, var6, "imageScaleX", null);
         LogicBoolean var14 = var1.c(var0, var6, "imageScaleY", null);
         if (var13 != null || var14 != null) {
            var8.q = true;
            var8.s = var13;
            var8.t = var14;
         }

         Integer var15 = var1.b(var6, "total_frames", (Integer)null);
         if (var15 != null) {
            var8.J = var15;
            if (var8.J < 1) {
               throw new bo("[" + var6 + "] TOTAL_FRAMES cannot be: " + var8.J + " (must be 1 or more)");
            }
         }

         var8.M = var1.a(var6, "frame_verticalOrdering", false);
         var8.K = var1.b(var6, "frame_width", -1);
         var8.L = var1.b(var6, "frame_height", -1);
         if (var8.K != -1 && var8.J != -1) {
            throw new bo("[" + var6 + "]TOTAL_FRAMES and frame_width cannot be both set");
         }

         if (var8.L != -1 && var8.L <= 0) {
            throw new bo("[" + var6 + "]frame_height cannot be: " + var8.L);
         }

         if (var8.K != -1 && var8.K <= 0) {
            throw new bo("[" + var6 + "]frame_width cannot be: " + var8.K);
         }

         if (var8.J != -1 && var8.J <= 0) {
            throw new bo("[" + var6 + "]TOTAL_FRAMES cannot be: " + var8.J);
         }

         if (var8.L != -1 || var8.K != -1 || var8.J != -1) {
            var8.I = true;
         }

         boolean var16 = var1.a(var6, "teamColors", false);
         com.corrodinggames.rts.gameFramework.m.e var17 = var0.a(var1, var6, "image");
         if (var17 != null) {
            e var18 = new e();
            var18.a = var17;
            if (var18.a != null && var16) {
               var18.b = var0.a(var17, var0.ac);
            }

            var18.a(var8);
            var8.v = var18;
            var8.u = true;
         }

         String var36 = var1.b(var6, "imageStack", (String)null);
         if (var36 != null && !var36.equals("")) {
            var8.u = true;
            ArrayList var19 = new ArrayList();
            String[] var20 = var36.split(",");

            for (String var24 : var20) {
               var24 = var24.trim();
               boolean var25 = var16;
               String var26 = null;
               if (var24.contains("(") && var24.contains(")")) {
                  String[] var27 = al.b(var24, "(");
                  if (var27 == null) {
                     throw new bo("[" + var6 + "]imageStack: Unexpected format for: " + var36);
                  }

                  var24 = var27[0];
                  var26 = var27[1].trim();
               }

               String[] var51 = var24.split("\\*");
               String var28 = var51[0];
               int var29 = 1;
               if (var51.length >= 2) {
                  var29 = Integer.parseInt(var51[1]);
               }

               if (var26 != null) {
                  if (!var26.endsWith(")")) {
                     throw new bo("[" + var6 + "]imageStack: Missing ')' in: " + var36);
                  }

                  var26 = var26.substring(0, var26.length() - 1);

                  for (String var32 : al.a(var26, ",", false, false)) {
                     if (!var32.trim().equals("")) {
                        String[] var33 = al.b(var32, "=");
                        if (var33 == null) {
                           throw new RuntimeException("[" + var6 + "]imageStack: Unexpected key format for: " + var36);
                        }

                        String var34 = var33[0].trim();
                        String var35 = var33[1].trim();
                        if (var34.equalsIgnoreCase("teamColors")) {
                           var25 = ab.g(var6, "imageStack", var35);
                        } else {
                           if (!var34.equalsIgnoreCase("teamColor")) {
                              throw new RuntimeException("[" + var6 + "]imageStack: Unknown parameter: " + var34);
                           }

                           var25 = ab.g(var6, "imageStack", var35);
                        }
                     }
                  }
               }

               e var52 = new e();
               var52.a = var0.a(var0.F, var28, var0.ab, var6, "imageStack");
               if (var52.a == null) {
                  throw new bo("[" + var6 + "]failed to load image " + var28);
               }

               if (var25) {
                  var52.b = var0.a(var52.a, var0.ac);
               }

               var52.a(var8);

               for (int var53 = 0; var53 < var29; var53++) {
                  var19.add(var52);
               }
            }

            if (var19.size() > 0) {
               var8.w = var19.toArray(new e[0]);
            }
         }

         var8.x = var1.a(var6, "stack_hOffset", 1.0F);
         var8.y = var1.b(var6, "stack_frameOffset", 0);
         var8.A = var1.c(var0, var6, "stack_indexStart", null);
         var8.B = var1.c(var0, var6, "stack_indexCount", null);
         Boolean var37 = var1.a(var6, "stack_drawInReverseOrder", (Boolean)null);
         if (var37 != null && var37 || var37 == null && var8.x < 0.0F) {
            var8.z = true;
         }

         var8.N = var1.a(var0, var6, "frame", null, LogicBoolean$ReturnType.number);
         var8.O = var1.b(var6, "addBodyFrameMultipliedBy", 0);
         var8.F = var1.a(var0, var6, "isVisible", (LogicBoolean)null);
         var8.R = var1.a(var6, "xOffsetRelative", 0.0F);
         var8.S = var1.a(var6, "yOffsetRelative", 0.0F);
         var8.W = var1.c(var0, var6, "xOffsetAbsolute", null);
         var8.X = var1.c(var0, var6, "yOffsetAbsolute", null);
         if (LogicBoolean.isStaticNumber(var8.W)) {
            var8.T = LogicBoolean.getKnownStaticNumber(var8.W);
            var8.W = null;
         }

         if (LogicBoolean.isStaticNumber(var8.X)) {
            var8.U = LogicBoolean.getKnownStaticNumber(var8.X);
            var8.X = null;
         }

         var8.V = var1.a(var6, "hOffset", 0.0F);
         var8.aa = var1.a(var6, "dirOffset", 0.0F);
         var8.ab = var1.a(var6, "pivotOffset", 0.0F);
         var8.Y = var1.a(var6, "alwaysStartDirAtZero", "alwayStartDirAtZero", Boolean.valueOf(false));
         var8.Z = var1.a(var6, "alwaysStartHeightAtZero", false);
         if (var8.R != 0.0F) {
         }

         var8.ac = var1.b(var0, var6, "basePosition", null);
         var8.ad = var1.b(var0, var6, "drawLineTo", null);
         String var38 = var1.b(var6, "basePositionFromLegEnd", (String)null);
         Object var39 = null;
         if (var38 != null || var39 != null) {
            if (var38 != null && var39 != null) {
               throw new bo("[" + var6 + "]basePositionFromLegEnd and basePositionFromLegMiddle cannot be used at the same time");
            }

            String var40;
            if (var39 != null) {
               var40 = (String)var39;
               var8.af = true;
            } else {
               var40 = var38;
            }

            var8.ae = var0.b(var40);
            if (var8.ae == -1) {
               throw new bo("[" + var6 + "]basePositionFromLeg* failed to find: " + var40);
            }
         }

         String var41 = var1.b(var6, "basePositionFromTurret", (String)null);
         if (var41 != null) {
            bn var42 = var0.e(var41);
            if (var42 == null) {
               throw new bo("[" + var6 + "]basePositionFromTurret failed to find: " + var41);
            }

            var8.ag = var42.e;
         }

         if (var8.ae != -1 && var8.ag != -1) {
            throw new bo("[" + var6 + "]basePositionFromTurret and basePositionFromLeg cannot be used at the same time");
         }

         if ((var8.ae != -1 || var8.ag != -1) && var8.ac != null) {
            throw new bo("[" + var6 + "]basePositionFromTurret/basePositionFromLeg cannot be used at the same time as basePosition");
         }

         var8.C = var0.a(var1, var6, "image_shadow");
         var8.D = var1.a(var6, "shadowOffsetX", 1.0F);
         var8.E = var1.a(var6, "shadowOffsetY", 1.0F);
         var8.P = var1.a(var6, "color", -1);
         var8.Q = var1.a(var6, "lineWidth", 1.0F);
         float var43 = 1.0F;
         LogicBoolean var45 = var1.c(var0, var6, "alpha", null);
         if (var45 != null) {
            if (LogicBoolean.isStaticNumber(var45)) {
               float var46 = LogicBoolean.getKnownStaticNumber(var45);
               if (var46 < 0.0F || var46 > 1.0F) {
                  throw new bo("[" + var6 + "]alpha should be between 0-1");
               }

               var43 = var46;
            } else {
               var8.ai = var45;
            }
         }

         if (var8.P != -1 || var8.Q != 1.0F || var43 != 1.0F) {
            var8.ah = new ag();
            var8.ah.b(var8.P);
            if (var8.P != -1) {
               aa.a(var8.ah);
            }

            int var47 = (int)(var8.ah.f() * var43);
            if (var47 < 0) {
               var47 = 0;
            }

            if (var47 > 255) {
               var47 = 255;
            }

            var8.ah.c(var47);
            var8.ah.a(var8.Q);
         }

         boolean var48 = true;
         if (LogicBoolean.isStaticFalse(var8.F)) {
            var48 = false;
         }

         if (var8.ad == null && !var8.u) {
            var48 = false;
         }

         if (var43 == 0.0F) {
            var48 = false;
         }

         var0.q.add(var8);
         if (var48) {
            if (var2 == null) {
               var2 = new c();
               var0.b(var2);
            }

            if (!var8.b) {
               var2.h = true;
            }

            if (var8.C != null && var8.G != com.corrodinggames.rts.game.units.custom.b.f.a) {
               var2.c.add(var8);
            }

            com.corrodinggames.rts.gameFramework.utility.m var50;
            if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.c) {
               var50 = var2.f;
            } else if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.b) {
               var50 = var2.e;
            } else if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.e) {
               var50 = var2.g;
            } else if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.a) {
               var50 = var2.c;
            } else if (var8.G == com.corrodinggames.rts.game.units.custom.b.f.f) {
               var50 = null;
            } else {
               var50 = var2.d;
            }

            if (var50 != null) {
               var50.add(var8);
               Collections.sort(var50);
            }
         }
      }
   }

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
   }

   @Override
   public strictfp void a(com.corrodinggames.rts.game.units.custom.j var1) {
   }

   @Override
   public strictfp void d(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      this.a(var1, var2, com.corrodinggames.rts.game.units.custom.b.f.a, this.c);
      this.a(var1, var2, com.corrodinggames.rts.game.units.custom.b.f.b, this.e);
   }

   @Override
   public strictfp void e(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      this.a(var1, var2, com.corrodinggames.rts.game.units.custom.b.f.c, this.f);
   }

   @Override
   public strictfp void c(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      this.a(var1, var2, com.corrodinggames.rts.game.units.custom.b.f.d, this.d);
   }

   @Override
   public strictfp void f(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      this.a(var1, var2, com.corrodinggames.rts.game.units.custom.b.f.e, this.g);
   }

   public static strictfp Rect a(d var0, e var1, com.corrodinggames.rts.gameFramework.m.e var2, int var3) {
      int var4 = var1.c;
      int var5 = var1.d;
      int var6 = 0;
      int var7 = 0;
      if (var3 > 0) {
         if (!var0.M) {
            int var8 = 0;
            int var9 = var3;
            int var10 = var1.f;
            if (var3 >= var10) {
               var8 += var3 / var10;
               var9 = var3 % var10;
            }

            var6 = var9 * var4;
            var7 = var8 * var5;
         } else {
            int var11 = var3;
            int var13 = 0;
            int var14 = var1.e;
            if (var3 >= var14) {
               var13 += var3 / var14;
               var11 = var3 % var14;
            }

            var6 = var13 * var4;
            var7 = var11 * var5;
         }
      }

      Rect var12 = k;
      var12.a = var6;
      var12.b = var7;
      var12.c = var6 + var4;
      var12.d = var7 + var5;
      return var12;
   }

   public static strictfp RectF a(d var0, e var1, com.corrodinggames.rts.gameFramework.m.e var2, float var3, float var4) {
      int var5 = var1.c;
      int var6 = var1.d;
      var3 -= var5 / 2;
      var4 -= var6 / 2;
      RectF var7 = l;
      var7.a = var3;
      var7.c = var3 + var5;
      var7.b = var4;
      var7.d = var4 + var6;
      return var7;
   }

   public final strictfp void a(com.corrodinggames.rts.game.units.custom.j var1, float var2, f var3, com.corrodinggames.rts.gameFramework.utility.m var4) {
      a(var1, var2, var3, var4, null);
   }

   public static final strictfp void a(
      com.corrodinggames.rts.game.units.custom.j var0, float var1, f var2, com.corrodinggames.rts.gameFramework.utility.m var3, PointF var4
   ) {
      int var5 = var3.a;
      if (var5 != 0) {
         boolean var6 = var0.cG;
         boolean var7 = false;
         am var8 = var0.dr();
         if (var8 != null) {
            if (var8.cG) {
               var7 = true;
            }

            am var9 = var8.dr();
            if (var9 != null && var9.cG) {
               var7 = true;
            }
         }

         com.corrodinggames.rts.gameFramework.l var39 = com.corrodinggames.rts.gameFramework.l.B();
         float var10 = var39.cX;
         boolean var11 = var2 == com.corrodinggames.rts.game.units.custom.b.f.a;
         Object[] var12 = var3.a();

         for (int var13 = 0; var13 < var5; var13++) {
            d var14 = (d)var12[var13];
            if ((!var14.b || var6 || var7) && !(var14.j > var10) && (!var14.k || var0.bT()) && (!var14.l || !var0.bV)) {
               if (var14.b) {
                  boolean var15 = var6;
                  if (var14.g && var7) {
                     var15 = true;
                  }

                  if (!var15) {
                     continue;
                  }

                  com.corrodinggames.rts.game.n var16 = var39.bs;
                  com.corrodinggames.rts.game.n var17 = var0.bX;
                  if (var16 != null && (var14.c && var17 != var16 || var14.d && !var17.c(var39.bs) || var14.e && (!var17.d(var39.bs) || var17 == var16))) {
                     continue;
                  }
               }

               if ((var14.F == null || var14.F.read(var0))
                  && (var14.o < 0 || var0.a == var14.o)
                  && (!var14.i || var39.bS.m(var0))
                  && (var14.h == q.f || var14.h == null || var39.bs == null || var39.bs.a(var14.h, var0.bX))
                  && (!var14.m || var0.cp)
                  && (!var14.n || !var0.cp)) {
                  float var18;
                  float var19;
                  float var40;
                  float var42;
                  float var44;
                  if (var14.ae != -1) {
                     i[] var20 = var0.dT;
                     ba[] var21 = var0.x.ax;
                     if (var20 == null || var20.length <= var14.ae || var21 == null || var21.length <= var14.ae) {
                        continue;
                     }

                     i var22 = var20[var14.ae];
                     ba var23 = var21[var14.ae];
                     var40 = var0.eo + var22.b;
                     var42 = var0.ep + var22.c;
                     var44 = var0.eq + var22.d;
                     var18 = var22.i + var22.r + var23.R + 90.0F;
                     var19 = var22.i + var22.r + var23.R;
                     if (var14.af) {
                        float var24 = var0.cg;
                        if (var0.x.dE) {
                           var24 = var0.cL[var0.x.dG].a;
                        }

                        float var25 = com.corrodinggames.rts.gameFramework.f.k(var24);
                        float var26 = com.corrodinggames.rts.gameFramework.f.j(var24);
                        float var27 = var25 * var23.k - var26 * var23.j;
                        float var28 = var26 * var23.k + var25 * var23.j;
                        float var29 = com.corrodinggames.rts.gameFramework.f.d(var22.b, var22.c, var27, var28);
                        float var30 = com.corrodinggames.rts.gameFramework.f.a(var22.b, var22.c, var27, var28);
                        var18 = var29 + 90.0F;
                        var19 = var29 + 90.0F;
                     }
                  } else if (var14.ag != -1) {
                     if (var14.ag >= var0.cL.length) {
                        continue;
                     }

                     int var49 = var14.ag;
                     ai var55 = var0.F(var49);
                     var40 = var55.a;
                     var42 = var55.b;
                     var44 = var0.eq + var55.c;
                     var18 = var0.cL[var49].a + 90.0F;
                     var19 = var0.cL[var49].a;
                  } else {
                     am var50;
                     if (var14.ac == null) {
                        var50 = var0;
                     } else {
                        var50 = var14.ac.readUnit(var0);
                        if (var50 == null) {
                           continue;
                        }
                     }

                     var40 = var50.eo;
                     var42 = var50.ep;
                     var44 = var50.eq;
                     if (var4 != null && var14.ac == null) {
                        var40 = var4.a;
                        var42 = var4.b;
                        var18 = 0.0F;
                     }

                     var18 = var50.cg + 90.0F;
                     var19 = var50.cg;
                     if (var14.ac == null && var0.x.dC) {
                        float var56 = var0.cL[var0.x.dG].a;
                        var18 = var56 + 90.0F;
                        var19 = var56;
                     }
                  }

                  if (var14.Y) {
                     var18 = 0.0F;
                  }

                  if (var14.Z) {
                     var44 = 0.0F;
                  }

                  var19 += var14.ab;
                  var18 += var14.aa;
                  var40 += var14.T;
                  var42 += var14.U;
                  if (var14.W != null) {
                     var40 += var14.W.readNumber(var0);
                  }

                  if (var14.X != null) {
                     var42 += var14.X.readNumber(var0);
                  }

                  if (var14.R != 0.0F || var14.S != 0.0F) {
                     float var51 = com.corrodinggames.rts.gameFramework.f.k(var19);
                     float var57 = com.corrodinggames.rts.gameFramework.f.j(var19);
                     float var61 = var14.R;
                     float var65 = var14.S;
                     var40 += var51 * var65 - var57 * var61;
                     var42 += var57 * var65 + var51 * var61;
                  }

                  var44 += var14.V;
                  if (var11 && var14.C != null) {
                     y var54 = var39.bO;
                     float var60 = var40 - var39.cw + var14.D;
                     float var64 = var42 - var39.cx + var14.E;
                     float var68 = var18;
                     Paint var71 = var0.R();
                     com.corrodinggames.rts.gameFramework.m.e var76 = var14.C;
                     var54.k();
                     var54.a(var68, var60, var64);
                     var54.a(var76, var60, var64, var71);
                     var54.l();
                     return;
                  }

                  if (var14.u) {
                     y var52 = var39.bO;
                     float var58 = var40 - var39.cw;
                     float var62 = var42 - var39.cx - var44;
                     float var66 = var18;
                     Paint var69 = var14.ah;
                     if (var69 == null) {
                        var69 = var0.aN();
                     }

                     if (var14.ai != null) {
                        float var72 = var14.ai.readNumber(var0);
                        if (var72 != 1.0F) {
                           Paint var77 = a;
                           var77.b(var69.e());
                           var77.a(var69.c());
                           int var81 = (int)(var69.f() * var72);
                           if (var81 < 0) {
                              var81 = 0;
                           }

                           if (var81 > 255) {
                              var81 = 255;
                           }

                           var77.c(var81);
                           var69 = var77;
                        }
                     }

                     int var73;
                     if (var14.N != null) {
                        var73 = (int)var14.N.readNumber(var0);
                     } else {
                        var73 = 0;
                     }

                     var73 += var0.a * var14.O;
                     if (var14.v != null) {
                        e var78 = var14.v;
                        com.corrodinggames.rts.gameFramework.m.e var82;
                        if (var78.b != null) {
                           var82 = var78.b[var0.bX.R()];
                        } else {
                           var82 = var78.a;
                        }

                        var52.k();
                        var52.a(var66, var58, var62);
                        float var85 = var14.p;
                        float var89 = var14.p;
                        if (var14.q) {
                           if (var14.r != null) {
                              float var91 = var14.r.readNumber(var0);
                              var85 = var91;
                              var89 = var91;
                           }

                           if (var14.s != null) {
                              var85 *= var14.s.readNumber(var0);
                           }

                           if (var14.t != null) {
                              var89 *= var14.t.readNumber(var0);
                           }
                        }

                        if (var85 != 1.0F || var89 != 1.0F) {
                           var52.a(var85, var89, var58, var62);
                        }

                        if (!var14.I) {
                           var52.a(var82, var58, var62, var69);
                        } else {
                           Rect var92 = a(var14, var78, var82, var73);
                           RectF var31 = a(var14, var78, var82, var58, var62);
                           var52.a(var82, var92, var31, var69);
                        }

                        var52.l();
                     }

                     if (var14.w != null) {
                        float var79 = var14.p;
                        float var83 = var14.p;
                        if (var14.q) {
                           if (var14.r != null) {
                              float var86 = var14.r.readNumber(var0);
                              var79 = var86;
                              var83 = var86;
                           }

                           if (var14.s != null) {
                              var79 *= var14.s.readNumber(var0);
                           }

                           if (var14.t != null) {
                              var83 *= var14.t.readNumber(var0);
                           }
                        }

                        e[] var87 = var14.w;
                        int var90 = 0;
                        int var93 = var87.length;
                        if (var14.A != null) {
                           var90 = (int)var14.A.readNumber(var0);
                           if (var90 < 0) {
                              var90 = 0;
                           }

                           if (var90 >= var87.length) {
                              var90 = var87.length;
                           }
                        }

                        if (var14.B != null) {
                           int var94 = (int)var14.B.readNumber(var0);
                           var93 = var90 + var94;
                           if (var93 < 0) {
                              var93 = 0;
                           }

                           if (var93 >= var87.length) {
                              var93 = var87.length;
                           }
                        }

                        for (int var95 = var90; var95 < var93; var95++) {
                           int var32 = var95;
                           if (var14.z) {
                              var32 = var14.w.length - 1 - var32;
                           }

                           e var33 = var87[var32];
                           com.corrodinggames.rts.gameFramework.m.e var34;
                           if (var33.b != null) {
                              var34 = var33.b[var0.bX.R()];
                           } else {
                              var34 = var33.a;
                           }

                           float var35 = var32 * var14.x;
                           var52.k();
                           var52.a(var66, var58, var62 - var35);
                           if (var79 != 1.0F || var83 != 1.0F) {
                              var52.a(var79, var83, var58, var62 - var35);
                           }

                           int var36 = var73 + var32 * var14.y;
                           Rect var37 = a(var14, var33, var34, var36);
                           RectF var38 = a(var14, var33, var34, var58, var62 - var35);
                           var52.a(var34, var37, var38, var69);
                           var52.l();
                        }
                     }
                  }

                  am var53 = null;
                  if (var14.ad != null) {
                     var53 = var14.ad.readUnit(var0);
                  }

                  if (var53 != null) {
                     float var59 = var40 - var39.cw;
                     float var63 = var42 - var39.cx - var44;
                     float var67 = var53.eo - var39.cw;
                     float var70 = var53.ep - var39.cx - var53.eq;
                     Paint var75 = var14.ah;
                     if (var75 == null) {
                        var75 = b;
                     }

                     if (var14.ai != null) {
                        float var80 = var14.ai.readNumber(var0);
                        if (var80 != 1.0F) {
                           Paint var84 = a;
                           var84.b(var75.e());
                           int var88 = (int)(var75.f() * var80);
                           if (var88 < 0) {
                              var88 = 0;
                           }

                           if (var88 > 255) {
                              var88 = 255;
                           }

                           var84.c(var88);
                           var75 = var84;
                        }
                     }

                     var39.bO.a(var59, var63, var67, var70, var75);
                  }
               }
            }
         }
      }
   }
}

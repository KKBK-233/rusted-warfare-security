package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.PointF;

public class bh extends com.corrodinggames.rts.game.g {
   public String bh;
   public int bi;
   public l bj;

   public static void a(bh var0, l var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3) {
      String var4 = var3;
      Integer var5 = var2.b(var4, "directDamage", (Integer)null);
      Integer var6 = var2.b(var4, "areaDamage", (Integer)null);
      if (var5 == null && var6 == null) {
         throw new RuntimeException("[" + var4 + "]: directDamage or areaDamage must be set");
      }

      var0.s = var2.a(var4, "targetGround", var0.s);
      var0.t = var2.a(var4, "targetGround_includeTargetHeight", var0.t);
      Integer var7 = var2.b(var4, "areaRadius", (Integer)null);
      if (var7 != null) {
         var0.i = var7;
      }

      var0.b = var2.b(var4, "directDamage", var0.b);
      var0.c = var2.b(var4, "areaDamage", var0.c);
      var0.d = var2.a(var4, "interceptProjectile_removeTargetLifeOnly", var0.d);
      var0.g = var2.a(var4, "areaDamageNoFalloff", var0.g);
      var0.j = var2.a(var4, "areaIgnoreUnitsCloserThan", var0.j);
      var0.h = var2.a(var4, "areaRadiusFromEdge", var0.h);
      if ("only-ignoreEnemy".equalsIgnoreCase(var2.b(var4, "friendlyFire", (String)null))) {
         var0.l = true;
      } else {
         Boolean var8 = var2.a(var4, "friendlyFire", (Boolean)null);
         if (var8 != null) {
            var0.l = false;
            var0.k = var8;
         }
      }

      var0.m = var2.a(var4, "areaHitAirAndLandAtSameTime", var0.m);
      var0.n = var2.a(var4, "areaHitUnderwaterAlways", var0.n);
      var0.o = var2.a(var4, "deflectionPower", var0.o);
      var0.p = var2.a(var4, "nukeWeapon", var0.p);
      var0.q = var2.a(var4, "shouldRevealFog", var0.q);
      var0.r = var2.a(var4, "alwaysVisibleInFog", var0.r);
      var0.v = var2.h(var4, "life");
      var0.u = var2.b(var4, "delayedStartTimer", 0.0F);
      var0.w = var2.a(var4, "speed", var0.w);
      var0.x = var2.a(var4, "frame", var0.x);
      var0.y = var2.a(var4, "drawType", var0.y);
      var0.z = var2.a(var4, "shadowFrame", var0.z);
      com.corrodinggames.rts.gameFramework.m.e var28 = var1.a(var2, var4, "image");
      if (var28 != null) {
         var0.B = var28;
      }

      com.corrodinggames.rts.gameFramework.m.e var9 = var1.a(var2, var4, "shadowImage");
      if (var9 != null) {
         var0.C = var9;
      }

      var0.ad = var2.a(var4, "beamImageOffsetRate", var0.ad);
      com.corrodinggames.rts.gameFramework.m.e var10 = var1.a(var2, var4, "beamImage");
      if (var10 != null) {
         var0.Y = var10;
         var0.X = true;
         if (var10.q < 20 && !com.corrodinggames.rts.gameFramework.l.ax()) {
            throw new RuntimeException("beamImage height must currently be 20 pixels or greater (performance when tiling)");
         }
      }

      com.corrodinggames.rts.gameFramework.m.e var11 = var1.a(var2, var4, "beamImageStart");
      if (var11 != null) {
         var0.Z = var11;
         if (var10 == null) {
            throw new RuntimeException("beamImageStart requires beamImage to be set");
         }
      }

      var0.aa = var2.a(var4, "beamImageStartRotated", false);
      com.corrodinggames.rts.gameFramework.m.e var12 = var1.a(var2, var4, "beamImageEnd");
      if (var12 != null) {
         var0.ab = var12;
         if (var10 == null) {
            throw new RuntimeException("beamImageEnd requires beamImage to be set");
         }
      }

      var0.ac = var2.a(var4, "beamImageEndRotated", false);
      var0.A = var2.a(var4, "invisible", var0.A);
      var0.D = var2.a(var4, "initialUnguidedSpeedHeight", var0.D);
      var0.E = var2.a(var4, "initialUnguidedSpeedX", var0.E);
      var0.F = var2.a(var4, "initialUnguidedSpeedY", var0.F);
      var0.G = var2.a(var4, "gravity", var0.G);
      var0.H = var2.a(var4, "trueGravity", var0.H);
      var0.I = var2.a(var4, "instant", var0.I);
      var0.L = var2.a(var4, "instantReuseLast", var0.L);
      var0.M = var2.a(var4, "instantReuseLast_alsoChangeTurretAim", var0.M);
      if (var0.M) {
         if (!var0.L) {
            throw new RuntimeException("[" + var4 + "]instantReuseLast_alsoChangeTurretAim also requires instantReuseLast");
         }

         var1.eA = true;
      }

      var0.N = var2.a(var4, "instantReuseLast_keepAreaDamageList", var0.N);
      var0.T = var2.a(var4, "moveWithParent", var0.T);
      var0.J = var2.a(var4, "disableLeadTargeting", var0.J);
      var0.K = var2.a(var4, "leadTargetingSpeedCalculation", var0.K);
      var0.ae = var2.a(var4, "ballistic", var0.ae);
      String var13 = var2.b(var4, "trailEffect", (String)null);
      if (var13 != null) {
         if (var13.equalsIgnoreCase("true")) {
            var0.af = true;
         } else if (var13.equalsIgnoreCase("false")) {
            var0.af = false;
         } else {
            var0.af = false;
            var0.ah = var1.a(var13, (z)null);
         }
      }

      String var14 = var2.b(var4, "effectOnCreate", (String)null);
      if (var14 != null) {
         var0.ai = var1.a(var14, (z)null);
      }

      var0.ag = var2.a(var4, "trailEffectRate", var0.ag);
      if (var0.af) {
         var0.ao = -1118720;
      }

      var0.am = var2.a(var4, "wobbleAmplitude", var0.am);
      var0.an = var2.b(var4, "wobbleFrequency", var0.an);
      if (var0.an <= 0.0F) {
         throw new RuntimeException("wobbleFrequency must be greater than 0");
      }

      var0.ak = com.corrodinggames.rts.game.units.custom.bi.a(var1, var2, var4, "spawnProjectilesOnEndOfLife", null);
      var0.aj = com.corrodinggames.rts.game.units.custom.bi.a(var1, var2, var4, "spawnProjectilesOnExplode", null);
      var0.al = com.corrodinggames.rts.game.units.custom.bi.a(var1, var2, var4, "spawnProjectilesOnCreate", null);
      var0.ao = var2.a(var4, "lightColor", var0.ao);
      var0.ap = var2.a(var4, "lightSize", var0.ap);
      var0.aq = var2.a(var4, "lightCastOnGround", var0.aq);
      var0.ar = var2.a(var4, "largeHitEffect", var0.ar);
      var0.O = var2.a(var4, "turnSpeed", var0.O);
      var0.P = var2.a(var4, "turnSpeedWhenNear", var0.P);
      var0.Q = var2.a(var4, "sweepSpeed", var0.Q);
      var0.R = var2.a(var4, "sweepOffset", var0.R);
      var0.S = var2.a(var4, "sweepOffsetFromTargetRadius", var0.S);
      var0.U = var2.a(var4, "drawUnderUnits", var0.U);
      var0.V = var2.a(var4, "lightingEffect", var0.V);
      var0.W = var2.a(var4, "laserEffect", var0.W);
      if (var0.W && var0.Y == null) {
         var0.aE = Color.a(80, 255, 0, 0);
      }

      if (var0.V && var0.s) {
         throw new RuntimeException("lightingEffect must be targeted, cannot be targetGround");
      }

      if (var0.W && var0.s) {
         throw new RuntimeException("laserEffect must be targeted, cannot be targetGround");
      }

      var0.as = var2.a(var4, "ballistic_delaymove_height", var0.as);
      var0.at = var2.a(var4, "ballistic_height", var0.at);
      var0.au = var2.a(var4, "targetSpeed", var0.au);
      var0.av = var2.a(var4, "targetSpeedAcceleration", var0.av);
      var0.aw = var2.a(var4, "autoTargetingOnDeadTarget", var0.aw);
      var0.ax = var2.a(var4, "autoTargetingOnDeadTargetRange", var0.ax);
      var0.ay = var2.a(var4, "autoTargetingOnDeadTargetLead", var0.ay);
      var0.az = var2.a(var4, "retargetingInFlight", var0.az);
      var0.aA = var2.a(var4, "retargetingInFlightSearchDelay", var0.aA);
      var0.aB = var2.a(var4, "retargetingInFlightSearchRange", var0.aB);
      var0.aC = var2.a(var4, "retargetingInFlightSearchLead", var0.aC);
      var0.aD = var2.a(var1, var4, "retargetingInFlightSearchOnlyTags", (h)null);
      if (var0.ax > 1500.0F) {
         throw new RuntimeException("for performance autoTargetingOnDeadTargetRange cannot be >1500");
      }

      if (var0.aB > 1500.0F) {
         throw new RuntimeException("for performance retargetingInFlightSearchRange cannot be >1500");
      }

      var0.aE = var2.a(var4, "color", var0.aE);
      var0.aG = var2.a(var4, "teamColorRatio", var0.aG);
      if (!(var0.aG < 0.0F) && !(var0.aG > 1.0F)) {
         var0.aH = var2.a(var4, "teamColorRatio_sourceRatio", 1.0F - var0.aG);
         if (var0.aH < 0.0F || var0.aH > 1.0F) {
            throw new RuntimeException("teamColorRatio_sourceRatio should be between 0-1 got:" + var0.aH);
         }

         if (var0.aG == 0.0F && var0.aH != 1.0F) {
            throw new RuntimeException("teamColorRatio_sourceRatio requires teamColorRatio");
         }

         var0.aF = var2.a(var4, "drawSize", var0.aF);
         var0.aI = var2.a(var4, "flameWeapon", var0.aI);
         var0.aJ = var2.a(var4, "hitSound", var0.aJ);
         var0.aL = var2.a(var4, "targetGroundHeightOffset", var0.aL);
         var0.aK = var2.a(var4, "targetGroundSpread", var0.aK);
         var0.aM = var2.a(var4, "speedSpread", var0.aM);
         var0.aO = var2.a(var4, "explodeOnEndOfLife", var0.aO);
         var0.aN = var2.a(var4, "ignoreParentShootDamageMultiplier", var0.aN);
         var0.aP = var2.a(var4, "pushForce", var0.aP);
         var0.aQ = var2.a(var4, "pushVelocity", var0.aQ);
         var0.aR = var2.a(var4, "buildingDamageMultiplier", var0.aR);
         var0.aS = var2.a(var4, "shieldDamageMultiplier", var0.aS);
         var0.aT = var2.a(var4, "shieldDefectionMultiplier", var0.aT);
         var0.aU = var2.a(var4, "hullDamageMultiplier", var0.aU);
         var0.aV = var2.a(var4, "armourIgnoreAmount", var0.aV);
         var0.aW = var2.a(var4, "areaExpandTime", var0.aW);
         String var15 = var2.b(var4, "explodeEffect", (String)null);
         if (var15 != null) {
            var0.aX = var1.a(var15, (z)null);
         }

         String var16 = var2.b(var4, "explodeEffectOnShield", (String)null);
         if (var16 != null) {
            var0.aY = var1.a(var16, (z)null);
         }

         bp var17 = bp.a(var1, var2, var4, "spawnUnit");
         if (var17 != null && !var17.b()) {
            var0.aZ = var17;
         }

         var0.ba = var2.b(var4, "unloadUpToXUnitsFromSource", var0.ba);
         var0.bb = var2.a(var4, "teleportSource", var0.bb);
         var0.bc = var2.a(var4, "convertHitToSourceTeam", var0.bc);
         var0.bd = com.corrodinggames.rts.game.units.custom.g.a(var2.b(var4, "tags", (String)null));
         com.corrodinggames.rts.gameFramework.utility.m var18 = var2.k(var3, "mutator");
         com.corrodinggames.rts.gameFramework.utility.m var19 = new com.corrodinggames.rts.gameFramework.utility.m();

         for (String var21 : var18) {
            String[] var22 = var21.split("_");
            if (var22.length > 1) {
               String var23 = var22[0];
               String var24 = var23 + "_";
               if (!var19.contains(var24) && var23.length() > "mutator".length()) {
                  var19.add(var24);
               }
            }
         }

         for (String var30 : var19) {
            com.corrodinggames.rts.game.h var31 = new com.corrodinggames.rts.game.h();
            var31.a = com.corrodinggames.rts.game.units.custom.g.a(var2.b(var4, var30 + "ifUnitWithTags", (String)null));
            var31.b = com.corrodinggames.rts.game.units.custom.g.a(var2.b(var4, var30 + "ifUnitWithoutTags", (String)null));
            if (var31.a == null && var31.b == null) {
               throw new RuntimeException("[" + var4 + "]" + var30 + " requires: unitWithTags and/or unitWithoutTags");
            }

            var31.c = var2.a(var4, var30 + "directDamageMultiplier", 1.0F);
            var31.d = var2.a(var4, var30 + "areaDamageMultiplier", 1.0F);
            com.corrodinggames.rts.game.units.custom.d.b var32 = com.corrodinggames.rts.game.units.custom.d.b.a(
               var1, var2, var3, var30 + "addResourcesDirectHit", true
            );
            if (var32 != null && var32.d()) {
               var31.e = var32;
               if (var0.s) {
                  throw new RuntimeException(
                     "["
                        + var4
                        + "]"
                        + var30
                        + "addResourcesDirectHit doesn't work with targetGround, as it will never get direct hits (use addResourcesAreaHit)"
                  );
               }
            }

            com.corrodinggames.rts.game.units.custom.d.b var33 = com.corrodinggames.rts.game.units.custom.d.b.a(
               var1, var2, var3, var30 + "addResourcesAreaHit", true
            );
            if (var33 != null && var33.d()) {
               var31.f = var33;
               if (var7 == null) {
                  throw new RuntimeException("[" + var4 + "]" + var30 + "addResourcesAreaHit requires areaRadius to be set");
               }
            }

            String var25 = var2.b(var4, var30 + "changedExplodeEffect", (String)null);
            if (var25 != null) {
               var31.g = var1.a(var25, (z)null);
               if (var31.g != null && !var31.g.a()) {
                  var31.g = null;
               }
            }

            boolean var26 = false;
            boolean var27 = false;
            if (!com.corrodinggames.rts.gameFramework.f.k(var31.c, 1.0F)) {
               var26 = true;
            }

            if (!com.corrodinggames.rts.gameFramework.f.k(var31.d, 1.0F) && var0.c != 0 && var0.i > 0) {
               var27 = true;
            }

            if (var31.e != null) {
               var26 = true;
            }

            if (var31.f != null) {
               var27 = true;
            }

            if (var26) {
               if (var0.be == null) {
                  var0.be = new com.corrodinggames.rts.gameFramework.utility.m();
               }

               var0.be.add(var31);
            }

            if (var27) {
               if (var0.bf == null) {
                  var0.bf = new com.corrodinggames.rts.gameFramework.utility.m();
               }

               var0.e = true;
               var0.bf.add(var31);
            }

            if (var31.g != null) {
               if (var0.bg == null) {
                  var0.bg = new com.corrodinggames.rts.gameFramework.utility.m();
               }

               var0.bg.add(var31);
            }
         }

         if (var0.c != 0 && var0.i > 0) {
            var0.e = true;
         }

         if ((var0.aP != 0.0F || var0.aQ != 0.0F) && var0.i > 0) {
            var0.e = true;
         }

         var0.f = !var0.e;
         var1.fT.add(var0);
      } else {
         throw new RuntimeException("teamColorRatio should be between 0-1 got:" + var0.aG);
      }
   }

   public static void a(bh var0, com.corrodinggames.rts.gameFramework.j.as var1) {
      var1.a(var0.bj);
      var1.c(var0.bh);
   }

   public static com.corrodinggames.rts.game.g b(com.corrodinggames.rts.gameFramework.j.k var0) {
      com.corrodinggames.rts.game.units.as var1 = var0.q();
      String var2 = var0.l();
      if (var1 == null) {
         return null;
      } else if (!(var1 instanceof l)) {
         com.corrodinggames.rts.gameFramework.l.b(
            "ProjectileTemplate:readInLinkCustom: Got non CustomUnitMetadata object of:" + var1.i() + " loading real_meta"
         );
         return null;
      } else {
         l var3 = (l)var1;
         bh var4 = var3.f(var2);
         if (var4 == null) {
            com.corrodinggames.rts.gameFramework.l.b("ProjectileTemplate:readInLinkCustom: Could not find projectile with name:" + var2);
            return null;
         } else {
            return var4;
         }
      }
   }

   public void a(
      com.corrodinggames.rts.game.units.am var1,
      com.corrodinggames.rts.game.f var2,
      com.corrodinggames.rts.game.units.am var3,
      float var4,
      float var5,
      float var6
   ) {
      bh var7 = this;
      if (var3 == null) {
         var2.aC = true;
         var2.n = var4;
         var2.o = var5;
         if (var7.aK != 0.0F) {
            var2.n = var2.n + com.corrodinggames.rts.gameFramework.f.a(var1, (int)(-var7.aK * 100.0F), (int)(var7.aK * 100.0F), 2) / 100.0F;
            var1.bC = (int)(var1.bC + var2.n);
            var2.o = var2.o + com.corrodinggames.rts.gameFramework.f.a(var1, (int)(-var7.aK * 100.0F), (int)(var7.aK * 100.0F), 3) / 100.0F;
            var1.bC = (int)(var1.bC + var2.o);
         }

         var2.p = 0.0F;
         var2.p = var2.p + var7.aL;
      } else if (var2.m) {
         var2.aC = true;
         if (!var7.J) {
            float var8 = var2.t;
            if (var7.au != -1.0F) {
               var8 = var7.au;
            }

            if (var7.K >= 0.0F) {
               var8 = var7.K;
            }

            PointF var9 = var3.a(var2.eo, var2.ep, var8, var2.h, var6);
            var2.n = var9.a;
            var2.o = var9.b;
         } else {
            var2.n = var3.eo;
            var2.o = var3.ep;
         }

         if (var7.t) {
            var2.p = var3.eq;
         } else {
            var2.p = 0.0F;
         }

         var2.p = var2.p + var7.aL;
         if (var7.aK != 0.0F) {
            var2.n = var2.n + com.corrodinggames.rts.gameFramework.f.a(var1, (int)(-var7.aK * 100.0F), (int)(var7.aK * 100.0F), 2) / 100.0F;
            var2.o = var2.o + com.corrodinggames.rts.gameFramework.f.a(var1, (int)(-var7.aK * 100.0F), (int)(var7.aK * 100.0F), 7) / 100.0F;
         }
      } else {
         var2.l = var3;
      }
   }
}

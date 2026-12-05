package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.u;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class m extends com.corrodinggames.rts.game.units.custom.a.a {
   public com.corrodinggames.rts.game.units.custom.d.b a;
   public boolean b;
   public boolean c;
   public float d = -1.0F;
   public q e;
   public LogicBoolean f;
   public com.corrodinggames.rts.game.units.custom.h g;
   public boolean h = true;
   public com.corrodinggames.rts.game.units.custom.d.b i;
   public UnitReference j;
   public int k = 1;
   public u l;
   public u m;
   public u n;
   public boolean o;
   public boolean p;
   public boolean q;
   public boolean r;
   public boolean s = false;
   public static final com.corrodinggames.rts.gameFramework.utility.m t = new com.corrodinggames.rts.gameFramework.utility.m();
   public static final n u = new n();

   public static void a(
      com.corrodinggames.rts.game.units.custom.l var0,
      ab var1,
      String var2,
      String var3,
      com.corrodinggames.rts.game.units.custom.a.d var4,
      String var5,
      boolean var6
   ) {
      boolean var7 = var1.a(var2, var3 + "takeResources_includeUnitsInTransport", false);
      boolean var8 = var1.a(var2, var3 + "takeResources_includeParent", false);
      LogicBoolean var9 = var1.b(var0, var2, var3 + "takeResources_includeReference", null);
      float var10 = var1.a(var2, var3 + "takeResources_includeUnitsWithinRange", -1.0F);
      boolean var11 = var1.a(var2, var3 + "takeResources_searchOnly", false);
      com.corrodinggames.rts.game.units.custom.d.b var12 = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "takeResources", true);
      if (var11 && var12 != null && !var12.c()) {
         throw new bo("[" + var2 + "]takeResources not supported with takeResources_searchOnly");
      }

      boolean var13 = var1.a(var2, var3 + "takeResources_saveFirstUnitToCustomTarget1", false);
      boolean var14 = var1.a(var2, var3 + "takeResources_saveFirstUnitToCustomTarget2", false);
      if (var7 || var8 || !(var10 < 0.0F) || var9 != null) {
         m var15 = new m();
         var4.ac.add(var15);
         var15.b = var7;
         var15.d = var10;
         var15.c = var8;
         var15.f = var9;
         var15.a = var12;
         var15.s = var1.a(var2, var3 + "takeResources_directTransferStoppingAtZero", var15.s);
         var15.e = (q)var1.a(var2, "takeResources_includeUnitsWithinRange_team", com.corrodinggames.rts.game.q.a, q.class);
         var15.g = var1.a(var0, var2, var3 + "takeResources_excludeUnitsWithoutTags", (com.corrodinggames.rts.game.units.custom.h)null);
         var15.j = UnitReference.parseUnitReferenceFromConf(var0, var1, var2, var3 + "takeResources_excludeUnitsWithoutCustomTarget1EqualTo", null);
         if (var15.s) {
            var15.h = false;
         }

         var15.h = var1.a(var2, var3 + "takeResources_excludeUnitsWithoutAllResources", var15.h);
         if (var11) {
            var15.k = 200;
            var15.q = true;
            var15.r = true;
         }

         var15.k = var1.b(var2, var3 + "takeResources_maxUnits", var15.k);
         var15.l = var1.a(var0, var2, var3 + "takeResources_triggerActionIfAnyCollected", (u)null);
         var15.m = var1.a(var0, var2, var3 + "takeResources_triggerActionIfNoneCollected", (u)null);
         var15.n = var1.a(var0, var2, var3 + "takeResources_triggerActionForEach", (u)null);
         var15.o = var13;
         var15.p = var14;
         var15.q = var1.a(var2, var3 + "takeResources_discardCollected", var15.q);
         var15.r = var1.a(var2, var3 + "takeResources_keepResourcesOnTarget", var15.r);
         if (!var11 || var15.q && var15.r) {
            var15.i = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "takeResources_excludeUnitsWithTheseResources", true);
            if (var15.i != null && var15.i.c()) {
               var15.i = null;
            }

            if (var15.s) {
               if (var15.a.e()) {
                  throw new bo("[" + var2 + "]takeResources_directTransferStoppingAtZero:true only supports custom resources right now");
               }

               if (var15.h) {
                  throw new bo(
                     "["
                        + var2
                        + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_excludeUnitsWithoutAllResources:true"
                  );
               }

               if (var15.r) {
                  throw new bo(
                     "["
                        + var2
                        + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_keepResourcesOnTarget:true"
                  );
               }

               if (var15.q) {
                  throw new bo(
                     "[" + var2 + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_discardCollected:true"
                  );
               }
            }
         } else {
            throw new bo(
               "[" + var2 + "]takeResources_searchOnly shortcut expects takeResources_discardCollected and takeResources_keepResourcesOnTarget to be true"
            );
         }
      } else {
         if (var12 != null && !var12.c()) {
            throw new bo(
               "["
                  + var2
                  + "]takeResources requires an include (eg: takeResources_includeUnitsWithinRange, takeResources_includeUnitsInTransport) otherwise no results would be found"
            );
         }

         if (var11) {
            throw new bo(
               "[" + var2 + "]takeResources_searchOnly requires an include (eg: takeResources_includeUnitsWithinRange) otherwise no results would be found"
            );
         }
      }
   }

   @Override
   public boolean a(com.corrodinggames.rts.game.units.custom.j var1, s var2, PointF var3, am var4, int var5) {
      com.corrodinggames.rts.gameFramework.utility.m var6 = t;
      var6.clear();
      if (this.b) {
         for (am var8 : var1.B) {
            if (var8 != null && !var8.bV) {
               var6.add(var8);
            }
         }
      }

      if (this.c) {
         if (var1.cO != null) {
            var6.add(var1.cO);
         } else if (var1.cN != null) {
            var6.add(var1.cO);
         }
      }

      if (this.f != null) {
         am var15 = this.f.readUnit(var1);
         if (var15 != null && !var15.bV) {
            var6.add(var15);
         }
      }

      if (this.d > 0.0F) {
         u.b = this.d * this.d;
         u.a = this.g;
         u.c = true;
         u.d = this.e;
         u.e = var6;
         com.corrodinggames.rts.gameFramework.l var16 = com.corrodinggames.rts.gameFramework.l.B();
         var16.cc.a(var1.eo, var1.ep, this.d, var1, 0.0F, u);
      }

      if (this.g != null) {
         for (int var17 = var6.size() - 1; var17 >= 0; var17--) {
            am var22 = (am)var6.get(var17);
            if (!com.corrodinggames.rts.game.units.custom.g.a(this.g, var22.de())) {
               var6.remove(var17);
            }
         }
      }

      if (this.h) {
         for (int var18 = var6.size() - 1; var18 >= 0; var18--) {
            am var23 = (am)var6.get(var18);
            if (!this.a.b(var23)) {
               var6.remove(var18);
            }
         }
      }

      if (this.i != null) {
         for (int var19 = var6.size() - 1; var19 >= 0; var19--) {
            am var24 = (am)var6.get(var19);
            if (this.i.b(var24)) {
               var6.remove(var19);
            }
         }
      }

      if (this.j != null) {
         am var20 = this.j.get(var1);

         for (int var25 = var6.size() - 1; var25 >= 0; var25--) {
            am var9 = (am)var6.get(var25);
            if (var9.bu != var20) {
               var6.remove(var25);
            }
         }
      }

      if (this.n != null) {
         var6 = new com.corrodinggames.rts.gameFramework.utility.m(var6);
      }

      boolean var21 = false;
      boolean var26 = false;
      am var28 = null;
      int var10 = 0;
      int var11 = 0;

      for (int var12 = 0; var12 < var6.size(); var12++) {
         am var13 = (am)var6.get(var12);
         if (var28 == null) {
            var28 = var13;
         }

         if (this.s) {
            boolean var14 = this.a.a(var13, var1);
            if (!var14) {
               continue;
            }
         } else {
            if (!this.r) {
               this.a.a(var13);
            }

            if (!this.q) {
               this.a.h(var1);
            }
         }

         if (this.n != null && var13 != null) {
            PointF var29 = new PointF(var13.eo, var13.ep);
            this.n.a(var1, var29, var13, var5 + 1, var11);
            var11++;
         }

         var21 = true;
         if (++var10 >= this.k) {
            var26 = true;
            break;
         }
      }

      if (var28 != null) {
         if (this.o) {
            var1.bu = var28;
         }

         if (this.p) {
            var1.bv = var28;
         }
      }

      if (var21) {
         if (this.l != null) {
            this.l.a(var1, var3, var4, var5 + 1, 0);
         }
      } else if (this.m != null) {
         this.m.a(var1, var3, var4, var5 + 1, 0);
      }

      var6.clear();
      return true;
   }
}

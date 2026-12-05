package com.corrodinggames.rts.gameFramework.n;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.f.n;
import com.corrodinggames.rts.gameFramework.f.r;
import com.corrodinggames.rts.gameFramework.j.ad;

public class d {
   public static void a(f var0, a var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      boolean var3 = false;
      if (!var1.j) {
         var3 = true;
      }

      var0.a(var1);
      var1.i = true;
      var1.j = true;
      var1.k = var2.by;
      boolean var4 = false;
      if (var1.A != null) {
         String var5 = var1.A.b();
         n var6 = var2.bS.h.a(null, var5);
         if (var6 != null) {
            String var7 = "globalMessage_delayPerChar";
            String var8 = var1.b(var7);
            if (var8 != null) {
               if (var8.equals("slow")) {
                  var6.e = 18;
               } else {
                  int var9 = var1.b(var7, -1);
                  if (var9 != -1) {
                     var6.e = var9;
                  }
               }
            }

            int var37 = var1.c("globalMessage_textColor", -1);
            if (var37 != -1) {
               var6.f = var37;
            }
         }

         var4 = true;
      }

      String var19 = var1.b("debugMessage");
      if (var19 != null) {
         var1.h("Debug: " + var19);
         if (var2.bv && var2.bl) {
            String var20 = "Debug: " + var19;
            ad.a((String)null, var20);
         }

         var4 = true;
      }

      boolean var21 = var1.a("showOnMap", false);
      if (var21) {
         var2.bW.a(var1.b(), var1.c(), r.d);
         var4 = true;
      }

      if (var1.f.a > 0) {
         for (com.corrodinggames.rts.gameFramework.n.a.a var29 : var1.f) {
            if (var29.c(var1)) {
               var4 = true;
            }
         }
      }

      if (var1.g == e.a) {
         if (var3) {
            var1.h("objective met");
         }

         var4 = true;
      }

      if (var1.g == e.k) {
         var4 = true;
      }

      if (var1.g == e.i) {
         var4 = true;
      }

      if (var1.g == e.j) {
         var4 = true;
      }

      if (var1.g == e.g) {
         var4 = true;
      }

      if (var1.g == e.h) {
         var4 = true;
         float var23 = var1.b();
         float var30 = var1.c();
         var2.b(var23, var30);
      }

      if (var1.g == e.e) {
         float var24 = var1.b();
         float var31 = var1.c();
         float var38 = 0.0F;
         float var10 = 0.0F;
         com.corrodinggames.rts.game.n var11 = var1.a();
         Object var12 = null;
         boolean var13 = false;
         Object var14 = null;
         boolean var15 = false;
         if (var11 == null) {
            var1.g("No team set, cannot spawn");
         } else if (var1.v != null) {
            var1.v.a(var24, var31, var38, var10, var11, var13, (am)var12, (com.corrodinggames.rts.gameFramework.utility.m)var14, var15);
         } else {
            var1.g("No valid unit list to spawn");
         }

         var4 = true;
      }

      if (var1.g == e.c) {
         com.corrodinggames.rts.game.n var28 = var1.a();
         if (var28 == null) {
            var1.g("Team not set for changeCredits");
         } else {
            Integer var36 = var1.d("set");
            if (var36 != null) {
               var28.o = var36.intValue();
            }

            Integer var44 = var1.d("add");
            if (var44 != null) {
               var28.d((float)var44.intValue());
            }

            var4 = true;
         }
      } else if (var1.g == e.d) {
         com.corrodinggames.rts.game.n var27 = var1.a();
         if (var27 == null) {
            var1.g("Team not set for event_teamTags");
         } else {
            String var35 = var1.a("addTeamTags", (String)null);
            if (var35 != null) {
               com.corrodinggames.rts.game.units.custom.h var42 = com.corrodinggames.rts.game.units.custom.g.a(var35);
               var27.b(var42);
            }

            String var43 = var1.a("removeTeamTags", (String)null);
            if (var43 != null) {
               com.corrodinggames.rts.game.units.custom.h var47 = com.corrodinggames.rts.game.units.custom.g.a(var43);
               var27.c(var47);
            }

            var4 = true;
         }
      } else if (var1.g == e.b) {
         String var26 = var1.b("target");
         if (var26 == null) {
            f.i("Move trigger has no target id:" + var1.a);
         } else {
            PointF var34 = var0.f(var26);
            if (var34 == null) {
               f.i("Move trigger: Cannot find target for:" + var1.a + " target:" + var26);
            } else {
               com.corrodinggames.rts.game.n var41 = var1.a();
               if (var41 == null) {
                  f.i("Team not set map trigger:" + var1.a);
               } else {
                  int var45 = 0;
                  com.corrodinggames.rts.gameFramework.e var48 = var2.cf.b(var41);

                  for (am var52 : am.bE) {
                     if (var52.bX == var41 && var52 instanceof y && var1.a(var52) && var1.b(var52)) {
                        y var54 = (y)var52;
                        var48.a(var54);
                        var45++;
                     }
                  }

                  var48.a(var34.a, var34.b);
                  if (var3) {
                     var0.b("firstActivation: move at:" + var2.by + " for teamId:" + var41.k + " to targetId:" + var26 + " (#units:" + var45 + ")");
                  }

                  if (var1.b("unload") != null) {
                     for (am var49 : am.bE) {
                        if (var49.bX == var41 && var49 instanceof y && var1.a(var49) && var1.b(var49) && var49.cr()) {
                           y var51 = (y)var49;
                           com.corrodinggames.rts.gameFramework.e var53 = var2.cf.b(var41);
                           var53.e = true;
                           var53.a(var51);
                           com.corrodinggames.rts.game.units.a.c var55 = var51.cp();
                           var53.a(var55);
                        }
                     }
                  }

                  var4 = true;
               }
            }
         }
      } else {
         if (var1.g == e.f) {
            com.corrodinggames.rts.gameFramework.utility.m var25 = new com.corrodinggames.rts.gameFramework.utility.m();

            for (am var39 : am.bE) {
               if (var39 instanceof y && var1.a(var39) && var1.b(var39)) {
                  var25.add(var39);
               }
            }

            if (var25.size() > 0) {
               for (am var40 : var25) {
                  var40.ci();
                  if (var40 instanceof y && var40.bI()) {
                     var2.bU.a((y)var40);
                  }
               }
            }

            var4 = true;
         }

         if (!var4) {
            var1.h("Trigger activated with no effect");
         }
      }
   }
}

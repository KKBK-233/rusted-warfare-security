package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.ak;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.bp;
import com.corrodinggames.rts.gameFramework.utility.ab;
import java.util.ArrayList;

public class e extends com.corrodinggames.rts.game.units.custom.a.a {
   public bp a;
   public ArrayList b;
   public int c;
   public boolean d;
   public boolean e;
   public boolean f;

   public static void a(
      com.corrodinggames.rts.game.units.custom.l var0,
      ab var1,
      String var2,
      String var3,
      com.corrodinggames.rts.game.units.custom.a.d var4,
      String var5,
      boolean var6
   ) {
      bp var7 = bp.a(var0, var1, var2, var3 + "attachments_addNewUnits");
      int var8 = var1.b(var2, var3 + "attachments_deleteNumUnits", 0);
      boolean var9 = var1.a(var2, var3 + "attachments_disconnect", false);
      boolean var10 = var1.a(var2, var3 + "attachments_unload", false);
      boolean var11 = var1.a(var2, var3 + "disconnectFromParent", false);
      if (!var7.b() || var8 != 0 || var11 || var9 || var10) {
         e var12 = new e();
         var12.a = var7;
         String var13 = var1.b(var2, "attachments_onlyOnSlots", (String)null);
         if (var13 != null) {
            String[] var14 = var13.split(",");

            for (String var18 : var14) {
               var18 = var18.trim();
               if (!var18.equals("")) {
                  com.corrodinggames.rts.game.units.custom.b.n var19 = var0.i(var18);
                  if (var12.b == null) {
                     var12.b = new ArrayList();
                  }

                  if (var19 == null) {
                     throw new bo("[" + var2 + "]attachments_onlyOnSlots: Could not find attachment slot with name: " + var18);
                  }

                  var12.b.add(var19);
               }
            }
         }

         var12.c = var8;
         var12.f = var11;
         var12.d = var9;
         var12.e = var10;
         var4.ac.add(var12);
      }
   }

   @Override
   public boolean a(com.corrodinggames.rts.game.units.custom.j var1, s var2, PointF var3, am var4, int var5) {
      if ((this.d || this.e) && var1.C != null && var1.C.size() > 0) {
         for (int var6 = var1.C.size() - 1; var6 >= 0; var6--) {
            am var7 = (am)var1.C.get(var6);
            if (var7 != null) {
               if (this.b != null) {
                  boolean var8 = false;

                  for (com.corrodinggames.rts.game.units.custom.b.n var10 : this.b) {
                     if (var10.a() == var6) {
                        var8 = true;
                        break;
                     }
                  }

                  if (!var8) {
                     continue;
                  }
               }

               if (var7 instanceof y) {
                  y var17 = (y)var7;
                  if (this.e) {
                     boolean var20 = var1.B.size() % 2 == 0;
                     var1.a(var17, true, var20);
                  } else {
                     var17.bx();
                  }
                  break;
               }

               com.corrodinggames.rts.gameFramework.l.e("Failed to deattach unit:" + var7.r().i() + " is not an OrderableUnit");
            }
         }
      }

      if (this.c != 0) {
         label144:
         for (int var13 = 0; var13 < this.c; var13++) {
            if (var1.C != null && var1.C.size() > 0) {
               int var15 = var1.C.size() - 1;

               am var18;
               while (true) {
                  if (var15 < 0) {
                     continue label144;
                  }

                  var18 = (am)var1.C.get(var15);
                  if (var18 != null) {
                     if (this.b == null) {
                        break;
                     }

                     boolean var21 = false;

                     for (com.corrodinggames.rts.game.units.custom.b.n var11 : this.b) {
                        if (var11.a() == var15) {
                           var21 = true;
                           break;
                        }
                     }

                     if (var21) {
                        break;
                     }
                  }

                  var15--;
               }

               var18.ci();
            }
         }
      }

      if (this.a != null) {
         com.corrodinggames.rts.gameFramework.utility.m var14 = new com.corrodinggames.rts.gameFramework.utility.m();
         this.a.a(var14, var1.bX, var1, true);

         for (am var19 : var14) {
            boolean var22 = false;
            if (!(var19 instanceof y)) {
               com.corrodinggames.rts.gameFramework.l.e("Failed to attach unit:" + var19.r().i() + " is not an OrderableUnit");
            } else {
               y var24 = (y)var19;
               if (this.b != null) {
                  for (com.corrodinggames.rts.game.units.custom.b.n var12 : this.b) {
                     if (var1.a(var12) == null && var1.a(var24, var12)) {
                        var24.cQ = -9999;
                        var22 = true;
                        break;
                     }
                  }
               } else {
                  for (com.corrodinggames.rts.game.units.custom.b.n var27 : var1.x.aA) {
                     if (var1.a(var27) == null && var1.a(var24, var27)) {
                        var24.cQ = -9999;
                        var22 = true;
                        break;
                     }
                  }
               }

               if (!var22) {
                  var24.a();
               }
            }
         }
      }

      if (this.f) {
         if (var1.cO != null) {
            var1.bx();
         }

         if (var1.cN != null) {
            if (var1.cN instanceof ak) {
               ((ak)var1.cN).e(var1);
            } else {
               com.corrodinggames.rts.gameFramework.l.g("transportedBy is not a TransportInterface");
               var1.cN = null;
            }
         }
      }

      return true;
   }
}

package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import java.util.ArrayList;

public class f {
   public String a;
   public int b;
   public int c;
   public float d;
   public float e;
   public float f;
   public boolean g;
   public float h;
   public float i;
   public LogicBoolean j;
   public m k;
   public com.corrodinggames.rts.gameFramework.utility.m l = new com.corrodinggames.rts.gameFramework.utility.m();
   public boolean m = true;
   public float n;
   public boolean o;
   public ArrayList p = new ArrayList();
   public float q;

   public f(String var1) {
      this.a = var1;
   }

   public void a(l var1) {
      for (c var3 : this.l) {
         if (var3.a == com.corrodinggames.rts.game.units.custom.d.c
            || var3.a == com.corrodinggames.rts.game.units.custom.d.d
            || var3.a == com.corrodinggames.rts.game.units.custom.d.f
            || var3.a == com.corrodinggames.rts.game.units.custom.d.e
            || var3.a == com.corrodinggames.rts.game.units.custom.d.j) {
            boolean var4 = false;

            for (ba var8 : var1.ax) {
               if (var3.c.equals(var8.b)) {
                  var3.b = var8.a;
                  var4 = true;
                  break;
               }
            }

            if (!var4) {
               throw new bo("Cannot find leg:" + var3.c + " for animation:" + this.a);
            }
         }

         if (var3.b < 0) {
            throw new bo("Cannot find target for:" + var3.c + " for animation:" + this.a);
         }
      }
   }

   public boolean a(n var1) {
      for (n var3 : this.p) {
         if (var3 == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean a() {
      return this.o;
   }

   public void a(l var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3, String var4) {
      boolean var5 = false;
      String var6 = null;
      String var7 = var2.b(var3, var4 + "onActions", (String)null);
      if (var7 != null) {
         for (String var11 : var7.split(",")) {
            var11 = var11.trim();
            if (!var11.equals("")) {
               n var12 = com.corrodinggames.rts.game.units.custom.n.a(var11);
               if (var12 == null) {
                  throw new bo("Unknown action type: " + var11 + " on animation:" + this.a);
               }

               f var13 = var1.a(var12);
               if (var13 != null) {
                  throw new bo("Cannot add action: " + var11 + " to:" + this.a + " it already exists on:" + var13.a);
               }

               this.p.add(var12);
            }
         }
      }

      this.q = var2.a(var3, var4 + "onActionsQueuedUnitPlayAt", 0.0F);
      this.b = var2.b(var3, var4 + "start", 0);
      this.c = var2.b(var3, var4 + "end", -1);
      if (this.c != -1 && this.c < this.b) {
         throw new RuntimeException("animationEnd cannot before animationStart on animation:" + this.a);
      }

      this.k = com.corrodinggames.rts.game.units.custom.m.a(var1, var2, var3, "", true);
      this.h = var2.d(var3, var4 + "blendIn", -1.0F);
      this.i = var2.d(var3, var4 + "blendOut", -1.0F);
      this.j = var2.a(var1, var3, var4 + "playbackRate", null, LogicBoolean$ReturnType.number);
      this.d = var2.a(var3, var4 + "scale_start", 1.0F);
      this.e = var2.a(var3, var4 + "scale_end", 1.0F);
      Float var17 = var2.a(var3, var4 + "speed", (Float)null);
      if (var17 != null) {
         this.f = var17;
         var5 = true;
         var6 = "speed";
      } else {
         this.f = 40.0F;
      }

      this.g = var2.a(var3, var4 + "pingPong", false);
      float var18 = 1.0F * this.f;
      float var19 = var2.a(var3, var4 + "KeyframeTimeScale", 1.0F);
      if (this.c != -1) {
         var5 = true;
         var6 = "animationEnd";
         c var21 = new c();
         var21.a = com.corrodinggames.rts.game.units.custom.d.a;
         this.l.add(var21);
         int var24 = this.c - this.b + 1;
         var18 *= var24;
         var21.a(0.0F, this.b);
         var21.a(var18, this.c + 0.99F);
      }

      if (this.d != 1.0F || this.e != 1.0F) {
         var5 = true;
         var6 = "animationScaleX";
         c var22 = new c();
         var22.a = com.corrodinggames.rts.game.units.custom.d.b;
         this.l.add(var22);
         var22.a(0.0F, this.d);
         var22.a(var18, this.e);
      }

      if (var5) {
         this.n = var18;
      }

      String var23 = var4 + "leg";
      String var25 = var4 + "arm";
      com.corrodinggames.rts.gameFramework.utility.m var26 = var2.f(var3, var23, var25);
      var26.addAll(var2.k(var3, var4 + "turret"));
      var26.addAll(var2.k(var3, var4 + "body"));
      var26.addAll(var2.k(var3, var4 + "effect"));

      for (String var15 : var26) {
         boolean var16 = false;
         if (!var16) {
            if (var5) {
               throw new bo("Cannot mix new (" + var15 + ") and old style (" + var6 + ") animations on:" + this.a);
            }

            this.a(var1, var2, var3, var4, var15);
         }
      }

      com.corrodinggames.rts.gameFramework.utility.m var27 = new com.corrodinggames.rts.gameFramework.utility.m();
      this.m = false;

      for (c var29 : this.l) {
         var29.a(var19);
         var29.c();
         if (this.n < var29.d) {
            this.n = var29.d;
         }

         if (var29.e.length > 0) {
            this.o = true;
            if (var29.a != com.corrodinggames.rts.game.units.custom.d.a && var29.a != com.corrodinggames.rts.game.units.custom.d.b) {
               this.m = true;
            }

            var27.add(var29);
         }
      }

      this.l = var27;
   }

   public c a(String var1, String var2) {
      Object var5 = null;
      d var3;
      int var4;
      if (var2.startsWith("leg") || var2.startsWith("arm")) {
         var4 = -1;
         if (var1.equalsIgnoreCase("x")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.c;
         } else if (var1.equalsIgnoreCase("y")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.d;
         } else if (var1.equalsIgnoreCase("dir")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.e;
         } else if (var1.equalsIgnoreCase("height")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.f;
         } else {
            if (!var1.equalsIgnoreCase("alpha")) {
               throw new bo("Unknown leg/arm animation type:" + var1 + " on animation:" + this.a);
            }

            var3 = com.corrodinggames.rts.game.units.custom.d.j;
         }
      } else if (var2.startsWith("turret")) {
         var4 = Integer.parseInt(var2.substring("turret".length()));
         var4--;
         if (var1.equalsIgnoreCase("x")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.g;
         } else {
            if (!var1.equalsIgnoreCase("y")) {
               throw new bo("Unknown turret animation type:" + var1 + " on animation:" + this.a);
            }

            var3 = com.corrodinggames.rts.game.units.custom.d.h;
         }
      } else if (var2.startsWith("body")) {
         var4 = 0;
         if (var1.equalsIgnoreCase("scale")) {
            var3 = com.corrodinggames.rts.game.units.custom.d.b;
         } else {
            if (!var1.equalsIgnoreCase("frame")) {
               throw new bo("Unknown body animation type:" + var1 + " on animation:" + this.a);
            }

            var3 = com.corrodinggames.rts.game.units.custom.d.a;
         }
      } else {
         if (!var2.startsWith("effect")) {
            throw new bo("Unknown animation target:" + var2 + " on animation:" + this.a);
         }

         var4 = 0;
         var3 = com.corrodinggames.rts.game.units.custom.d.i;
         var2 = "event";
      }

      for (c var7 : this.l) {
         if (var7.a == var3 && var2.equals(var7.c)) {
            return var7;
         }
      }

      c var9 = new c();
      var9.a = var3;
      var9.b = var4;
      var9.c = var2;
      this.l.add(var9);
      return var9;
   }

   public void a(l var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3, String var4, String var5) {
      String var6 = var5.substring(var4.length());
      String var7 = var6.split("_")[0];
      String var8 = var4 + var7 + "_";
      String var9 = var5;
      String var11 = var9.substring(var8.length());

      float var10;
      try {
         var10 = com.corrodinggames.rts.gameFramework.utility.ab.a(var11, false, var3, var9);
      } catch (NumberFormatException var25) {
         throw new bo("Failed to read time:" + var11 + " in key:" + var9 + " section:" + var3 + " expected a float with optional 's' or 'ms' postfix");
      }

      String var12 = var2.e(var3, var9);
      if (var12.startsWith("{") && var12.endsWith("}")) {
         var12 = var12.substring(1, var12.length() - 1);
         String[] var13 = var12.split(",");
         c var14 = null;

         for (String var18 : var13) {
            String[] var19 = var18.split(":");
            if (var19.length != 2) {
               throw new bo("Unknown format on part:" + var18 + " of: " + var12, var3, var9);
            }

            String var20 = var19[0].trim();
            String var21 = var19[1].trim();
            c var22 = this.a(var20, var7);
            if (var14 != var22) {
               if (var14 != null) {
                  var14.b();
               }

               var14 = var22;
            }

            try {
               var22.a(var1, var10, var20, var21);
            } catch (bo var24) {
               throw new bo(var24.getMessage() + " (as part of key:" + var9 + " section:" + var3 + ")", var24);
            }
         }

         if (var14 != null) {
            var14.b();
         }
      } else {
         throw new bo("Unknown format:" + var12, var3, var9);
      }
   }
}

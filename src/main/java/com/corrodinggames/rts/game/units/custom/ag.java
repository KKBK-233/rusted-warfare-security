package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.br;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

public class ag {
   static boolean a = false;
   static int b;
   static int c;
   public static int d;
   static com.corrodinggames.rts.gameFramework.i.b e;
   static boolean f;
   public static HashMap g = new HashMap();
   public static HashMap h = new HashMap();
   static int i;
   static int j;
   static boolean k;
   static int l;
   public static com.corrodinggames.rts.gameFramework.utility.m m = new com.corrodinggames.rts.gameFramework.utility.m();
   static HashMap n = new HashMap();
   static final Object o = new Object();
   public static float p = 50.0F;
   public static float q = 50.0F;
   static com.corrodinggames.rts.gameFramework.i.b r = null;
   static String s = null;

   public static void a(int var0) {
      if (e != null) {
         e.G += var0;
      }
   }

   public static void a() {
      i();
      j();
   }

   public static void a(com.corrodinggames.rts.gameFramework.m.e var0) {
      if (var0 != null && !var0.v) {
         if (com.corrodinggames.rts.gameFramework.l.az() && var0 instanceof com.corrodinggames.rts.gameFramework.m.h) {
            return;
         }

         var0.v = true;
         a(var0.u());
      }
   }

   public static void a(com.corrodinggames.rts.gameFramework.m.e[] var0) {
      if (var0 != null) {
         com.corrodinggames.rts.gameFramework.m.e var1 = null;

         for (com.corrodinggames.rts.gameFramework.m.e var5 : var0) {
            if (var5 != var1) {
               a(var5);
            }

            if (var1 == null) {
               var1 = var5;
            }
         }
      }
   }

   public static void a(com.corrodinggames.rts.gameFramework.a.i var0) {
      if (!var0.g) {
         var0.g = true;
         if (e != null) {
            e.H = e.H + var0.a();
         }
      }
   }

   public static boolean a(com.corrodinggames.rts.gameFramework.utility.m var0) {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      ArrayList var5 = new ArrayList(com.corrodinggames.rts.game.units.custom.l.c);
      ArrayList var6 = new ArrayList(com.corrodinggames.rts.game.units.custom.l.d);
      com.corrodinggames.rts.gameFramework.utility.m var7 = new com.corrodinggames.rts.gameFramework.utility.m();
      String var8 = null;

      for (l var10 : var0) {
         l var11 = a(var10);
         if (var11 == null) {
            com.corrodinggames.rts.gameFramework.l.e("Failed to apply changes to unit type: " + var10.M);
            var2 = true;
            if (var8 == null && s != null) {
               var8 = s;
            }
         } else {
            com.corrodinggames.rts.gameFramework.l.e("Changes applied to unit type: " + var10.M);
            var3 = true;
            var7.add(var11);
         }
      }

      if (var8 != null && com.corrodinggames.rts.gameFramework.l.at()) {
         var1.c("Unit errors", var8);
      }

      if (var3 && !c(false)) {
         var2 = true;
      }

      if (var3 && !var2) {
         com.corrodinggames.rts.game.units.custom.l.e = null;
         e();
         s = null;
         com.corrodinggames.rts.game.n.P();
         com.corrodinggames.rts.gameFramework.f.g.K();
         var4 = true;
         if (!var2) {
            for (l var16 : var7) {
               if (var16.gt.size() > 0) {
                  var1.a(var16.gt.size() + " Warning(s) loading: " + var16.b() + " \n" + (String)var16.gt.get(0), 1);
                  var16.gt.clear();
                  var4 = false;
                  break;
               }
            }
         }
      }

      if (var2) {
         com.corrodinggames.rts.gameFramework.l.e("Failed to load some units, keeping old config");
         synchronized (com.corrodinggames.rts.game.units.custom.l.c) {
            com.corrodinggames.rts.game.units.custom.l.c.clear();
            com.corrodinggames.rts.game.units.custom.l.c.addAll(var5);
         }

         com.corrodinggames.rts.game.units.custom.l.d = var6;
      }

      return var4;
   }

   public static void b() {
      com.corrodinggames.rts.gameFramework.utility.m var0 = new com.corrodinggames.rts.gameFramework.utility.m();
      b = 0;
      c = 0;
      d = 0;

      for (com.corrodinggames.rts.game.units.am var2 : com.corrodinggames.rts.game.units.am.bF()) {
         com.corrodinggames.rts.game.units.as var3 = var2.r();
         if (var3 instanceof l && !var0.contains(var3)) {
            var0.add((l)var3);
         }
      }

      if (var0.size() > 0) {
         boolean var4 = a(var0);
      }
   }

   public static void c() {
      boolean var0 = false;
      com.corrodinggames.rts.gameFramework.utility.m var1 = new com.corrodinggames.rts.gameFramework.utility.m();

      for (l var3 : com.corrodinggames.rts.game.units.custom.l.c) {
         boolean var4 = false;

         for (aa var6 : var3.k) {
            long var7 = var6.a(false);
            if (var7 != var6.a) {
               var4 = true;
               var6.a = var7;
            }
         }

         if (var4) {
            if (!var0) {
               com.corrodinggames.rts.gameFramework.l.e("Detected unit changes");
               var0 = true;
            }

            var1.add(var3);
         }
      }

      if (var1.size() > 0) {
         a(var1);
      }
   }

   public static void d() {
      if (com.corrodinggames.rts.game.units.custom.l.e != null) {
         com.corrodinggames.rts.gameFramework.l.e(
            "applyPendingNetworkUnits: Applying new network units from server (" + com.corrodinggames.rts.game.units.custom.l.e.size() + " units)"
         );
         com.corrodinggames.rts.game.units.custom.l.d = com.corrodinggames.rts.game.units.custom.l.e;
         com.corrodinggames.rts.game.units.custom.l.e = null;
         e();
      } else {
         com.corrodinggames.rts.gameFramework.l.e("applyPendingNetworkUnits: no server units list found");
      }
   }

   public static ArrayList a(boolean var0) {
      ArrayList var1 = new ArrayList();
      synchronized (com.corrodinggames.rts.game.units.custom.l.c) {
         for (l var4 : com.corrodinggames.rts.game.units.custom.l.c) {
            if (var4.J == null || var4.J.m() && var0) {
               var1.add(var4);
            }
         }

         return var1;
      }
   }

   public static com.corrodinggames.rts.gameFramework.utility.ab a(String var0) {
      synchronized (n) {
         com.corrodinggames.rts.gameFramework.utility.ab var2 = (com.corrodinggames.rts.gameFramework.utility.ab)n.get(var0);
         if (var2 != null) {
            return var2;
         }

         com.corrodinggames.rts.gameFramework.utility.j var3 = b(var0);
         if (var3 == null) {
            return null;
         }

         BufferedInputStream var4 = new BufferedInputStream(var3);

         com.corrodinggames.rts.gameFramework.utility.ab var5;
         try {
            var5 = new com.corrodinggames.rts.gameFramework.utility.ab(var4, var0);
            var5.a();
            var5.f = var3.d();
         } catch (IOException var8) {
            var8.printStackTrace();
            throw new bo("Load of '" + var0 + "' failed: " + var8.getMessage());
         }

         n.put(var0, var5);
         return var5;
      }
   }

   public static void a(l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, String var2, String var3, boolean var4) {
      com.corrodinggames.rts.gameFramework.utility.ab var5 = a(var2);
      if (var5 == null) {
         if (!var4) {
            throw new bo("[" + var3 + "] Could not find conf target:" + var2);
         }
      } else {
         var0.o(var5.f);
         var1.a(var5);
         a(var0, var1, var5, var2, 1);
      }
   }

   public static void a(
      l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3, int var4
   ) {
      if (var4 > 10) {
         throw new bo("copyFrom can only be 10 levels deep, maybe you have a loop?");
      }

      String var5 = var2.b("core", "copyFrom", (String)null);
      if (var5 != null) {
         String[] var6 = var5.split(",");
         Collections.reverse(Arrays.asList(var6));

         for (String var10 : var6) {
            var10 = var10.trim();
            if (!var10.equals("")) {
               if (var10.contains("..")) {
                  throw new bo("'..' not supported in copyFrom");
               }

               String var11;
               if (var10.startsWith("ROOT:")) {
                  var10 = var10.substring("ROOT:".length());
                  String var12;
                  if (var0.J == null) {
                     var12 = "units/common.ini";
                  } else {
                     var12 = var0.J.q + "/common.ini";
                  }

                  var11 = a(com.corrodinggames.rts.gameFramework.f.h(var12), var10);
               } else if (var10.startsWith("CORE:")) {
                  var10 = var10.substring("CORE:".length());
                  String var17 = "units/common.ini";
                  var11 = a(com.corrodinggames.rts.gameFramework.f.h(var17), var10);
               } else {
                  var11 = a(com.corrodinggames.rts.gameFramework.f.h(var3), var10);
               }

               com.corrodinggames.rts.gameFramework.utility.ab var18 = a(var11);
               if (var18 == null) {
                  String var13 = "Could not find copyFrom target:" + var11;
                  if (var4 != 0) {
                     var13 = var13 + " (while loading: " + var3 + ")";
                  }

                  throw new bo(var13);
               }

               var0.o(var18.f);
               var1.a(var18);
               a(var0, var1, var18, var11, var4 + 1);
            }
         }
      }
   }

   public static void a(l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, String var2, String var3, int var4) {
      if (var4 > 10) {
         throw new bo("@copyFromSection can only be 10 levels deep, maybe you have a loop?");
      }

      String var5 = var1.b(var3, "@copyFromSection", (String)null);
      if (var5 != null && !var5.equals("")) {
         String[] var6 = var5.split(",");
         Collections.reverse(Arrays.asList(var6));

         for (String var10 : var6) {
            var10 = var10.trim();
            if (!var10.equals("")) {
               com.corrodinggames.rts.gameFramework.utility.m var11 = var1.k(var10, "");
               if (var11.size() == 0) {
                  throw new bo("[" + var3 + "]@copyFromSection: Could not find keys in target section: " + var10);
               }

               for (String var13 : var11) {
                  String var14 = var1.b(var10, var13);
                  if (var14 != null) {
                     var1.d(var2, var13, var14);
                  }
               }

               a(var0, var1, var2, var10, var4 + 1);
            }
         }
      }
   }

   public static bb a(com.corrodinggames.rts.gameFramework.utility.ab var0, String var1, String var2, String var3) {
      return var0.a(var1, var2, var3, false);
   }

   public static aj a(l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, String var2, String var3, String var4) {
      return var1.a(var0, var2, var3, var4);
   }

   public static l a(l var0) {
      String var1 = var0.D;
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      l var3 = null;
      String var4 = null;
      if (var0.J != null) {
         var4 = var0.J.R;
      }

      synchronized (n) {
         n.clear();
      }

      s = null;

      try {
         var3 = a(var1, var0.J, var0.K, var0.L);
      } catch (RuntimeException var10) {
         var10.printStackTrace();
         if (s == null) {
            String var6 = "Error loading unit:" + a(var0.J, var1, true) + "\n" + var10.getMessage();
            var2.a(var6, 1);
         }
      }

      if (var3 == null && var0.J != null) {
         var0.J.R = var4;
      }

      if (var3 != null) {
         synchronized (com.corrodinggames.rts.game.units.custom.l.c) {
            com.corrodinggames.rts.game.units.custom.l.c.remove(var0);
         }

         a(var0, var3, true);
         if (com.corrodinggames.rts.game.units.custom.l.d.remove(var0)) {
            com.corrodinggames.rts.game.units.custom.l.d.add(var3);
            if (var0.H != var3.H) {
               d++;
            }
         } else {
            com.corrodinggames.rts.gameFramework.l.e("Changed unit was not enabled (original not found in customUnitTypes)");
         }

         com.corrodinggames.rts.game.n.P();
         com.corrodinggames.rts.gameFramework.f.g.K();
      }

      return var3;
   }

   public static void a(com.corrodinggames.rts.game.units.as var0, l var1, boolean var2) {
      for (com.corrodinggames.rts.game.units.am var4 : com.corrodinggames.rts.game.units.am.bF()) {
         if (var4 instanceof j) {
            j var5 = (j)var4;
            if (var5.x == var0) {
               com.corrodinggames.rts.game.n.b(var5);
               var5.a(var1, false, var2);
               var5.S();
               if (var5.dg() != null) {
                  var5.dg().a(var1);
               }

               com.corrodinggames.rts.game.n.c(var5);
            }

            if (var5.z == var0) {
               var5.z = var1;
            }
         }
      }
   }

   public static String a(ArrayList var0) {
      HashMap var1 = new HashMap();

      for (l var3 : var0) {
         com.corrodinggames.rts.gameFramework.i.b var4 = var3.J;
         if (var4 != null) {
            Integer var5 = (Integer)var1.get(var4);
            if (var5 == null) {
               var5 = 1;
            } else {
               var5 = var5 + 1;
            }

            var1.put(var4, var5);
         }
      }

      String var6 = "";

      for (com.corrodinggames.rts.gameFramework.i.b var8 : var1.keySet()) {
         Integer var10 = (Integer)var1.get(var8);
         var6 = var6 + var8.a() + "(unitCount: " + var10 + (var8.m() ? "" : "[disabled]") + "), ";
      }

      return var6;
   }

   public static String b(boolean var0) {
      ArrayList var1 = a(var0);
      com.corrodinggames.rts.game.units.custom.l.e = null;
      com.corrodinggames.rts.game.units.custom.l.d = var1;
      s = null;
      com.corrodinggames.rts.gameFramework.l.e("enableAll: " + a(com.corrodinggames.rts.game.units.custom.l.d));
      e();
      return s;
   }

   public static boolean c(boolean var0) {
      ArrayList var1 = com.corrodinggames.rts.game.units.custom.l.d;
      ArrayList var2;
      if (var0) {
         var2 = a(true);
      } else {
         var2 = com.corrodinggames.rts.game.units.custom.l.d;
      }

      boolean var3 = true;
      s = null;
      com.corrodinggames.rts.game.units.custom.l.d = var2;
      g();
      if (s != null) {
         var3 = false;
      }

      com.corrodinggames.rts.game.units.custom.l.d = var1;
      g();
      return var3;
   }

   public static void e() {
      synchronized (o) {
         n();
      }
   }

   private static void n() {
      l var0 = null;
      ArrayList var1 = new ArrayList();
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      if (var2.as()) {
         for (com.corrodinggames.rts.game.units.ar var6 : com.corrodinggames.rts.game.units.ar.values()) {
            var1.add(var6);
         }
      }

      for (l var9 : com.corrodinggames.rts.game.units.custom.l.d) {
         var1.add(var9);
         if (var9.M.equals("missing") && var9.J == null) {
            var0 = var9;
         }
      }

      com.corrodinggames.rts.game.units.ar.ae = var1;
      com.corrodinggames.rts.game.units.am.bL();
      g();
      f();
      com.corrodinggames.rts.game.units.custom.e.a.e();
      if (var0 == null) {
         com.corrodinggames.rts.gameFramework.l.e("missingPlaceHolder is not an active unit, searching for new target");

         for (l var10 : com.corrodinggames.rts.game.units.custom.l.d) {
            if (var10.M.equals("missing")) {
               com.corrodinggames.rts.gameFramework.l.e("Found a missing placeholder");
               var0 = var10;
            }
         }
      }

      com.corrodinggames.rts.game.units.custom.l.b = var0;
   }

   public static void f() {
      float var0 = 50.0F;
      float var1 = 50.0F;

      for (l var3 : com.corrodinggames.rts.game.units.custom.l.d) {
         float var4 = var3.cW;
         if (var4 > 250.0F) {
            var4 = 250.0F;
         }

         if (var0 < var4) {
            var0 = var4;
         }

         if (var3.aH && var1 < var4) {
            var1 = var4;
         }
      }

      p = var0;
      q = var1;
   }

   public static com.corrodinggames.rts.gameFramework.utility.j b(String var0) {
      String var1 = "" + var0;
      return com.corrodinggames.rts.gameFramework.e.a.k(var1);
   }

   public static void b(ArrayList var0) {
      Collections.sort(var0);
   }

   public static void a(com.corrodinggames.rts.game.units.as var0) {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();

      try {
         var0.h();
         if (var0 instanceof l) {
            l var2 = (l)var0;
            if (var2.fI != null) {
               com.corrodinggames.rts.game.units.as var3 = com.corrodinggames.rts.game.units.custom.l.s(var2.fI);
               if (var3 == null) {
                  throw new bo("Could not find [ai]upgradedFrom target:" + var2.fI);
               }

               var2.b(var3);
            }

            for (v var4 : var2.p) {
               var4.a();
            }

            if (var2.eH) {
               com.corrodinggames.rts.game.units.custom.l.g.add(var2);
            }
         }

         for (l var21 : com.corrodinggames.rts.game.units.custom.l.d) {
            if (var0 instanceof l) {
               l var26 = (l)var0;
               if (var21.fI != null && var21.fI.equalsIgnoreCase(var26.i())) {
                  var26.b(var21);
               }
            }

            for (p var5 : var21.gg) {
               if (var5.a.equalsIgnoreCase(var0.i())) {
                  var5.e = true;
                  int var6 = var21.cl;
                  boolean var7 = false;

                  for (int var8 = var6; var8 <= 3; var8++) {
                     ArrayList var9 = var0.a(var8);
                     com.corrodinggames.rts.game.units.a.s var10;
                     if (!var21.aH && !var5.c) {
                        var10 = new com.corrodinggames.rts.game.units.a.l(var21);
                     } else {
                        var10 = new com.corrodinggames.rts.game.units.a.v(var21);
                     }

                     if (var5.b != -999.0F) {
                        var10.g = var5.b;
                     }

                     if (var5.f != null) {
                        boolean var11 = false;
                        if (!(var0 instanceof l)) {
                           com.corrodinggames.rts.game.units.am var12 = com.corrodinggames.rts.game.units.am.a(var0);
                           if (!(var12 instanceof com.corrodinggames.rts.game.units.y)) {
                              var11 = true;
                           }
                        }

                        if (!var11) {
                           var10.h = com.corrodinggames.rts.game.units.custom.a.c.a(var5);
                        } else if (!var7) {
                           var7 = true;
                           var21.r("builtFrom isLocked currently cannot be used when targeting old-style unit:" + var0.i());
                        }
                     }

                     boolean var54 = false;

                     for (com.corrodinggames.rts.game.units.a.s var13 : var9) {
                        if (var10.equals(var13)) {
                           var54 = true;
                        }
                     }

                     if (!var54) {
                        var9.add(var10);
                     }

                     b(var9);
                  }
               }
            }
         }

         if (var0 instanceof l) {
            l var17 = (l)var0;

            for (com.corrodinggames.rts.game.units.custom.a.d var28 : var17.gh) {
               if (var28.k != null && var28.k.equalsIgnoreCase("setRally")) {
                  for (int var35 = 1; var35 <= 3; var35++) {
                     ArrayList var41 = var0.a(var35);
                     com.corrodinggames.rts.game.units.a.o var47 = new com.corrodinggames.rts.game.units.a.o();
                     if (var28.p != -999.0F) {
                        var47.g = var28.p;
                     }

                     var41.add(var47);
                     var17.dc = true;
                     b(var41);
                  }
               } else if (var28.k != null && var28.k.equalsIgnoreCase("reclaim")) {
                  for (int var34 = 1; var34 <= 3; var34++) {
                     ArrayList var40 = var0.a(var34);
                     com.corrodinggames.rts.game.units.a.m var46 = new com.corrodinggames.rts.game.units.a.m(true);
                     if (var28.p != -999.0F) {
                        var46.g = var28.p;
                     }

                     var40.add(var46);
                     b(var40);
                  }
               } else if (var28.k != null && var28.k.equalsIgnoreCase("repair")) {
                  for (int var33 = 1; var33 <= 3; var33++) {
                     ArrayList var39 = var0.a(var33);
                     com.corrodinggames.rts.game.units.a.n var45 = new com.corrodinggames.rts.game.units.a.n();
                     if (var28.p != -999.0F) {
                        var45.g = var28.p;
                     }

                     var39.add(var45);
                     b(var39);
                  }
               } else {
                  com.corrodinggames.rts.game.units.as var32 = null;
                  if (var28.k != null) {
                     var32 = com.corrodinggames.rts.game.units.ar.a(var28.k);
                     if (var32 == null) {
                        throw new bo("Could not find canBuild target:" + var28.k);
                     }
                  } else if (var28.aM != com.corrodinggames.rts.game.units.custom.a.f.b) {
                     throw new bo("'Target' required for action:" + var28.a());
                  }

                  byte var38 = 1;

                  for (int var44 = var38; var44 <= 3; var44++) {
                     ArrayList var49 = var0.a(var44);
                     com.corrodinggames.rts.game.units.a.s var51;
                     if (var28.aM == com.corrodinggames.rts.game.units.custom.a.f.a) {
                        if (!var32.j() && !var28.aK) {
                           var51 = new com.corrodinggames.rts.game.units.a.l(var32);
                           var51.h = com.corrodinggames.rts.game.units.custom.a.c.a(var28);
                        } else {
                           var51 = new com.corrodinggames.rts.game.units.a.v(var32, var28.aJ, null);
                           var51.h = com.corrodinggames.rts.game.units.custom.a.c.a(var28);
                        }
                     } else {
                        if (var28.aM != com.corrodinggames.rts.game.units.custom.a.f.b) {
                           throw new bo("Could not find actionType:" + var28.aM);
                        }

                        var51 = new com.corrodinggames.rts.game.units.custom.a.g(var28, com.corrodinggames.rts.game.units.custom.l.a(var32));
                     }

                     if (var28.p != -999.0F) {
                        var51.g = var28.p;
                     }

                     boolean var53 = false;

                     for (com.corrodinggames.rts.game.units.a.s var57 : var49) {
                        if (var51.equals(var57)) {
                           var53 = true;
                        }
                     }

                     if (!var53) {
                        var49.add(var51);
                     }

                     b(var49);
                  }
               }
            }
         }

         if (var0 instanceof l) {
            l var18 = (l)var0;
            var18.fu = false;

            for (int var23 = 1; var23 <= 3; var23++) {
               for (com.corrodinggames.rts.game.units.a.s var42 : var0.a(var23)) {
                  if (!(var42 instanceof com.corrodinggames.rts.game.units.custom.a.g) && var42.i() != null) {
                     var18.fu = true;
                  }
               }
            }

            for (v var30 : var18.p) {
               var30.b();
            }
         }

         boolean var19 = var1.O() && var1.bX.ay.k;

         for (int var25 = 1; var25 <= 3; var25++) {
            for (com.corrodinggames.rts.game.units.a.s var43 : var0.a(var25)) {
               if (var43.h instanceof com.corrodinggames.rts.game.units.custom.a.b) {
                  com.corrodinggames.rts.gameFramework.l.a("=== ChainedActionConfig already on: " + var0.i() + " action:" + var43.b());
                  var43.h = ((com.corrodinggames.rts.game.units.custom.a.b)var43.h).b;
               }

               if (var19) {
                  com.corrodinggames.rts.game.units.custom.d.b var48 = var43.B();
                  com.corrodinggames.rts.game.units.custom.d.b var50 = var43.r_();
                  if (!var48.c() && var50 == null) {
                     com.corrodinggames.rts.game.units.custom.a.b var52 = new com.corrodinggames.rts.game.units.custom.a.b(var43.h);
                     var43.h = var52;
                     var52.c = com.corrodinggames.rts.game.units.custom.d.b.a;
                     var52.d = var48;
                  }
               }
            }
         }
      } catch (bo var14) {
         a(var0.i(), var14, var0);
      } catch (RuntimeException var15) {
         a(var0.i(), var15, var0);
      }
   }

   public static void g() {
      synchronized (o) {
         o();
      }
   }

   private static void o() {
      com.corrodinggames.rts.game.units.custom.l.g.clear();
      com.corrodinggames.rts.game.units.custom.l.f.clear();

      for (l var1 : com.corrodinggames.rts.game.units.custom.l.d) {
         if (var1.J != null) {
            String var2 = var1.J.R;
            if (var2 != null) {
               com.corrodinggames.rts.gameFramework.l.b(var1.i() + "(mod:" + var1.t() + "): Getting setup while mod has error: " + var2);
            }
         }

         for (p var3 : var1.gg) {
            var3.e = false;
         }

         var1.fL.clear();
      }

      for (l var16 : com.corrodinggames.rts.game.units.custom.l.d) {
         try {
            if (var16.Q != null) {
               String[] var22 = var16.Q.split(",");

               for (String var6 : var22) {
                  var6 = var6.trim();
                  boolean var7 = false;
                  com.corrodinggames.rts.game.units.as var8 = com.corrodinggames.rts.game.units.custom.l.a(var6, var7);
                  if (var8 == null) {
                     throw new bo("Could not find overrideAndReplace target:" + var6);
                  }

                  if (var8 instanceof l) {
                     com.corrodinggames.rts.gameFramework.l.e("Replacing:" + var8.i() + " with " + var16.i());
                  }

                  com.corrodinggames.rts.game.units.custom.l.f.put(var8, var16);
               }
            }
         } catch (bo var10) {
            a(var16.i(), var10, var16);
         }
      }

      for (com.corrodinggames.rts.game.units.ar var27 : com.corrodinggames.rts.game.units.ar.values()) {
         a(var27);
      }

      for (l var18 : com.corrodinggames.rts.game.units.custom.l.d) {
         a((com.corrodinggames.rts.game.units.as)var18);
      }

      for (l var19 : com.corrodinggames.rts.game.units.custom.l.d) {
         for (p var28 : var19.gg) {
            if (!var28.e) {
               String var30 = var28.d + " failed to find target:" + var28.a;
               var19.q(var30);
               if (var19.R >= 1) {
                  com.corrodinggames.rts.gameFramework.l.e("Converting warning to error (meta.strictLevel=" + var19.R + ")");
                  var19.p(var30);
               }
            }
         }

         if (var19.gp != null && var19.gp.size() > 0) {
            for (u var29 : var19.gp) {
               try {
                  var29.b(var19);
               } catch (bo var9) {
                  a(var19.i(), var9, var19);
               }
            }
         }
      }

      for (l var20 : com.corrodinggames.rts.game.units.custom.l.d) {
         var20.r();
      }

      Collections.sort(com.corrodinggames.rts.game.units.custom.l.g, new q());
   }

   public static l a(String var0, com.corrodinggames.rts.gameFramework.i.b var1, String var2, String var3) {
      try {
         long var4 = br.a();
         com.corrodinggames.rts.gameFramework.utility.j var6 = b(var0);
         if (var6 == null) {
            throw new RuntimeException("Failed to open unit config file:" + var0);
         }

         BufferedInputStream var7 = new BufferedInputStream(var6);
         a(var4, ah.g);
         b++;
         if (var1 != null) {
            c++;
         }

         com.corrodinggames.rts.gameFramework.l var8 = com.corrodinggames.rts.gameFramework.l.B();
         String var9 = "core units";
         if (var1 != null) {
            var9 = var1.a();
         }

         var8.h("Loading units - " + b + " (" + var9 + ")");
         l var10 = a(var0, var7, var6.c(), var1, var6, var2, var3);
         long var11 = br.a();

         try {
            var7.close();
            var6.close();
         } catch (IOException var14) {
            var14.printStackTrace();
         }

         a(var11, ah.h);
         return var10;
      } catch (RuntimeException var15) {
         a(var0, var15, var1);
         return null;
      }
   }

   public static void h() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      ArrayList var1 = var0.bZ.k();
      j = 0;
      i = 0;
      l = 0;
      k = false;
      long var2 = br.a();

      for (com.corrodinggames.rts.gameFramework.m.e var5 : g.values()) {
         var5.v = false;
         if (var5.a != null) {
            for (com.corrodinggames.rts.gameFramework.m.e var9 : var5.a) {
               var9.v = false;
            }
         }

         if (var5.b != null) {
            for (com.corrodinggames.rts.gameFramework.m.e var36 : var5.b) {
               var36.v = false;
            }
         }

         if (var5.c != null) {
            for (com.corrodinggames.rts.gameFramework.m.e var37 : var5.c) {
               var37.v = false;
            }
         }
      }

      for (com.corrodinggames.rts.gameFramework.a.i var18 : h.values()) {
         var18.g = false;
      }

      byte[] var16 = null;
      byte[][] var19 = (byte[][])null;
      ByteBuffer[] var23 = null;

      try {
         var16 = new byte[8000000];
         var16[0] = var0.dZ;
         var0.ea = var16[1];
         var19 = new byte[][]{new byte[3000000], new byte[3000000]};
         var19[0][0] = var0.dZ;
         var19[1][0] = var0.dZ;
         if (!com.corrodinggames.rts.gameFramework.l.at()) {
            var23 = new ByteBuffer[]{
               ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000)
            };
         }
      } catch (OutOfMemoryError var14) {
         System.gc();
         com.corrodinggames.rts.gameFramework.l.e("Failed to reserve memory pre-mod load");
      }

      synchronized (com.corrodinggames.rts.game.units.custom.l.c) {
         com.corrodinggames.rts.game.units.custom.l.c.clear();
      }

      com.corrodinggames.rts.game.units.custom.l.d.clear();
      com.corrodinggames.rts.game.units.custom.l.e = null;
      com.corrodinggames.rts.game.units.custom.l.f.clear();
      var0.bZ.n();
      b = 0;
      c = 0;
      synchronized (n) {
         n.clear();
      }

      a(com.corrodinggames.rts.gameFramework.e.a.p("units"), 1, false, null, com.corrodinggames.rts.gameFramework.e.a.p("units"), null);
      if (!com.corrodinggames.rts.gameFramework.l.aJ && !var0.ar) {
         String var29 = m();
         if (!com.corrodinggames.rts.gameFramework.e.a.f(var29)) {
            com.corrodinggames.rts.gameFramework.l.e("Modded Custom '" + var29 + "' directory not found");
         }

         for (com.corrodinggames.rts.gameFramework.i.b var38 : var1) {
            if (!var38.y && var38.q != null) {
               String var10 = var38.j();
               if (var38.m) {
                  var10 = com.corrodinggames.rts.gameFramework.e.a.p(var10);
               }

               if (var38.f) {
                  com.corrodinggames.rts.gameFramework.l.e("Disabled mod at:" + var10 + " (name:" + var38.a() + ")");
               } else {
                  com.corrodinggames.rts.gameFramework.l.e("Loading mod at:" + var10 + " (name:" + var38.a() + ")");
               }

               a(var10, 2, true, var38, var10, null);
            }
         }

         for (com.corrodinggames.rts.gameFramework.i.b var39 : var1) {
            if (var39.y && var39.q != null) {
               String var40 = var39.i();
               if (var39.f) {
                  com.corrodinggames.rts.gameFramework.l.e("Disabled workshop mod at:" + var40 + " (name:" + var39.a() + ")");
               } else {
                  com.corrodinggames.rts.gameFramework.l.e("Loading workshop mod at:" + var40 + " (name:" + var39.a() + ")");
               }

               a(var40, 2, true, var39, var40, null);
            }
         }
      }

      a();
      b(true);
      com.corrodinggames.rts.gameFramework.l.e("Done loading custom units. image cacheHits:" + j + " image cacheMisses:" + i + " (in: " + br.a(var2) + "ms)");
      com.corrodinggames.rts.gameFramework.l.e("========= Mods data loaded ===========");
      com.corrodinggames.rts.gameFramework.l.e("Number of mods:" + var1.size());

      for (com.corrodinggames.rts.gameFramework.i.b var35 : var1) {
         var35.t();
      }

      com.corrodinggames.rts.gameFramework.l.e("================================");
      if (var23 != null) {
         var23[0] = null;
         var23[1] = null;
         var23[2] = null;
         var23[3] = null;
         var23 = null;
      }

      if (var19 != null) {
         var19[0] = null;
         var19[1] = null;
         var19 = (byte[][])null;
      }

      if (var16 != null) {
         var16[1] = var0.dZ;
         var0.ea = var16[1];
         var16 = null;
         System.gc();
         System.gc();
      }
   }

   public static void a(String var0, int var1, boolean var2, com.corrodinggames.rts.gameFramework.i.b var3, String var4, String var5) {
      boolean var6 = var2 && var1 == 1;
      com.corrodinggames.rts.gameFramework.l var7 = com.corrodinggames.rts.gameFramework.l.B();
      if (var3 != null) {
         if (var3.f && !var7.bQ.loadDisabledModData) {
            var3.C = true;
            return;
         }

         var3.C = false;
      }

      if (var3 != null && var3.f) {
         com.corrodinggames.rts.gameFramework.l.e("Note: Loading disabled mod: " + var0);
      }

      com.corrodinggames.rts.gameFramework.e.a.c();
      String[] var8 = com.corrodinggames.rts.gameFramework.e.a.h(var0);
      if (var8 == null) {
         String var22 = com.corrodinggames.rts.gameFramework.e.a.c();
         com.corrodinggames.rts.gameFramework.l.b("readAllCustomUnitConfigs: ERROR");
         com.corrodinggames.rts.gameFramework.l.b("readAllCustomUnitConfigs: Failed to load:" + var0);
         if (var3 != null) {
            if (!var3.D) {
               if (var22 == null) {
                  var3.R = "Failed to list directory, check file permissions";
               } else {
                  var3.R = "Failed to list directory: " + var22;
               }
            } else {
               var3.S = "Failed to list subdirectory: '" + var0 + "' check file permissions";
               if (var22 != null) {
                  var3.S = var3.S + ": " + var22;
               }
            }
         }
      } else {
         if (var3 != null) {
            var3.D = true;
         }

         if (!var6) {
            for (String var12 : var8) {
               if (var12.equalsIgnoreCase("all-units.template")) {
                  var5 = var0;
               }
            }
         }

         for (String var25 : var8) {
            if (!var25.equals("custom_units_here.txt") && !var25.equals("mods_here_will_be_enabled_by_default.txt") && !var25.equals("__MACOSX")) {
               boolean var13 = false;
               com.corrodinggames.rts.gameFramework.i.b var14 = var3;
               if (var2 && var1 == 1 && var14 == null) {
                  var14 = var7.bZ.e(var25);
                  if (var14 == null) {
                     com.corrodinggames.rts.gameFramework.l.b("readAllCustomUnitConfigs: Could not find linked mod:" + var25);
                     var14 = var7.bZ.c;
                  }

                  var13 = true;
               }

               if (var25.toLowerCase(Locale.ENGLISH).endsWith(".ini") && !var6) {
                  String var27 = var0 + "/" + var25;
                  if (r != var14 && var14 != null) {
                     r = var14;
                     a();
                     com.corrodinggames.rts.gameFramework.l.e("Loading units from mod: " + var14.c);
                  }

                  if (var25.equalsIgnoreCase("desktop.ini")) {
                     com.corrodinggames.rts.gameFramework.l.e("Skipping possible system file: " + var27);
                  } else {
                     long var28 = br.a();
                     a(var27, var14, var4, var5);
                     a(var28, ah.f);
                  }
               } else if (var25.toLowerCase(Locale.ENGLISH).endsWith(".tmx")) {
                  String var15 = var0 + "/" + var25;
                  com.corrodinggames.rts.gameFramework.l.e("Found map: " + var15);
                  if (var14 != null && var14.B) {
                     var7.bZ.a(var15, var14);
                  } else {
                     com.corrodinggames.rts.gameFramework.l.e("Skipping map due to mod settings");
                  }
               } else {
                  String var26 = var0 + "/" + var25;
                  if (var1 < 10) {
                     if (com.corrodinggames.rts.gameFramework.e.a.f(var26)) {
                        String var16 = var4;
                        if (var16 == null) {
                           var16 = var26;
                        }

                        long var17 = -1L;
                        if (var13) {
                           var17 = br.a();
                           com.corrodinggames.rts.gameFramework.l.e("============");
                           com.corrodinggames.rts.gameFramework.l.e(">>> Mod '" + var14.c() + "'" + (var14.m() ? "" : " (disabled)"));
                        }

                        a(var26, var1 + 1, var2, var14, var16, var5);
                        if (var13 && var14 != null && var14.m()) {
                           double var19 = br.a(var17);
                           com.corrodinggames.rts.gameFramework.l.e("Mod '" + var14.c() + "' load took:" + br.a(var19));
                        }
                     }
                  } else {
                     com.corrodinggames.rts.gameFramework.l.e("Too many levels:" + var26);
                  }
               }
            }
         }
      }
   }

   public static l a(
      String var0,
      InputStream var1,
      long var2,
      com.corrodinggames.rts.gameFramework.i.b var4,
      com.corrodinggames.rts.gameFramework.utility.j var5,
      String var6,
      String var7
   ) {
      com.corrodinggames.rts.gameFramework.l var8 = com.corrodinggames.rts.gameFramework.l.B();

      try {
         if (a) {
            String var9 = "CORE";
            if (var4 != null) {
               var9 = var4.j();
            }

            com.corrodinggames.rts.gameFramework.l.e("Loading unit config: " + var0 + " [" + var9 + "]");
         }

         var8.bO.e();
         long var94 = br.a();

         com.corrodinggames.rts.gameFramework.utility.ab var11;
         try {
            var11 = new com.corrodinggames.rts.gameFramework.utility.ab(var1, var0);
         } catch (IOException var90) {
            throw new RuntimeException(var90);
         }

         a(var94, ah.e);
         String var12 = "core";
         String var13 = "graphics";
         String var14 = "attack";
         String var15 = "movement";
         String var16 = "ai";
         l var17 = new l();
         if (var11.a(var12, "dont_load", false)) {
            return null;
         }

         var17.D = var0;
         var17.E = var5.d();
         var17.F = var17.D;
         var17.J = var4;
         var17.K = var6;
         var17.L = var7;
         e = var4;
         f = false;
         if (var17.J != null) {
         }

         long var18 = br.a();
         a(var17, var11, var11, var0, 0);
         if (var17.L != null) {
            a(var17, var11, var17.L + "/" + "all-units.template", "AUTO units.template", true);
         }

         var11.a("core", "copyFrom");
         var17.R = var11.b(var12, "strictLevel", 0);
         if (var17.R < 0) {
            throw new bo("[core]strictLevel cannot be < 0");
         }

         if (var17.R > 1) {
            throw new bo("[core]strictLevel cannot yet be > 1");
         }

         var17.gs = var11.a(var12, "logIfCreditResourceUsed", false);
         var11.a(var12, "dont_load");
         String var20 = var11.b(var12, "class", "CustomUnitMetadata");

         for (String var23 : var11.c("@copyFrom_skipThisSection")) {
            var11.a(var23, "@copyFrom_skipThisSection");
         }

         for (String var24 : var11.c("@copyFromSection")) {
            a(var17, var11, var24, var24, 0);
         }

         com.corrodinggames.rts.game.units.custom.f.a.a(var17, var11);
         String var97 = var11.b(var12, "overrideResourceLoadPath", (String)null);
         if (var97 != null) {
            var17.F = a(var17, var0, var97);
         }

         a(var18, ah.i);
         var17.M = var11.e(var12, "name");
         var17.H = var11.c();
         if (var17.M.equals("self")) {
            throw new bo("Unit name: " + var17.M + " is reserved");
         }

         if (var17.M.startsWith("self.")) {
            throw new bo("Unit name cannot start with self.");
         }

         String var98 = var11.b(var12, "altNames", (String)null);
         if (var98 != null && !var98.equalsIgnoreCase("NONE")) {
            for (String var28 : var98.split(",")) {
               var28 = var28.trim();
               var17.N.add(var28);
            }
         }

         var17.O = com.corrodinggames.rts.game.units.custom.g.a(var11.b(var12, "tags", (String)null));
         if (var17.R >= 1 && var17.O != null) {
            for (g var108 : var17.O.a) {
               if (var108.a.contains(" ")) {
                  throw new bo("(strictLevel 1) [core]tags: space in tag: '" + var108.a + "'");
               }
            }
         }

         var17.Q = var11.b(var12, "overrideAndReplace", (String)null);
         if (var17.Q != null && var17.Q.equalsIgnoreCase("NONE")) {
            var17.Q = null;
         }

         String var100 = var11.b(var12, "defineUnitMemory", (String)null);
         if (var100 != null) {
            var17.r.addDefineValue(var17, var12, "defineUnitMemory", var100);
            if (var17.r.hasArrays()) {
               var17.a("1.15p11", 115011, var12, "Memory arrays (in defineUnitMemory)");
            }
         }

         for (String var105 : var11.k(var12, "@memory ")) {
            String var109 = var105.substring("@memory ".length()).trim();
            String var29 = var11.b(var12, var105, (String)null);
            if (var29 != null) {
               if (var29.contains(",")) {
                  throw new bo("[" + var12 + "]" + var105 + ": Only a single variable can be defined per @memory");
               }

               var17.r.addSingleDefine(var17, var109, var29, var12, var105);
               if (var17.r.hasArrays()) {
                  var17.a("1.15p11", 115011, var12, "Memory arrays (in " + var105 + ")");
               }
            }
         }

         var17.T = (ad)var11.a(var12, "onNewMapSpawn", null, ad.class);
         var17.aG = var11.a(var12, "globalScale", 1.0F);
         var17.o(var17.E);
         if (var17.M.equals("missing")) {
            if (var4 == null) {
               com.corrodinggames.rts.gameFramework.l.e("Setting missingPlaceHolder");
               com.corrodinggames.rts.game.units.custom.l.b = var17;
            } else {
               com.corrodinggames.rts.gameFramework.l.e("Not setting missingPlaceHolder, as we are in a mod");
            }
         }

         var17.aE = var11.b(var12, "displayLocaleKey", (String)null);
         var17.aC = a(var11, var12, "displayText", null);
         var17.aD = a(var11, var12, "displayDescription", null);
         var17.eD = var11.a(var12, "isBio", false);
         var17.eE = var11.a(var12, "isBug", false);
         var17.eH = var11.a(var12, "isPickableStartingUnit", false);
         var17.eI = var11.a(var12, "startFallingWhenStartingUnit", false);
         var17.cy = var11.a(var12, "stayNeutral", false);
         var17.cz = var11.a(var12, "createNeutral", false);
         var17.cA = var11.a(var12, "allowCaptureWhenNeutralByAI", false);
         if (var11.a(var12, "createOnNeutralTeam", false)) {
            var17.cz = true;
         }

         var17.cB = var11.a(var12, "whileNeutralTransportAnyTeam", false);
         var17.cC = var11.a(var12, "whileNeutralConvertToTransportedTeam", false);
         var17.cD = var11.a(var12, "convertToNeutralIfNotTransporting", false);
         if (var17.cD) {
            var17.cy = true;
         }

         var17.cE = var11.a(var12, "createOnAggressiveTeam", false);
         var17.aF = var11.a(var12, "showInEditor", true);
         var17.U = var11.b(var13, "total_frames", 1);
         if (var17.U < 1) {
            throw new bo("TOTAL_FRAMES cannot be: " + var17.U + " (must be 1 or more)");
         }

         var17.W = var11.b(var13, "frame_width", -1);
         var17.X = var11.b(var13, "frame_height", -1);
         var17.Y = var11.b(var13, "default_frame", 0);
         var17.ah = var11.b(var13, "image_offsetX", 0);
         var17.ai = var11.b(var13, "image_offsetY", 0);
         var17.aj = var11.a(var13, "image_offsetH", 0.0F);
         if (var17.ah != 0 || var17.ai != 0 || var17.aj != 0.0F) {
            var17.ak = true;
         }

         var17.ac = com.corrodinggames.rts.game.o.a;
         if (var11.a(var13, "teamColorsUseHue", false)) {
            var17.ac = com.corrodinggames.rts.game.o.b;
         }

         String var103 = var11.b(var13, "teamColoringMode", (String)null);
         if (var103 != null) {
            if (var11.a(var13, "teamColorsUseHue", (Boolean)null) != null) {
               throw new bo("Cannot use teamColoringMode and teamColorsUseHue at the same time");
            }

            if (var103.equalsIgnoreCase("pureGreen")) {
               var17.ac = com.corrodinggames.rts.game.o.a;
            } else if (var103.equalsIgnoreCase("hueAdd")) {
               var17.ac = com.corrodinggames.rts.game.o.b;
            } else if (var103.equalsIgnoreCase("hueShift")) {
               var17.ac = com.corrodinggames.rts.game.o.d;
            } else {
               if (!var103.equalsIgnoreCase("disabled")) {
                  throw new bo("Unknown teamColoringMode:" + var103);
               }

               var17.ac = com.corrodinggames.rts.game.o.e;
            }
         }

         var17.ab = var11.a(var13, "imageSmoothing", false);
         var17.aa = var11.a(var13, "imageSmoothingWhenZoomedIn", false);
         var17.Z = var11.a(var17, var13, "isVisible", (LogicBoolean)null);
         if (var17.Z == LogicBoolean.trueBoolean) {
            var17.Z = null;
         }

         var17.cL.m = var11.a(var13, "isVisibleToEnemies", true);
         String var106 = var11.e(var13, "image");
         var17.ad = var17.a(var17.F, var106, var17.ab, var13, "image");
         if (var17.ad == null) {
            throw new bo("Main unit image must be set on custom unit");
         }

         var17.ae = var11.a(var13, "image_floatingPointSize", false);
         var17.af = var17.ad.m() / var17.U;
         var17.ag = var17.ad.l();
         if (var17.af < 1) {
            var17.af = 1;
         }

         if (var17.W > 0) {
            var17.af = var17.W;
         }

         if (var17.X > 0) {
            var17.ag = var17.X;
            if (var17.ag < var17.ad.l()) {
               var17.V = var17.ad.m() / var17.af;
               if (var17.V < 1) {
                  var17.V = 1;
               }
            }
         }

         var17.al = var17.a(var11, var13, "image_back");
         var17.am = var11.a(var13, "image_back_always_use_full_image", false);
         var17.an = var17.a(var11, var13, "image_wreak");
         var17.ao = var17.a(var11, var13, "image_turret");
         var17.as = com.corrodinggames.rts.game.units.e.j.dN;
         String var110 = var11.b(var13, "image_shadow", "NONE");
         if (var110.equalsIgnoreCase("AUTO")) {
            String var111 = "[autoShadow:" + var17.af + "," + var17.ag + "]" + var17.ad.d + "-" + var17.ad.e;
            com.corrodinggames.rts.gameFramework.m.e var30 = c(var111);
            if (var30 != null) {
               var17.ap = var30;
            } else {
               var17.ap = com.corrodinggames.rts.game.units.am.a(var17.ad, var17.af, var17.ag);
               a(var17.ap);
               if (var17.ap != null) {
                  a(var111, var17.ap);
               }
            }
         } else if (var110.equalsIgnoreCase("AUTO_ANIMATED")) {
            String var112 = "[autoShadowAnimated:" + var17.af + "," + var17.ag + "]" + var17.ad.d + "-" + var17.ad.e;
            com.corrodinggames.rts.gameFramework.m.e var115 = c(var112);
            if (var115 != null) {
               var17.ap = var115;
            } else {
               var17.ap = com.corrodinggames.rts.game.units.am.a(var17.ad, var17.ad.m(), var17.ad.l());
               a(var17.ap);
               if (var17.ap != null) {
                  a(var112, var17.ap);
               }
            }

            var17.aq = true;
         } else {
            var17.ap = var17.a(var17.F, var110, var17.ab, var13, "image_shadow");
         }

         if (var11.a(var13, "image_shadow_frames", false)) {
            var17.aq = true;
         }

         var17.ar = var17.a(var17.ad, var17.ac);
         var17.s = var11.a(var13, "teamColorsOnTurret", false);
         if (var17.s && var17.ao != null) {
            var17.at = var17.a(var17.ao, var17.ac);
         }

         float var113 = var11.a(var13, "scaleImagesTo", -1.0F);
         if (var113 > 0.0F) {
            var113 *= var17.aG;
            var17.bH = var113 / var17.af;
         }

         float var116 = var11.a(var13, "imageScale", 1.0F);
         if (var116 != 1.0F) {
            var17.bH *= var116;
         }

         float var31 = var11.a(var13, "scaleTurretImagesTo", -1.0F);
         if (var31 > 0.0F) {
            var31 *= var17.aG;
            if (var17.ao == null) {
               throw new RuntimeException("scaleTurretImagesTo needs image_turret set");
            }

            var17.bI = var31 / var17.ao.p;
         }

         float var32 = var11.a(var13, "turretImageScale", 1.0F);
         if (var32 != 1.0F) {
            var17.bI *= var32;
         }

         var17.au = com.corrodinggames.rts.game.units.e.c.e;
         com.corrodinggames.rts.gameFramework.m.e var33 = var17.a(var11, var13, "image_shield");
         if (var33 != null) {
            var17.au = var33;
            var17.av = true;
         }

         var17.aw = var17.a(var11, var13, "icon_build", false);
         float var34 = var17.ad.m() * var17.bH;
         float var35 = var17.ad.l() * var17.bH;
         if (var34 / 2.0F > 90.0F || var35 / 2.0F > 90.0F) {
            var17.C = new Rect();
            var17.C.a = (int)(-var34 / 2.0F);
            var17.C.c = (int)(var34 / 2.0F);
            var17.C.b = (int)(-var35 / 2.0F);
            var17.C.d = (int)(var35 / 2.0F);
            var17.B = true;
         }

         for (String var121 : var11.m("resource_", "global_resource_")) {
            String var123;
            boolean var126;
            if (var121.startsWith("resource_")) {
               var123 = var121.substring("resource_".length());
               var126 = false;
            } else {
               var123 = var121.substring("global_resource_".length());
               var126 = true;
            }

            var123 = var123.trim();
            if (var123.contains(" ")) {
               throw new RuntimeException("[" + var121 + "] resource codename cannot contain a space");
            }

            if (var123.contains("=")
               || var123.contains("|")
               || var123.contains(":")
               || var123.contains(",")
               || var123.contains("(")
               || var123.contains(")")
               || var123.contains("<")
               || var123.contains(">")
               || var123.contains("$")) {
               throw new RuntimeException("[" + var121 + "] resource codename cannot contain the symbols: =|:,()<>$");
            }

            com.corrodinggames.rts.game.units.custom.e.d var129 = new com.corrodinggames.rts.game.units.custom.e.d(var126);
            var129.a(var17, var11, var121, var123);
            if (var17.k(var129.a) != null) {
               throw new RuntimeException("[" + var121 + "] resource with name:" + var129.a + " already exists in this file");
            }

            var17.j.add(var129);
         }

         for (com.corrodinggames.rts.game.units.custom.e.d var37 : var17.j) {
            var37.a(var17);
         }

         if (var8.p()) {
            com.corrodinggames.rts.game.units.custom.b.l.a(var17, var11);
            com.corrodinggames.rts.game.units.custom.b.j.a(var17, var11);
         }

         com.corrodinggames.rts.game.units.custom.b.m.a(var17, var11);
         var17.ca = var11.b(var12, "autoTriggerCooldownTime", 60.0F);
         if (var17.ca < 0.0F) {
            throw new RuntimeException("autoTriggerCooldownTime cannot be < 0");
         }

         if (var17.ca > 120.0F) {
            throw new RuntimeException("autoTriggerCooldownTime cannot be more than 2 seconds");
         }

         if (!var11.a(var12, "autoTriggerCooldownTime_allowDangerousHighCPU", false) && var17.ca < 5.0F) {
            throw new RuntimeException(
               "autoTriggerCooldownTime cannot be this low (without override). Note this cooldown is only applied after triggering an action not for the detection."
            );
         }

         var17.cb = (s)var11.a(var12, "autoTriggerCheckRate", com.corrodinggames.rts.game.units.custom.s.a, s.class);
         var17.cd = var11.a(var12, "autoTriggerCheckWhileNotBuilt", false);
         var17.cL.b = var11.g(var12, "mass");
         var17.ce = var11.a(var12, "availableInDemo", true);
         var17.cf = var11.a(var12, "isLocked", false);
         var17.cg = var11.a(var12, "isLockedIfGameModeNoNuke", false);
         var17.ch = com.corrodinggames.rts.game.units.custom.d.b.a(var17, var11, var12, "price", false);
         var17.ci = com.corrodinggames.rts.game.units.custom.d.b.a(var17, var11, var12, "reclaimPrice", null);
         var17.cj = com.corrodinggames.rts.game.units.custom.d.b.b(var17, var11, var12, "streamingCost", null);
         boolean var119 = var11.a(var12, "switchPriceWithStreamingCost", false);
         if (var119) {
            if (var17.cj != null) {
               throw new RuntimeException("[" + var12 + "]streamingCost and switchPriceWithStreamingCost=true cannot be used at the same time");
            }

            var17.cj = com.corrodinggames.rts.game.units.custom.d.b.b(var17, var11, var12, "price", null);
            var17.ch = com.corrodinggames.rts.game.units.custom.d.b.a;
         }

         var17.ck = var11.d(var12, "buildSpeed", 1.0F);
         var17.cl = var11.b(var12, "techLevel", 1);
         if (var17.cl > 3) {
            throw new RuntimeException("techLevel cannot be greater than max tech level of:3");
         }

         if (var17.cl < 1) {
            throw new RuntimeException("techLevel cannot be less than 1, it is:" + var17.cl);
         }

         var17.cm = var11.a(var12, "experimental", false);
         var17.cv = com.corrodinggames.rts.game.units.custom.d.b.a(var17, var11, var12, "borrowResourcesWhileAlive", true);
         var17.cw = com.corrodinggames.rts.game.units.custom.d.b.a(var17, var11, var12, "borrowResourcesWhileBuilt", true);
         var17.co = com.corrodinggames.rts.game.units.custom.d.b.a(var17, var11, var12, "generation_resources", true);
         int var120 = var11.b(var12, "generation_credits", 0);
         if (var120 != 0) {
            var17.co = com.corrodinggames.rts.game.units.custom.d.b.a(var17.co, com.corrodinggames.rts.game.units.custom.d.b.a(var120));
         }

         var17.cr = var11.b(var12, "generation_delay", 40);
         if (var17.cr == 0) {
            var17.cr = 1;
         }

         if (var17.cr < 0) {
            throw new RuntimeException("[" + var12 + "]generation_delay cannot be < 0");
         }

         var17.cs = 40.0F / var17.cr;
         if (!var17.co.c()) {
            var17.cp = new com.corrodinggames.rts.game.units.custom.e.f();
            var17.cp.a(var17.co);
            var17.cp.a(var17.cs);
            var17.cn = true;
         }

         if (!var17.cp.c()) {
            for (com.corrodinggames.rts.game.units.custom.e.e var39 : var17.cp.b) {
               if (!var39.a.c() && var39.a.d()) {
                  if (var17.cq == com.corrodinggames.rts.game.units.custom.e.f.a) {
                     var17.cq = new com.corrodinggames.rts.game.units.custom.e.f();
                  }

                  var17.cq.b(var39.a, var39.b);
               }
            }
         }

         var17.cx = var11.a(var17, var12, "generation_active", LogicBoolean.trueBoolean);
         var17.a(var17.co);
         var17.cF = var11.a(var12, "resourceRate", 0.0F);
         if (var119 && var17.cF != 0.0F) {
            throw new RuntimeException("To avoid mistakes [" + var12 + "]resourceRate cannot be used with switchPriceWithStreamingCost=true");
         }

         String var122 = var11.b(var12, "updateUnitMemory", (String)null);
         if (var122 != null) {
            var17.ct = VariableScope.createMemoryWriter(var122, var17, var12, "updateUnitMemory");
         }

         var17.cu = var11.b(var12, "updateUnitMemoryRate", 60.0F);
         var17.cG = var11.b(var12, "resourceMaxConcurrentReclaimingThis", Integer.MAX_VALUE);
         var17.cH = var11.a(var17, var12, "similarResourcesHaveTag", (h)null);
         var17.do = bl.a(var17, var11.b(var12, "soundOnAttackOrder", (String)null));
         var17.dp = bl.a(var17, var11.b(var12, "soundOnMoveOrder", (String)null));
         var17.dq = bl.a(var17, var11.b(var12, "soundOnNewSelection", (String)null));
         String var125 = var11.b(var13, "drawLayer", (String)null);
         if (var125 != null) {
            if (var125.equals("experimentals")) {
               var17.cI = 4;
            } else if (var125.equals("underwater")) {
               var17.cI = 1;
            } else if (var125.equals("bottom")) {
               var17.cI = 1;
            } else if (var125.equals("ground")) {
               var17.cI = 2;
            } else if (var125.equals("ground2")) {
               var17.cI = 3;
            } else if (var125.equals("air")) {
               var17.cI = 5;
            } else if (var125.equals("top")) {
               var17.cI = 10;
            } else {
               if (!var125.equals("wreaks")) {
                  throw new RuntimeException("unknown drawLayer:" + var125);
               }

               var17.cI = 0;
            }
         }

         var17.cJ = var11.a(var13, "shadowOffsetX", 0.0F);
         var17.cK = var11.a(var13, "shadowOffsetY", 0.0F);
         var17.dB = var11.a(var13, "rotate_with_direction", true);
         var17.dC = var11.a(var13, "lock_body_rotation_with_main_turret", false);
         var17.dD = var11.a(var13, "lock_shadow_rotation_with_main_turret", var17.dC);
         var17.dE = var11.a(var13, "lock_leg_rotation_with_main_turret", false);
         var17.dH = var11.a(var13, "whenBeingBuiltMakeTransparentTill", 1.0F);
         var17.dI = com.corrodinggames.rts.game.units.custom.m.a(var17, var11, var13, "animation_", false);

         for (String var41 : var11.e("effect_")) {
            String var42 = var41.substring("effect_".length());
            ay var43 = new ay(var42);
            var43.a(var17, var11, var41);
            var17.gd.add(var43);
         }

         for (ay var130 : var17.gd) {
            if (var130.alsoEmitEffects != null) {
               var130.alsoEmitEffects.c();
            }

            if (var130.alsoEmitEffectsOnDeath != null) {
               var130.alsoEmitEffectsOnDeath.c();
            }

            if (var130.ifSpawnFailsEmitEffects != null) {
               var130.ifSpawnFailsEmitEffects.c();
            }

            if (var130.trailEffect != null) {
               var130.trailEffect.c();
            }
         }

         var17.bJ = var11.a(var13, "splastEffect", false);
         var17.bM = var11.a(var13, "dustEffect", false);
         var17.bK = var11.a(var13, "splastEffectReverse", true);
         var17.bN = var11.a(var13, "dustEffectReverse", true);
         var17.bL = var17.bM || var17.bJ;
         String var128 = var11.b(var13, "movementEffect", (String)null);
         if (var128 != null) {
            var17.bO = var17.a(var128, (z)null);
            if (var17.bO != null && var17.bO.a()) {
               var17.bL = true;
            }
         }

         String var131 = var11.b(var13, "movementEffectReverse", (String)null);
         if (var131 != null) {
            var17.bP = var17.a(var131, (z)null);
            if (var17.bP != null && var17.bP.a()) {
               var17.bL = true;
            }
         }

         var17.bR = var11.a(var13, "movementEffectRate", 11.0F);
         var17.bQ = var11.a(var13, "movementEffectReverseFlipEffects", false);
         var17.bT = var11.a(var13, "repairEffectRate", 5.0F);
         String var132 = var11.b(var13, "repairEffect", (String)null);
         if (var132 != null) {
            var17.bU = var17.a(var132, (z)null);
            if (var17.bU != null && var17.bU.b()) {
               var17.bS = true;
            }
         }

         String var133 = var11.b(var13, "repairEffectAtTarget", (String)null);
         if (var133 != null) {
            var17.bV = var17.a(var133, (z)null);
            if (var17.bV != null && var17.bV.b()) {
               var17.bS = true;
            }
         }

         var17.bX = var11.a(var13, "reclaimEffectRate", 5.0F);
         String var44 = var11.b(var13, "reclaimEffect", (String)null);
         if (var44 != null) {
            var17.bY = var17.a(var44, (z)null);
            if (var17.bY != null && var17.bY.b()) {
               var17.bW = true;
            }
         }

         String var45 = var11.b(var13, "reclaimEffectAtTarget", (String)null);
         if (var45 != null) {
            var17.bZ = var17.a(var45, (z)null);
            if (var17.bZ != null && var17.bZ.b()) {
               var17.bW = true;
            }
         }

         var17.ds.a(var17, var11, var13, "animation_" + var17.ds.a + "_");
         var17.dt.a(var17, var11, var13, "animation_" + var17.dt.a + "_");
         var17.du.a(var17, var11, var13, "animation_" + var17.du.a + "_");

         for (String var47 : var11.e("animation_")) {
            String var48 = var47.substring("animation_".length());
            f var49 = new f(var48);
            var49.a(var17, var11, var47, "");
            var17.dr.add(var49);
         }

         var17.ds = var17.a(com.corrodinggames.rts.game.units.custom.n.a, var17.ds, true);
         var17.dt = var17.a(com.corrodinggames.rts.game.units.custom.n.c, var17.dt, true);
         var17.du = var17.a(com.corrodinggames.rts.game.units.custom.n.b, var17.du, true);
         var17.dw = var17.a(com.corrodinggames.rts.game.units.custom.n.e);
         var17.dx = var17.a(com.corrodinggames.rts.game.units.custom.n.f);
         if (var17.dw != null && var17.dx != null) {
            throw new RuntimeException("Cannot use underConstruction and underConstructionWithLinkedBuiltTime animations at the same time");
         }

         var17.dv = var17.a(com.corrodinggames.rts.game.units.custom.n.d);
         var17.dy = var17.a(com.corrodinggames.rts.game.units.custom.n.g);
         if (var17.dy != null) {
            var17.bg = true;
         }

         var17.dz = var17.a(com.corrodinggames.rts.game.units.custom.n.h);
         var17.dA = var17.a(com.corrodinggames.rts.game.units.custom.n.i);
         var17.cL.c = var11.g(var12, "maxHp");
         var17.cL.g = var11.b(var12, "maxShield", 0);
         var17.cM = var11.a(var12, "startShieldAtZero", false);
         var17.cL.h = var11.a(var12, "shieldRegen", 0.25F);
         var17.cU = var11.a(var12, "shieldDisplayOnlyDeflection", false);
         var17.cV = var11.a(var12, "shieldDeflectionDisplayRate", 4.0F);
         var17.cL.l = var11.a(var12, "armour", 0.0F);
         var17.cN = var11.a(var12, "armourMinDamageToKeep", 1.0F);
         var17.cL.d = var11.a(var12, "energyMax", 0.0F);
         var17.cO = var11.a(var12, "startEnergyAtZero", false);
         var17.cP = var11.a(var12, "energyRegen", 0.0F);
         var17.cS = var11.a(var12, "energyStartingPercentage", 1.0F);
         var17.cR = var11.a(var12, "energyNeedsToRechargeToFull", false);
         var17.cQ = var11.a(var12, "energyRegenWhenRecharging", var17.cP);
         var17.cT = a(var11, var12, "energyDisplayName", null);
         var17.cW = var11.g(var12, "radius");
         var17.dd = var11.b(var12, "displayRadius", var17.cW);
         float var134 = var17.cW;
         if (var134 < 6.0F) {
            var134 = 6.0F;
         }

         var17.de = var11.a(var12, "uiTargetRadius", var134);
         var17.df = var11.b(var12, "shieldRenderRadius", var17.cW);
         var17.dg = var11.b(var12, "buildingSelectionOffset", 0);
         var17.cX = var11.a(var12, "footprint", var17.cX);
         var17.cY = var11.a(var12, "constructionFootprint", var17.cY);
         var17.cZ.a(var17.cX);
         var17.cZ = var11.a(var12, "displayFootprint", var17.cZ);
         var17.da = var11.a(var12, "buildingToFootprintOffsetX", 10.0F);
         var17.db = var11.a(var12, "buildingToFootprintOffsetY", 10.0F);
         var17.cW = (int)(var17.cW * var17.aG);
         var17.dd = (int)(var17.dd * var17.aG);
         var17.cL.n = var11.b(var12, "fogOfWarSightRange", 15);
         var17.dh = var11.b(var12, "fogOfWarSightRangeWhileNotBuilt", -1);
         var17.di = var11.a(var12, "exit_x", 0.0F);
         var17.dj = var11.a(var12, "exit_y", 9.0F);
         var17.dk = var11.a(var12, "exit_dirOffset", (Float)null);
         var17.dl = var11.a(var12, "exit_heightOffset", 0.0F);
         var17.dm = var11.a(var12, "exitHeightIgnoreParent", false);
         var17.dn = var11.a(var12, "exit_moveAwayAmount", 70.0F);
         var17.eB = var11.b(var12, "softCollisionOnAll", 0);
         var17.eC = var11.a(var12, "disableAllUnitCollisions", false);
         if (var17.eC) {
            var17.cX.a(0, 0, -1, -1);
         }

         var17.eJ = var11.a(var12, "hideScorchMark", false);
         var17.eK = var11.a(var13, "disableLowHpFire", var17.eD);
         var17.eL = var11.a(var13, "disableLowHpSmoke", var17.eD);
         var17.aH = var11.a(var12, "isBuilding", false);
         var17.aI = var11.a(var12, "ignoreInUnitCapCalculation", var17.aH);
         var17.aJ = var11.a(var12, "placeOnlyOnResPool", false);
         var17.aK = var11.a(var12, "isUnrepairableUnit", false);
         var17.aL = var11.a(var12, "extraBuildRangeWhenBuildingThis", 0.0F);
         var17.aM = var11.a(var12, "isUnselectable", false);
         var17.aN = var11.a(var12, "isUnselectableAsTarget", var17.aM);
         var17.fO = var11.a(var17, var12, "showActionsWithMixedSelectionIfOtherUnitsHaveTag", (h)null);
         var17.aO = var11.a(var12, "canNotBeDirectlyAttacked", false);
         var17.aP = var11.a(var12, "canNotBeDamaged", var17.aO);
         var17.aQ = var11.a(var12, "showOnMinimap", true);
         var17.aR = var11.a(var12, "showOnMinimapToEnemies", var17.cL.m);
         var17.aS = var11.a(var17, var12, "canOnlyBeAttackedByUnitsWithTags", (h)null);
         if (var17.aO && var17.aS != null) {
            throw new RuntimeException("canNotBeDirectlyAttacked and canOnlyBeAttackedByUnitsWithTags cannot be used at the same time");
         }

         var17.aT = var11.a(var12, "canNotBeGivenOrdersByPlayer", false);
         var17.aU = var11.a(var12, "canRepairBuildings", false);
         var17.aV = var11.a(var12, "canRepairUnits", false);
         var17.aW = var11.a(var12, "autoRepair", false);
         if (var17.aW) {
            var17.a(com.corrodinggames.rts.game.units.custom.b.b.a);
         }

         var17.cL.o = var11.b(var12, "nanoRange", -1);
         if (var17.cL.o != -1) {
            var17.cL.o = (int)(var17.cL.o * var17.aG);
         }

         var17.aY = var11.a(var12, "nanoRangeForRepairIsMelee", false);
         if (var17.aY) {
            var17.aX = 5;
         }

         int var135 = var11.b(var12, "nanoRangeForRepair", -1);
         if (var135 != -1) {
            var17.aX = var135;
            var17.aX = (int)(var17.aX * var17.aG);
         }

         var17.ba = var11.a(var12, "nanoRangeForReclaimIsMelee", false);
         if (var17.ba) {
            var17.aZ = 5;
         }

         int var136 = var11.b(var12, "nanoRangeForReclaim", -1);
         if (var136 != -1) {
            var17.aZ = var136;
            var17.aZ = (int)(var17.aZ * var17.aG);
         }

         var17.bb = var11.a(var12, "nanoRepairSpeed", 0.2F);
         float var137 = 5.1F;
         var17.bc = var11.a(var12, "nanoReclaimSpeed", var17.bb * 5.1F);
         var17.bd = var11.a(var12, "resourceReclaimMultiplier", 1.0F);
         var17.be = var11.a(var12, "nanoUnbuildSpeed", 1.0F) * 0.001F * 5.1F;
         var17.bf = var11.a(var12, "nanoBuildSpeed", 1.0F);
         var17.cL.r = var11.a(var12, "nanoFactorySpeed", 1.0F);
         var17.cL.p = var11.a(var12, "selfRegenRate", 0.0F);
         var17.bh = var11.d(var12, "selfBuildRate", 0.0F);
         var17.bi = var11.a(var12, "dieOnConstruct", false);
         var17.bk = var11.a(var12, "dieOnZeroEnergy", false);
         byte var50 = 4;
         if (var17.cL.b > 30000.0F) {
            var50 = 8;
         }

         if (var17.aH) {
            var50 = 7;
         }

         var17.bq = var11.b(var12, "numBitsOnDeath", Integer.valueOf(var50));
         var17.bn = var11.a(var12, "nukeOnDeath", false);
         var17.bo = var11.a(var12, "nukeOnDeathRange", 250.0F);
         var17.bp = var11.a(var12, "nukeOnDeathDamage", 5400.0F);
         var17.br = var11.a(var12, "nukeOnDeathDisableWhenNoNuke", false);
         var17.bm = var11.b(var12, "fireOnDeath", 0);
         var17.bt = (com.corrodinggames.rts.game.units.ab)var11.a(var12, "explodeTypeOnDeath", null, com.corrodinggames.rts.game.units.ab.class);
         var17.bu = var11.a(var12, "explodeOnDeath", true);
         var17.bs = var11.a(var12, "disableDeathOnZeroHp", false);
         boolean var51 = var11.a(var12, "explodeOnDeathGroundCollosion", true);
         var51 = var11.a(var12, "explodeOnDeathGroundCollision", var51);
         var17.bv = var51;
         var17.by = var17.a(var11.b(var12, "effectOnDeath", (String)null), (z)null);
         var17.bx = var17.a(var11.b(var12, "effectOnDeathIfUnbuilt", (String)null), (z)null);
         var17.bz = bl.a(var17, var11.b(var12, "soundOnDeath", (String)null));
         String var52 = var11.b(var12, "effectOnDeathGroundCollosion", (String)null);
         var52 = var11.b(var12, "effectOnDeathGroundCollision", var52);
         var17.bw = var17.a(var52, (z)null);
         var17.bC = bp.a(var17, var11, var12, "unitsSpawnedOnDeath");
         var17.bD = var11.a(var12, "unitsSpawnedOnDeath_setToTeamOfLastAttacker", false);
         var17.fk = var11.a(var12, "canReclaimResources", false);
         var17.fl = var11.a(var17, var12, "canReclaimResourcesOnlyWithTags", (h)null);
         var17.fm = var11.b(var12, "canReclaimResourcesNextSearchRange", 500);
         var17.fn = var11.a(var17, var12, "canReclaimUnitsOnlyWithTags", (h)null);
         var17.fo = var11.a(var17, var12, "canRepairUnitsOnlyWithTags", (h)null);
         if (var17.fn != null && !var17.aV && !var17.aU) {
            throw new RuntimeException("canReclaimUnitsOnlyWithTags requires canRepairUnits:true or canRepairBuildings:true");
         }

         if (var17.fo != null && !var17.aV && !var17.aU) {
            throw new RuntimeException("canRepairUnitsOnlyWithTags requires canRepairUnits:true or canRepairBuildings:true");
         }

         var17.eM = var11.b(var12, "maxTransportingUnits", 0);
         if (var17.eM < 0) {
            throw new RuntimeException("maxTransportingUnits cannot be < 0");
         }

         var17.eN = var11.b(var12, "transportUnitsUnloadDelayBetweenEachUnit", 30.0F);
         var17.eP = com.corrodinggames.rts.game.units.custom.g.a(var11.b(var12, "transportUnitsRequireTag", (String)null));
         String var53 = var11.b(var12, "transportUnitsRequireMovementType", (String)null);
         if (var53 != null) {
            for (String var57 : var53.split(",")) {
               var57 = var57.trim();
               var17.eQ.add(com.corrodinggames.rts.game.units.ao.a(var57, "transportUnitsRequireMovementType"));
            }
         }

         var17.eO = var11.a(var12, "transportUnitsEachUnitAlwaysUsesSingleSlot", false);
         var17.eR = var11.a(var12, "transportUnitsBlockAirAndWaterUnits", var17.eQ.size() == 0);
         var17.eS = var11.a(var12, "transportUnitsBlockOtherTransports", true);
         var17.eU = var11.a(var17, var12, "transportUnitsKeepBuiltUnits", LogicBoolean.falseBoolean);
         var17.eV = var11.a(var17, var12, "transportUnitsKillOnDeath", LogicBoolean.trueBoolean);
         var17.eW = var11.a(var17, var12, "transportUnitsKeepWaypoints", LogicBoolean.falseBoolean);
         var17.eY = var11.a(var12, "transportUnitsHealBy", 0.0F);
         var17.fc = var11.a(var17, var12, "transportUnitsCanUnloadUnits", (LogicBoolean)null);
         if (var17.fc != null) {
            var17.fd = var17.fc;
         } else {
            var17.fc = com.corrodinggames.rts.game.units.custom.l.fa;
            var17.fd = com.corrodinggames.rts.game.units.custom.l.fb;
         }

         var17.eT = var11.a(var12, "transportUnitsAddUnloadOption", var17.fc != LogicBoolean.falseBoolean);
         var17.eX = var11.a(var12, "transportUnitsOnTeamChangeKeepCurrentTeam", var17.eX);
         var17.eZ = var11.b(var12, "transportSlotsNeeded", 1);

         for (int var140 = -1; var140 <= 29; var140++) {
            String var144 = "builtFrom_" + var140 + "_";
            if (var140 == -1) {
               var144 = "builtFrom_";
            }

            String var148 = var144 + "name";
            String var152 = var11.b(var12, var148, (String)null);
            if (var152 != null) {
               String[] var58 = var152.split(",");

               for (String var62 : var58) {
                  var62 = var62.trim();
                  if (!var62.equals("")) {
                     p var63 = new p();
                     var63.a = var62;
                     var63.b = var11.a(var12, var144 + "pos", 999.0F);
                     var63.c = var11.a(var12, var144 + "forceNano", false);
                     var63.d = "[" + var12 + "]" + var148;
                     var63.f = var11.a(var17, var12, var144 + "isLocked", (LogicBoolean)null);
                     var63.g = a(var11, var12, var144 + "isLockedMessage", null);
                     if (var63.f == LogicBoolean.falseBoolean) {
                        var63.f = null;
                     }

                     if (!"NONE".equalsIgnoreCase(var62)) {
                        var17.gg.add(var63);
                     }
                  }
               }
            }
         }

         for (int var141 = 0; var141 <= 50; var141++) {
            String var145 = var11.b(var12, "canBuild_" + var141 + "_name", (String)null);
            if (var145 != null) {
               String var149 = "canBuild_" + var141 + "_";
               b(var17, var11, var12, var149, false);
            }
         }

         for (String var146 : var11.e("canBuild_")) {
            b(var17, var11, var146, "", true);
         }

         var17.ff = be.a(var17, var11);
         String var143 = var11.e(var15, "movementType");
         var17.fg = com.corrodinggames.rts.game.units.ao.a(var143, "movementType");
         if (!var17.aH) {
            var17.fh = var17.fg;
         } else {
            var17.fh = com.corrodinggames.rts.game.units.ao.a;
         }

         Boolean var147 = var11.a(var16, "useAsBuilder", (Boolean)null);
         var17.fs = var11.a(var16, "useAsAttacker", true);
         Boolean var150 = var11.a(var12, "isBuilder", (Boolean)null);
         if (var150 == null) {
            if (var147 == null) {
               var150 = false;
            } else {
               var150 = var147;
            }
         } else if (var147 == null) {
            var147 = var150;
         }

         if (var147 == null) {
            var147 = false;
         }

         var17.fp = var150;
         var17.fq = var147;
         if (!var17.fp && var17.fq) {
            throw new RuntimeException("Cannot tell AI to use a non-builder as builder [ai]useAsBuilder:" + var17.fq + " [core]isBuilder:" + var17.fp);
         }

         if (var17.fk) {
            var17.fr = true;
         }

         Boolean var153 = var11.a(var16, "useAsHarvester", (Boolean)null);
         if (var153 != null) {
            var17.fr = var153;
         }

         Boolean var154 = var11.a(var16, "useAsTransport", (Boolean)null);
         if (var154 == null) {
            var154 = var17.eM > 0 && !var17.fq && !var17.aH;
            if (!var17.eT) {
               var154 = false;
            }
         }

         var17.ft = var154;
         if (var17.aH) {
            var17.as = com.corrodinggames.rts.game.units.d.d.q;
         } else if (var17.fg == com.corrodinggames.rts.game.units.ao.d) {
            var17.as = com.corrodinggames.rts.game.units.b.b.n;
         } else if (var17.fg == com.corrodinggames.rts.game.units.ao.e) {
            var17.as = com.corrodinggames.rts.game.units.h.f.q;
         } else if (var17.fg == com.corrodinggames.rts.game.units.ao.f) {
            if (var17.cm) {
               var17.as = com.corrodinggames.rts.game.units.e.j.dO;
            } else if (var17.l()) {
               var17.as = com.corrodinggames.rts.game.units.e.b.h;
            } else {
               var17.as = com.corrodinggames.rts.game.units.e.h.n;
            }
         } else if (var17.cm) {
            var17.as = com.corrodinggames.rts.game.units.e.j.dO;
         } else if (var17.l()) {
            var17.as = com.corrodinggames.rts.game.units.e.b.h;
         } else {
            var17.as = com.corrodinggames.rts.game.units.e.j.dN;
         }

         com.corrodinggames.rts.gameFramework.m.e var155 = var17.a(var11, var13, "icon_zoomed_out", false);
         if (var155 != null) {
            var17.as = var17.a(var155, var17.ac);
         }

         if (var11.a(var13, "icon_zoomed_out_neverShow", false)) {
            var17.as = null;
         }

         var17.t = var11.a(var13, "showHealthBar", true);
         var17.u = var11.a(var13, "showHealthBarChanges", true);
         var17.v = var11.a(var13, "showEnergyBar", true);
         var17.w = var11.a(var13, "showShotDelayBar", true);
         var17.x = var11.a(var13, "showTransportBar", true);
         var17.y = var11.a(var13, "showShieldBar", true);
         var17.z = var11.a(var13, "showQueueBar", true);
         var17.A = var11.a(var13, "showSelectionIndicator", true);
         var17.fi = var11.a(var15, "slowDeathFall", false);
         var17.fj = var11.a(var15, "slowDeathFallSmoke", true);
         var17.cL.j = var11.a(var15, "moveSpeed", 1.0F) * var17.aG;
         var17.dN = var11.a(var15, "moveAccelerationSpeed", 1.0F) * var17.aG;
         var17.dO = var11.a(var15, "moveDecelerationSpeed", 1.0F) * var17.aG;
         Boolean var156 = var11.a(var15, "ignoreMoveOrders", (Boolean)null);
         if (var17.aH) {
            var17.dP = true;
         }

         if (var156 != null) {
            if (var156) {
               var17.dP = true;
               if (var17.cL.j > 0.0F) {
                  throw new RuntimeException("[movement]ignoreMoveOrders expects moveSpeed=0");
               }
            } else if (var17.aH) {
               throw new RuntimeException("[movement]ignoreMoveOrders=false not yet supported on buildings");
            }
         }

         var17.ej = var11.a(var15, "moveYAxisScaling", 1.0F);
         if (var17.ej <= 0.0F) {
            throw new RuntimeException("[movement]moveYAxisScaling must be > 0");
         }

         var17.ek = 1.0F / var17.ej;
         var17.el = var11.a(var15, "reverseSpeedPercentage", 0.6F);
         String var157 = var11.b(var15, "landOnGround", "false");
         if (var157.equalsIgnoreCase("false")) {
            var17.dQ = false;
         } else if (var157.equalsIgnoreCase("onlyIdle")) {
            var17.dQ = true;
            var17.dR = true;
         } else {
            if (!var157.equalsIgnoreCase("true")) {
               throw new RuntimeException("landOnGround expected:true, false, onlyIdle, not:" + var157);
            }

            var17.dQ = true;
         }

         float var159 = 0.0F;
         float var160 = 0.0F;
         if (var17.fg == com.corrodinggames.rts.game.units.ao.d) {
            var159 = 35.0F;
            var160 = 1.5F;
         }

         var17.dS = var11.a(var15, "startingHeightOffset", 0.0F);
         var17.cL.q = var11.a(var15, "targetHeight", var159);
         var17.dT = var11.a(var15, "targetHeightDrift", var160);
         if (var17.cL.q > 80.0F) {
            var17.B = true;
         }

         var17.dU = var11.a(var15, "heightChangeRate", var17.dU);
         var17.dV = var11.a(var15, "fallingAcceleration", var17.dV);
         var17.dW = var11.a(var15, "fallingAccelerationDead", var17.dW);
         var17.cL.k = var11.a(var15, "maxTurnSpeed", 1.0F);
         var17.eo = var11.a(var15, "turnAcceleration", 1.0F);
         var17.dX = var11.a(var15, "moveSlidingMode", false);
         var17.dY = var11.a(var15, "moveIgnoringBody", false);
         var17.dZ = var11.b(var15, "moveSlidingDir", -1);
         var17.ei = var11.a(var15, "joinsGroupFormations", true);
         var17.ea = var11.a(var14, "turretSize", 1.0F) * var17.aG;
         var17.eb = var11.a(var14, "turretTurnSpeed", 8.0F);
         var17.dL = var11.a(var14, "turretRotateWithBody", true);
         String var64 = var11.b(var14, "attackMovement", "normal");
         var17.ec = com.corrodinggames.rts.game.units.b.a;
         if (var64.equalsIgnoreCase("normal")) {
            var17.ec = com.corrodinggames.rts.game.units.b.a;
         }

         if (var64.equalsIgnoreCase("strafing")) {
            var17.ec = com.corrodinggames.rts.game.units.b.b;
         }

         if (var64.equalsIgnoreCase("bomber")) {
            var17.ec = com.corrodinggames.rts.game.units.b.d;
         }

         var17.ef = var11.a(var14, "disablePassiveTargeting", false);
         var17.eg = var11.a(var14, "stopTargetingAfterFiring", false);
         var17.eh = var11.a(var14, "turretMultiTargeting", false);
         var17.ed = var11.a(var14, "attackMovementSpeed", 1.0F);
         var17.ee = var11.a(var14, "attackMovementSpread", 1.0F);
         Float var65 = var11.a(var14, "maxAttackRange", (Float)null);
         boolean var66;
         if (var65 != null) {
            var66 = true;
            var17.cL.i = var65 * var17.aG;
         } else {
            var66 = false;
            var17.cL.i = 100.0F * var17.aG;
         }

         var17.ez = var11.a(var14, "aimOffsetSpread", 0.6F);
         var17.dM = var11.b(var14, "shootDelay", 50.0F);
         var17.cL.e = var11.a(var14, "shootDelayMultiplier", 1.0F);
         var17.cL.f = var11.a(var14, "shootDamageMultiplier", 1.0F);
         var17.dK = var11.a(var14, "showRangeUIGuide", (Boolean)null);
         var17.eF = var11.a(var14, "isMelee", false);
         var17.eG = 0.0F;
         Float var67 = var11.a(var14, "meleeEngangementDistance", (Float)null);
         if (var17.eF) {
            var17.eG = 250.0F;
            if (var67 != null) {
               var17.eG = var67;
            }
         } else if (var67 != null) {
            throw new RuntimeException("[attack]meleeEngangementDistance can only be used with isMelee:true");
         }

         a(var94, ah.k);

         for (String var69 : var11.e("projectile_")) {
            String var70 = var69.substring("projectile_".length());
            if (var17.f(var70) != null) {
               throw new RuntimeException("Two projectiles found with the same name:" + var70);
            }

            bh var71 = new bh();
            var71.bh = var70;
            var71.bj = var17;
            bh.a(var71, var17, var11, var69);
         }

         int var161 = var17.fT.size();
         if (var161 < 1) {
            var161 = 1;
         }

         var17.fR = new bh[var161];

         for (int var162 = 0; var162 < var17.fT.size(); var162++) {
            bh var166 = (bh)var17.fT.get(var162);
            var166.bi = var162;
            var17.fR[var162] = var166;
         }

         for (int var163 = 0; var163 < var17.fR.length; var163++) {
            bh var167 = var17.fR[var163];
            if (var167 != null) {
               var167.w = var167.w * var17.aG;
               var167.au = var167.au * var17.aG;
               var167.aF = var167.aF * var17.aG;
            }
         }

         if (var17.fR[0] == null) {
            bh var164 = new bh();
            var164.bi = 0;
            var164.bh = "1";
            var164.b = 10;
            var17.fT.add(var164);
            var17.fR[0] = var164;
         }

         ArrayList var165 = var17.fS;

         for (String var174 : var11.e("turret_")) {
            String var72 = var174.substring("turret_".length());
            if (var17.e(var72) != null) {
               throw new RuntimeException("Two turrets found with the same name:" + var72);
            }

            bn var73 = new bn();
            var73.a = var72;
            var73.b = var174;
            var165.add(var73);
         }

         for (bn var175 : var165) {
            bn.a(var175, var17, var11, var175.b);
         }

         if (var165.size() == 0) {
            bn var170 = new bn();
            var170.f = 0.0F;
            var170.g = 0.0F;
            var170.a = "1";
            var170.m = var17.dM;
            var165.add(var170);
         }

         for (int var171 = var165.size() - 1; var171 >= 0; var171--) {
            if (var165.get(var171) != null) {
               ((bn)var165.get(var171)).e = var171;
            }
         }

         for (int var172 = var165.size() - 1; var172 >= 0; var172--) {
            if (var165.get(var172) != null) {
               bn var176 = (bn)var165.get(var172);
               if (var176.y != null) {
                  var176.w = var176.y.e;
                  if (var176.y.y != null) {
                     throw new RuntimeException(var176.a + ": Turret can not be attached to turret that is also attached to a turret");
                  }
               }

               if (var176.z != null) {
                  var176.x = var176.z.e;
               }

               if (var176.W < 0.0F) {
                  var176.W = var176.V;
               }
            }
         }

         if (var165.size() > 31) {
            throw new RuntimeException("Turret max count per unit is: 31");
         }

         var17.fQ = var165.toArray(new bn[0]);
         var17.dJ = var17.cL.i;
         float var173 = -1.0F;
         boolean var177 = true;
         boolean var178 = false;

         for (bn var74 : var165) {
            var74.X = var74.X * var17.aG;
            var74.f = var74.f * var17.aG;
            var74.g = var74.g * var17.aG;
            var74.Y = var74.Y * var17.aG;
            var74.Z = var74.Z * var17.aG;
            boolean var75 = false;
            if (var74.B) {
               if (var74.ab >= 99999.0F) {
                  var177 = false;
               } else {
                  var178 = true;
                  if (var17.dJ > var74.ab) {
                     var17.dJ = var74.ab;
                  }

                  if (var173 < var74.ab) {
                     var173 = var74.ab;
                  }

                  if (com.corrodinggames.rts.gameFramework.f.c(var74.ab - var17.cL.i) > 5.0F) {
                     boolean var76 = false;

                     for (y var78 : var17.o) {
                        if (com.corrodinggames.rts.gameFramework.f.c(var74.ab - var78.a) < 5.0F) {
                           var76 = true;
                        }
                     }

                     if (!var76) {
                        var75 = true;
                     }
                  }
               }
            }

            if (var74.ac != null) {
               var75 = var74.ac;
            }

            if (var75) {
               y var182 = new y();
               var182.a = var74.ab;
               var17.o.add(var182);
            }
         }

         if (var178 && var177) {
            if (!var66) {
               var17.cL.i = var173;
            } else if (var173 < var17.cL.i) {
               throw new RuntimeException(
                  "limitingRange as been applied to all turrets but is less than maxAttackRange (hint: unset maxAttackRange or a limitingRange, or make values match)"
               );
            }
         }

         String var180 = var11.b(var14, "setMainTurretAs", (String)null);
         if (var180 != null) {
            var17.dF = var17.e(var180);
            if (var17.dF == null) {
               throw new RuntimeException("[attack] Could not find setMainTurretAs with name: " + var180);
            }
         } else {
            var17.dF = var17.e("1");
            if (var17.dF == null) {
               var17.dF = var17.fQ[0];
            }
         }

         var17.dG = var17.dF.e;
         a(var94, ah.l);
         long var181 = br.a();
         if (var11.l(var12, "action_")) {
            for (int var183 = 0; var183 <= 50; var183++) {
               a(var17, var11, var12, "action_" + var183 + "_", "" + var183, false, false);
            }
         }

         for (String var187 : var11.e("action_")) {
            String var190 = var187.substring("action_".length());
            if (var17.g(var190) != null) {
               throw new RuntimeException("Two actions found with the same name:" + var190);
            }

            a(var17, var11, var187, "", var190, true, false);
         }

         for (String var188 : var11.e("hiddenAction_")) {
            String var191 = var188.substring("hiddenAction_".length());
            if (var17.g(var191) != null) {
               throw new RuntimeException("Two actions found with the same name:" + var191);
            }

            a(var17, var11, var188, "", var191, true, true);
         }

         a(var181, ah.j);
         ArrayList var186 = new ArrayList();
         ArrayList var189 = new ArrayList();

         for (int var192 = 0; var192 <= 1; var192++) {
            boolean var79 = var192 == 0;
            ArrayList var80 = var79 ? var186 : var189;

            for (int var81 = 1; var81 < 21; var81++) {
               String var82 = var79 ? "leg_" + var81 : "arm_" + var81;
               if (var11.g(var82)) {
                  ba var83 = new ba();
                  ba.a(var83, var17, var11, var82, var79, var80);
                  var80.add(var83);
               } else {
                  var80.add(null);
               }
            }
         }

         ArrayList var193 = new ArrayList();

         for (ba var199 : var186) {
            if (var199 != null) {
               var193.add(var199);
            }
         }

         for (ba var200 : var189) {
            if (var200 != null) {
               var193.add(var200);
            }
         }

         int var196 = var193.size() - 1;

         while (var196 >= 0) {
            ba var201 = (ba)var193.get(var196);
            var201.a = var196--;
         }

         var17.ax = var193.toArray(new ba[0]);
         if (var17.ax.length > 0) {
            var17.a(com.corrodinggames.rts.game.units.custom.b.h.a);
         }

         for (f var202 : var17.dr) {
            var202.a(var17);
         }

         b(var17);
         String var198 = var11.b(var12, "fireTurretXAtSelfOnDeath", (String)null);
         if (var198 != null && !"NONE".equalsIgnoreCase(var198)) {
            bn var203 = var17.e(var198);
            if (var203 == null) {
               throw new RuntimeException("Cannot find turret:" + var198 + " for [" + var12 + "]fireTurretXAtSelfOnDeath");
            }

            var17.bB = var203.e;
         }

         com.corrodinggames.rts.game.units.custom.b.c.a(var17, var11);
         var17.bj = var11.a(var14, "dieOnAttack", false);
         var17.bl = var11.a(var14, "removeOnAttack", false);
         var17.ep = var11.d(var14, "canAttack");
         if (var17.ep) {
            var17.eq = var11.a(var17, var14, "canAttackFlyingUnits");
            var17.er = var11.a(var17, var14, "canAttackLandUnits");
            var17.es = var11.a(var17, var14, "canAttackUnderwaterUnits");
         } else {
            var17.eq = var11.a(var17, var14, "canAttackFlyingUnits", LogicBoolean.falseBoolean);
            var17.er = var11.a(var17, var14, "canAttackLandUnits", LogicBoolean.falseBoolean);
            var17.es = var11.a(var17, var14, "canAttackUnderwaterUnits", LogicBoolean.falseBoolean);
         }

         var17.et = var11.a(var17, var14, "canAttackNotTouchingWaterUnits", (LogicBoolean)null);
         if (LogicBoolean.isStaticTrue(var17.et)) {
            var17.et = null;
         }

         var17.ev = var11.a(var17, var14, "canOnlyAttackUnitsWithTags", (h)null);
         var17.ew = var11.a(var17, var14, "canOnlyAttackUnitsWithoutTags", (h)null);
         if (var17.ev != null || var17.ew != null) {
            var17.eu = true;
         }

         boolean var204 = false;
         boolean var205 = false;

         for (bn var208 : var165) {
            if (var208.O != null && var208.O.a(var17.ev)) {
               var208.O = null;
            }

            if (var208.P != null && var208.P.a(var17.ew)) {
               var208.P = null;
            }

            if (var208.B) {
               if (var208.O == null && var208.P == null) {
                  var205 = true;
               } else {
                  var204 = true;
               }
            }
         }

         if (var204 && !var205) {
            var17.ex = true;
            var17.eu = true;
         }

         var17.ey = var11.a(var14, "isFixedFiring", false);
         var17.fM = var11.a(var16, "lowPriorityTargetForOtherUnits", false);
         var17.fN = var11.a(var16, "notPassivelyTargetedByOtherUnits", false);
         if (var17.ep && var17.fN) {
            throw new RuntimeException("[ai]notPassivelyTargetedByOtherUnits is cannot currently supported on units that can attack");
         }

         var17.fv = var11.a(var17, var16, "aiTags", (h)null);
         var17.fw = var11.a(var16, "disableUse", false);
         var17.fz = var11.a(var16, "buildPriority", 0.05F);
         var17.fA = var11.b(var16, "recommendedInEachBaseNum", 0);
         var17.fB = var11.a(var16, "recommendedInEachBasePriorityIfUnmet", 0.5F);
         var17.fy = var11.b(var16, "maxEachBase", com.corrodinggames.rts.gameFramework.f.b(2, var17.fA));
         var17.fx = var11.b(var16, "maxGlobal", -1);
         if (var17.fy < var17.fA) {
            throw new RuntimeException("[ai]recommendedInEachBaseNum is smaller than maxEachBase");
         }

         if (!var17.aH) {
            if (var11.n(var16, "recommendedInEachBaseNum")) {
               throw new RuntimeException("[ai]recommendedInEachBaseNum currently only applies to buildings");
            }

            if (var11.n(var16, "recommendedInEachBasePriorityIfUnmet")) {
               throw new RuntimeException("[ai]recommendedInEachBasePriorityIfUnmet currently only applies to buildings");
            }
         }

         var17.fE = var11.b(var16, "whenUsingAsHarvester_recommendedInEachBase", -1);
         var17.fF = var11.b(var16, "whenUsingAsHarvester_recommendedGlobal", -1);
         var17.fG = var11.a(var16, "whenUsingAsHarvester_includeOtherHarvesterCounts", false);
         var17.fH = var11.a(var17, var16, "onlyUseAsHarvester_ifBaseHasUnitTagged", (h)null);
         var17.fC = var11.a(var16, "nonInBaseExtraPriority", 0.04F);
         var17.fC = var11.a(var16, "noneInBaseExtraPriority", var17.fC);
         var17.fD = var11.a(var16, "nonGlobalExtraPriority", 0.0F);
         var17.fD = var11.a(var16, "noneGlobalExtraPriority", var17.fD);
         var17.fI = var11.b(var16, "upgradedFrom", (String)null);
         Float var207 = var11.a(var16, "ai_upgradePriority", (Float)null);
         if (var207 != null && var207 != -1.0F) {
            if (!(var207 >= 0.0F) || !(var207 <= 1.0F)) {
               throw new RuntimeException("[ai]ai_upgradePriority: " + var17.fK + " must be between 0-1 or -1 for default");
            }

            var17.fK = var207 * 100.0F;
         }

         if (var17.ep) {
            for (int var209 = 0; var209 < var17.fQ.length; var209++) {
               bn var84 = var17.fQ[var209];
               if (var84.B && var84.ao == null && var17.w) {
                  if (var84.m > 140.0F && (var17.em == -1 || var17.fQ[var17.em].m < var84.m)) {
                     var17.em = var209;
                  }

                  if (var84.n > 80.0F) {
                     var17.en = var209;
                  }
               }
            }
         }

         if (var17.cI == -2) {
            if (var17.fg == com.corrodinggames.rts.game.units.ao.d) {
               var17.cI = 5;
            } else if (var17.j()) {
               if (var17.al != null) {
                  var17.cI = 3;
               } else {
                  var17.cI = 2;
               }
            } else if (var17.cL.q < -2.0F) {
               var17.cI = 1;
            } else if (var17.eM > 0) {
               var17.cI = 3;
            } else {
               var17.cI = 2;
            }
         }

         if (var17.fW.size() > 0) {
            var17.fX = true;
            com.corrodinggames.rts.gameFramework.utility.m var210 = new com.corrodinggames.rts.gameFramework.utility.m();
            com.corrodinggames.rts.gameFramework.utility.m var216 = new com.corrodinggames.rts.gameFramework.utility.m();
            com.corrodinggames.rts.gameFramework.utility.m var85 = new com.corrodinggames.rts.gameFramework.utility.m();

            for (r var87 : var17.fW) {
               if (var87.c == com.corrodinggames.rts.game.units.custom.s.a) {
                  var210.add(var87);
               } else if (var87.c == com.corrodinggames.rts.game.units.custom.s.b) {
                  var216.add(var87);
               } else {
                  if (var87.c != com.corrodinggames.rts.game.units.custom.s.c) {
                     throw new RuntimeException("Unknown check rate:" + var87.c);
                  }

                  var85.add(var87);
               }
            }

            var17.fY = (r[])var210.toArray(new r[0]);
            var17.fZ = (r[])var216.toArray(new r[0]);
            var17.ga = (r[])var85.toArray(new r[0]);
         }

         if (var17.gp != null && var17.gp.size() > 0) {
            for (u var217 : var17.gp) {
               var217.a(var17);
            }
         }

         if (var17.gb.a > 0) {
            for (t var218 : var17.gb) {
               var218.a(var17);
            }

            var17.gb.clear();
         }

         a(var94, ah.m);
         var11.b();

         for (com.corrodinggames.rts.gameFramework.utility.ac var219 : var11.d) {
            if (var219.a() != null && (var219.a().startsWith("hiddenAction_") || var219.a().startsWith("canBuild_"))) {
               throw new RuntimeException("Error [" + var219.a() + "]" + var219.b() + " has been repeated");
            }

            String var221 = "Repeated key " + var219;
            var17.r(var221);
            if (var17.R >= 1) {
               com.corrodinggames.rts.gameFramework.l.e("Converting warning to error (meta.strictLevel=" + var17.R + ")");
               throw new bo(var221);
            }
         }

         for (String var220 : var11.e) {
            String var222 = "Skipping line, unexpected format: '" + var220 + "'";
            var17.r(var222);
            if (var17.R >= 1) {
               com.corrodinggames.rts.gameFramework.l.e("Converting warning to error (meta.strictLevel=" + var17.R + ")");
               throw new bo(var222);
            }
         }

         if (var4 != null) {
            var4.E++;
         }

         synchronized (com.corrodinggames.rts.game.units.custom.l.c) {
            com.corrodinggames.rts.game.units.custom.l.c.add(var17);
         }

         a(var94, ah.n);
         return var17;
      } catch (RuntimeException var91) {
         a(var0, var91, var4);
         return null;
      } catch (OutOfMemoryError var92) {
         l++;
         a(var0, new RuntimeException(var92), var4);
         return null;
      } catch (bo var93) {
         a(var0, var93, var4);
         return null;
      }
   }

   public static void a(String var0, Exception var1, com.corrodinggames.rts.game.units.as var2) {
      com.corrodinggames.rts.gameFramework.i.b var3 = null;
      if (var2 instanceof l) {
         l var4 = (l)var2;
         var3 = var4.J;
      }

      a(var0, var1, var3);
   }

   public static String a(com.corrodinggames.rts.gameFramework.i.b var0, String var1, boolean var2) {
      if (var0 != null) {
         String var3 = var0.q;
         var3 = com.corrodinggames.rts.gameFramework.e.a.o(var3);
         var1 = com.corrodinggames.rts.gameFramework.e.a.o(var1);
         if (var1.startsWith(var3)) {
            var1 = var1.substring(var3.length());
            if (var1.startsWith("/")) {
               var1 = var1.substring(1);
            }

            if (var1.startsWith("\\")) {
               var1 = var1.substring(1);
            }
         }

         if (var2) {
            var1 = var1 + " (in mod " + var0.a() + ")";
         }
      }

      return var1;
   }

   public static void a(String var0, Exception var1, com.corrodinggames.rts.gameFramework.i.b var2) {
      com.corrodinggames.rts.gameFramework.l.b("Error while loading unit:" + var0);
      com.corrodinggames.rts.gameFramework.l.c(var1);
      if (var0 == null) {
         var0 = "<null>";
      }

      String var3;
      if (var1 instanceof bo) {
         var3 = var1.getMessage();
      } else {
         var3 = com.corrodinggames.rts.gameFramework.f.b(var1);
      }

      if (var3 == null) {
         var3 = "<No error cause>";
      }

      if (!var3.contains("unit config file")) {
         var3 = var3.replace(var0 + ": ", "");
         var3 = var3.replace(var0, "");
      }

      var0 = a(var2, var0, true);
      String var4;
      if (var2 != null) {
         var4 = "Error loading unit: " + var0 + ": \n" + var3;
      } else if (var3.contains("Error loading core unit")) {
         var4 = var3;
      } else {
         var4 = "Error loading core unit: " + var0 + ": \n" + var3 + " (This might be from placing a mod in 'assets/', they should go under 'mods/')";
      }

      if (var1 instanceof bo) {
         bo var5 = (bo)var1;
         if (var5.c != null || var5.d != null) {
            var4 = var4 + " (section:" + var5.c + ", key:" + var5.d + ")";
         }
      }

      boolean var10 = false;
      if (var2 != null) {
         var10 = var2.f;
      }

      if (!var10) {
      }

      if (s != null) {
         s = var4;
      }

      if (var2 != null) {
         var2.a(var4);
      } else {
         try {
            Thread.sleep(2L);
         } catch (InterruptedException var7) {
         }

         throw new RuntimeException(var4, var1);
      }
   }

   public static void b(l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, String var2, String var3, boolean var4) {
      String var5 = var1.b(var2, var3 + "name", (String)null);
      if (var5 != null) {
         String[] var6 = var5.split(",");

         for (String var10 : var6) {
            var10 = var10.trim();
            com.corrodinggames.rts.game.units.custom.a.d var11 = new com.corrodinggames.rts.game.units.custom.a.d();
            var11.k = var10;
            var11.o = var1.a(var2, var3 + "extraLagHidingInUI", false);
            var11.p = var1.a(var2, var3 + "pos", 999.0F);
            var11.aJ = var1.b(var2, var3 + "tech", 1);
            var11.aK = var1.a(var2, var3 + "forceNano", false);
            var11.aL = var1.b(var2, var3 + "type", (String)null);
            var11.q = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "price", null);
            var11.aF = var1.a(var0, var2, var3 + "isGuiBlinking", (LogicBoolean)null);
            var11.v = var1.a(var0, var2, var3 + "isVisible", (LogicBoolean)null);
            var11.z = var1.a(var0, var2, var3 + "isLocked", (LogicBoolean)null);
            var11.A = a(var0, var1, var2, var3 + "isLockedMessage", null);
            if (var11.z != null) {
               var11.y = true;
            }

            if (var11.z == LogicBoolean.falseBoolean) {
               var11.z = null;
            }

            var11.B = var1.a(var0, var2, var3 + "isLockedAlt", (LogicBoolean)null);
            var11.C = a(var0, var1, var2, var3 + "isLockedAltMessage", null);
            if (var11.B != null) {
               var11.y = true;
            }

            if (var11.B == LogicBoolean.falseBoolean) {
               var11.B = null;
            }

            var11.D = var1.a(var0, var2, var3 + "isLockedAlt2", (LogicBoolean)null);
            var11.E = a(var0, var1, var2, var3 + "isLockedAlt2Message", null);
            if (var11.D != null) {
               var11.y = true;
            }

            if (var11.D == LogicBoolean.falseBoolean) {
               var11.D = null;
            }

            com.corrodinggames.rts.game.units.custom.d.b var12 = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "addResources", true);
            if (var12 != null && var12.d()) {
               var11.ae = var12;
            }

            var11.aM = com.corrodinggames.rts.game.units.custom.a.f.a;
            if (!"NONE".equalsIgnoreCase(var10)) {
               var0.gh.add(var11);
            }
         }
      }
   }

   public static void a(l var0, com.corrodinggames.rts.gameFramework.utility.ab var1, String var2, String var3, String var4, boolean var5, boolean var6) {
      com.corrodinggames.rts.game.units.custom.a.d var7 = new com.corrodinggames.rts.game.units.custom.a.d();
      String var8 = var1.b(var2, var3 + "convertTo", (String)null);
      String var9 = var1.b(var2, var3 + "whenBuilding_temporarilyConvertTo", (String)null);
      at[] var10 = as.a(var1, var2, var3 + "whenBuilding_temporarilyConvertTo_keepFields", null);
      Float var11 = var1.a(var2, var3 + "addEnergy", (Float)null);
      com.corrodinggames.rts.game.units.custom.d.b var12 = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "addResources", true);
      var0.a(var12);
      com.corrodinggames.rts.game.units.custom.d.b var13 = com.corrodinggames.rts.game.units.custom.d.b.a(
         var0, var1, var2, var3 + "addResourcesScaledByAIHandicaps", true
      );
      var0.a(var13);
      String var14 = var1.b(var2, var3 + "fireTurretXAtGround", (String)null);
      LogicBoolean var15 = var1.b(var0, var2, var3 + "alsoTriggerOrQueueActionWithTarget", null);
      LogicBoolean var16 = var1.a(var0, var2, var3 + "alsoTriggerOrQueueActionConditional", (LogicBoolean)null);
      String var17 = var1.b(var2, var3 + "alsoTriggerAction", (String)null);
      LogicBoolean var18 = var1.c(var0, var2, var3 + "alsoTriggerActionRepeat", null);
      Object var19 = null;
      String var20 = var1.b(var2, var3 + "alsoQueueAction", (String)null);
      String var21 = var1.b(var2, var3 + "spawnEffects", (String)null);
      String var22 = var1.b(var2, var3 + "spawnEffectsOnQueue", (String)null);
      String var23 = var1.b(var2, var3 + "playSoundAtUnit", (String)null);
      String var24 = var1.b(var2, var3 + "playSoundGlobally", (String)null);
      String var25 = var1.b(var2, var3 + "playSoundToPlayer", (String)null);
      String var26 = var1.b(var2, var3 + "playSoundToPlayerOnQueue", (String)null);
      com.corrodinggames.rts.game.units.custom.a.a.o.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.e.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.h.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.a.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.k.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.b.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.d.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.l.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.g.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.m.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.f.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.j.a(var0, var1, var2, var3, var7, var4, var5);
      com.corrodinggames.rts.game.units.custom.a.a.i.a(var0, var1, var2, var3, var7, var4, var5);
      LogicBoolean var27 = var1.a(var0, var2, var3 + "resetCustomTimer", (LogicBoolean)null);
      boolean var28 = false;
      if (var5) {
         var28 = true;
      } else {
         if (var8 != null || var9 != null || var11 != null || var14 != null) {
            var28 = true;
         }

         if (var12.d() || var13.d()) {
            var28 = true;
         }

         if (var17 != null || var20 != null || var21 != null || var19 != null) {
            var28 = true;
         }

         if (var23 != null || var24 != null || var25 != null || var26 != null) {
            var28 = true;
         }

         if (var7.ac.size() > 0) {
            var28 = true;
         }
      }

      if (var28) {
         if ("NONE".equalsIgnoreCase(var8)) {
            var8 = null;
         }

         if ("NONE".equalsIgnoreCase(var9)) {
            var9 = null;
         }

         if (var14 != null && var14.equalsIgnoreCase("NONE")) {
            var14 = null;
         }

         var7.a = var0.gh.size();
         String var29 = var1.b(var2, var3 + "id", (String)null);
         if (var29 != null) {
            var7.b = "c" + var29;
            if (var7.b.contains(" ")) {
               throw new RuntimeException("[" + var2 + "]id cannot contain space");
            }

            if (var7.b.contains(",")) {
               throw new RuntimeException("[" + var2 + "]id cannot contain ,");
            }

            if (var7.b.contains(":")) {
               throw new RuntimeException("[" + var2 + "]id cannot contain :");
            }

            if (var7.b.contains("(")) {
               throw new RuntimeException("[" + var2 + "]id cannot contain (");
            }

            if (var7.b.contains("\u0000")) {
               throw new RuntimeException("[" + var2 + "]id cannot contain null");
            }

            if (var7.b.length() > 15) {
               throw new RuntimeException("[" + var2 + "]id cannot be longer than 15 characters");
            }

            for (com.corrodinggames.rts.game.units.custom.a.d var31 : var0.gh) {
               if (var7.b.equalsIgnoreCase(var31.b)) {
                  throw new RuntimeException("[" + var2 + "]id more than one action exists with id: " + var29);
               }
            }
         }

         var7.c = var4;
         var7.o = var1.a(var2, var3 + "extraLagHidingInUI", false);
         var7.s = com.corrodinggames.rts.game.units.custom.g.a(var1.b(var2, var3 + "tags", (String)null));
         var7.p = var1.a(var2, var3 + "pos", 999.0F);
         var7.q = com.corrodinggames.rts.game.units.custom.d.b.a(var0, var1, var2, var3 + "price", true);
         var7.r = com.corrodinggames.rts.game.units.custom.d.b.b(var0, var1, var2, var3 + "streamingCost", null);
         boolean var49 = var1.a(var2, var3 + "switchPriceWithStreamingCost", false);
         if (var49) {
            if (var7.r != null) {
               throw new RuntimeException("[" + var2 + "]streamingCost and switchPriceWithStreamingCost=true cannot be used at the same time");
            }

            var7.r = com.corrodinggames.rts.game.units.custom.d.b.b(var0, var1, var2, var3 + "price", null);
            var7.q = com.corrodinggames.rts.game.units.custom.d.b.a;
         }

         var0.a(var7.q);
         if (var7.r != null) {
            var0.a(var7.r);
         }

         var7.K = var1.a(var2, var3 + "highPriorityQueue", false);
         var7.L = var1.a(var2, var3 + "onlyOneUnitAtATime", false);
         var7.M = var1.a(var2, var3 + "canPlayerCancel", true);
         var7.O = var1.a(var2, var3 + "alwaysSinglePress", false);
         var7.N = var1.a(var2, var3 + "allowMultipleInQueue", true);
         if (!var7.M && !var7.N && var7.O) {
            var7.P = true;
         }

         if (!var7.M) {
            var7.j = com.corrodinggames.rts.game.units.a.u.a;
         } else {
            var7.j = com.corrodinggames.rts.game.units.a.u.c;
         }

         var7.t = var1.a(var0, var2, var3 + "requireConditional", (LogicBoolean)null);
         var7.u = var1.a(var0, var2, var3 + "isActive", (LogicBoolean)null);
         var7.v = var1.a(var0, var2, var3 + "isVisible", (LogicBoolean)null);
         var7.x = var1.a(var2, var3 + "isAlsoViewableByEnemies", false);
         var7.w = var1.a(var2, var3 + "isAlsoViewableByAllies", var7.x);
         if (var6) {
            if (var7.v != null && !LogicBoolean.isStaticFalse(var7.v)) {
               throw new RuntimeException("[" + var2 + "]isVisible doesn't make sense to use in hidden actions");
            }

            var7.v = LogicBoolean.falseBoolean;
         }

         var7.z = var1.a(var0, var2, var3 + "isLocked", (LogicBoolean)null);
         var7.A = a(var0, var1, var2, var3 + "isLockedMessage", null);
         if (var7.z != null) {
            var7.y = true;
         }

         if (var7.z == LogicBoolean.falseBoolean) {
            var7.z = null;
         }

         var7.B = var1.a(var0, var2, var3 + "isLockedAlt", (LogicBoolean)null);
         var7.C = a(var0, var1, var2, var3 + "isLockedAltMessage", null);
         if (var7.B != null) {
            var7.y = true;
         }

         if (var7.B == LogicBoolean.falseBoolean) {
            var7.B = null;
         }

         var7.D = var1.a(var0, var2, var3 + "isLockedAlt2", (LogicBoolean)null);
         var7.E = a(var0, var1, var2, var3 + "isLockedAlt2Message", null);
         if (var7.D != null) {
            var7.y = true;
         }

         if (var7.D == LogicBoolean.falseBoolean) {
            var7.D = null;
         }

         var7.F = LogicBoolean.create(var0, var1.b(var2, var3 + "ai_isHighPriority", (String)null), null);
         if (var7.F == LogicBoolean.falseBoolean) {
            var7.F = null;
         }

         if (var7.F != null) {
            var0.fJ = true;
         }

         var7.G = var1.a(var0, var2, var3 + "ai_isDisabled", LogicBoolean.falseBoolean);
         var7.aN = (com.corrodinggames.rts.game.units.custom.a.e)var1.a(var2, var3 + "aiUse", var7.aN, com.corrodinggames.rts.game.units.custom.a.e.class);
         var7.J = var0.a(var1.b(var2, var3 + "guiBuildUnit", (String)null), var3 + "guiBuildUnit", var2);
         if (var7.J != null) {
            var7.j = com.corrodinggames.rts.game.units.a.u.b;
            if (var8 != null) {
               throw new RuntimeException("[" + var2 + "]guiBuildUnit and convertTo cannot currently be used the same action");
            }
         }

         var7.I = var0.a(var1.b(var2, var3 + "ai_considerSameAsBuilding", (String)null), var3 + "ai_considerSameAsBuilding", var2);
         var7.aF = var1.a(var0, var2, var3 + "isGuiBlinking", (LogicBoolean)null);
         var7.ay = a(var0.F, var1.b(var2, var3 + "iconImage", "NONE"), var0.ab, var0, var2, var3 + "iconImage");
         var7.aB = var1.a(var0, var2, var3 + "iconExtraIsVisible", (LogicBoolean)null);
         if (var7.aB == LogicBoolean.trueBoolean) {
            var7.aB = null;
         }

         var7.az = var0.a(var1, var2, var3 + "iconExtraImage");
         var7.aA = var1.a(var2, var3 + "iconExtraColor", Color.a(100, 255, 255, 255));
         var7.aC = UnitReference.parseUnitTypeOrReferenceFromConf(var0, var1, var2, var3 + "unitShownInUI", null);
         if (var7.aC != null && var7.ay != null) {
            throw new RuntimeException("[" + var2 + "]unitShownInUI and iconImage: doesn't make sense to use both at the same time");
         }

         var7.aD = var1.a(var2, var3 + "unitShownInUIWithHpBar", true);
         var7.aE = var1.a(var2, var3 + "unitShownInUIWithProgressBar", true);
         var7.aG = (com.corrodinggames.rts.game.units.a.t)var1.a(var2, var3 + "displayType", var7.aG, com.corrodinggames.rts.game.units.a.t.class);
         var7.aI = var1.a(var2, var3 + "displayRemainingStockpile", false);
         var7.d = a(var0, var1, var2, var3 + "text", "");
         var7.e = UnitReference.parseUnitTypeOrReferenceFromConf(var0, var1, var2, var3 + "textAddUnitName", null);
         var7.h = a(var1, var2, var3 + "textPostFix", null);
         var7.f = UnitReference.parseUnitTypeOrReferenceFromConf(var0, var1, var2, var3 + "descriptionAddFromUnit", null);
         var7.g = UnitReference.parseUnitTypeOrReferenceFromConf(var0, var1, var2, var3 + "descriptionAddUnitStats", null);
         var7.i = a(var0, var1, var2, var3 + "description", "");
         var7.S = var1.d(var2, var3 + "buildSpeed", var7.S);
         if (var7.S == 0.0F) {
            var7.S = 50.0F;
         }

         var7.T = var1.a(var2, var3 + "buildSpeed_ignoreFactorySpeedModifiers", var7.T);
         boolean var50 = false;
         var7.U = var1.a(var2, var3 + "whenBuilding_cannotMove", var7.U);
         var7.V = var0.a(var1.b(var2, var3 + "whenBuilding_playAnimation", (String)null), var7.V);
         var7.W = var1.a(var2, var3 + "whenBuilding_rotateTo", var7.W);
         var7.X = var1.a(var2, var3 + "whenBuilding_rotateTo_orBackwards", var7.X);
         var7.Y = var1.a(var2, var3 + "whenBuilding_rotateTo_waitTillRotated", var7.Y);
         var7.Z = var1.a(var2, var3 + "whenBuilding_rotateTo_aimAtActionTarget", var7.Z);
         String var32 = var1.b(var2, var3 + "whenBuilding_rotateTo_rotateTurretX", (String)null);
         if (var32 != null) {
            var7.aa = var0.e(var32);
            if (var7.aa == null) {
               throw new RuntimeException("Cannot find turret:" + var32 + " for [" + var2 + "]" + var3 + "whenBuilding_rotateTo_rotateTurretX");
            }

            if (var7.X) {
               throw new RuntimeException(
                  "whenBuilding_rotateTo_orBackwards:true not supported with [" + var2 + "]" + var3 + "whenBuilding_rotateTo_rotateTurretX"
               );
            }
         }

         if (var7.Z && var7.W == null) {
            var7.W = 0.0F;
         }

         var7.ab = var1.a(var0, var2, var3 + "whenBuilding_triggerAction", (u)null);
         var7.Q = var1.a(var2, var3 + "convertTo_keepCurrentTags", var7.Q);
         var7.R = as.a(var1, var2, var3 + "convertTo_keepCurrentFields", null);
         if (var9 != null && !"NONE".equalsIgnoreCase(var9)) {
            var7.l = var0.a(var9, var3 + "whenBuilding_temporarilyConvertTo", var2);
            var7.m = var10;
            var50 = true;
         }

         if (var7.U || var7.V != null || var7.W != null || var7.l != null || var7.ab != null) {
            var0.bg = true;
         }

         var7.aM = com.corrodinggames.rts.game.units.custom.a.f.b;
         if (var8 != null && !"NONE".equalsIgnoreCase(var8)) {
            var7.H = var0.a(var8, var3 + "convertTo", var2);
            var7.k = var8;
            var7.N = false;
            var50 = true;
         }

         if (var11 != null) {
            var7.ad = var11;
            var50 = true;
         }

         if (var12 != null && var12.d()) {
            var7.ae = var12;
            var50 = true;
         }

         if (var13 != null && var13.d()) {
            var7.af = var13;
            var50 = true;
         }

         var7.ah = var1.a(var2, var3 + "fireTurretXAtGround_withOffset", (PointF)null);
         var7.ai = var1.b(var0, var2, var3 + "fireTurretXAtGround_withTarget", null);
         var7.ak = var1.b(var2, var3 + "fireTurretXAtGround_count", 1);
         var7.am = com.corrodinggames.rts.game.units.custom.b.c.a(var0, var1.b(var2, "fireTurretXAtGround_showGuideDecals", (String)null));
         if (var7.ai != null && var7.ah == null) {
            var7.ah = new PointF(0.0F, 0.0F);
         }

         String var33 = var1.b(var2, var3 + "fireTurretXAtGround_withProjectile", (String)null);
         if (var33 != null) {
            var7.aj = var0.f(var33);
            if (var7.aj == null) {
               throw new RuntimeException("Cannot find projectile:" + var33 + " for [" + var2 + "]" + var3 + "fireTurretXAtGround_withProjectile");
            }
         }

         String var34 = var1.b(var2, var3 + "fireTurretXAtGround_onlyOverPassableTileOf", (String)null);
         if (var34 != null) {
            var7.al = com.corrodinggames.rts.game.units.ao.a(var34, var3 + "fireTurretXAtGround_overPassableTileOf");
         }

         if (var14 != null) {
            bn var35 = var0.e(var14);
            if (var35 == null) {
               throw new RuntimeException("Cannot find turret:" + var14 + " for [" + var2 + "]" + var3 + "fireTurretXAtGround");
            }

            var7.ag = var35.e;
            if (var7.ah == null) {
               var7.j = com.corrodinggames.rts.game.units.a.u.g;
               if (var7.J != null) {
                  throw new RuntimeException("[" + var2 + "]guiBuildUnit and fireTurretXAtGround (without withOffset) cannot be used in the same action");
               }
            }

            var50 = true;
         }

         var7.an = var15;
         var7.ao = var16;
         if (var17 != null && !"NONE".equalsIgnoreCase(var17)) {
            var7.ap = var0.c(var17, "alsoTriggerAction", var2);
            if (var18 != null) {
               if (LogicBoolean.isStaticNumber(var18)) {
                  float var51 = LogicBoolean.getKnownStaticNumber(var18);
                  if (var51 == 0.0F) {
                     var7.ap = null;
                  } else if (var51 != 1.0F) {
                     var7.ar = var18;
                  }
               } else {
                  var7.ar = var18;
               }
            }

            var50 = true;
         }

         if (var20 != null && !"NONE".equalsIgnoreCase(var20)) {
            var7.aq = var0.c(var20, "alsoQueueAction", var2);
            var50 = true;
         }

         if (var21 != null) {
            var7.as = var0.a(var21, (z)null);
            var50 = true;
         }

         if (var22 != null) {
            var7.at = var0.a(var22, (z)null);
            var50 = true;
         }

         if (var23 != null) {
            var7.au = bl.a(var0, var23);
            var50 = true;
         }

         if (var24 != null) {
            var7.av = bl.a(var0, var24);
            var50 = true;
         }

         if (var25 != null) {
            var7.aw = bl.a(var0, var25);
            var50 = true;
         }

         if (var26 != null) {
            var7.ax = bl.a(var0, var26);
            var50 = true;
         }

         if (var27 != null) {
            var7.aH = var27;
            var50 = true;
         }

         if (var7.ac.size() > 0) {
            var50 = true;
         }

         ArrayList var52 = null;
         String var36 = var1.b(var2, var3 + "autoTriggerOnEvent", (String)null);
         Integer var37 = var1.b(var2, var3 + "autoTriggerOnEventRecursionLimit", (Integer)null);
         if (var37 != null) {
            if (var37 < 0) {
               throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEventRecursionLimit: Cannot be < 0");
            }

            if (var37 > 50) {
               throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEventRecursionLimit: Cannot be > 100");
            }
         }

         if (var36 != null) {
            ArrayList var38 = a(var2, var3 + "autoTriggerOnEvent", var36);
            if (var38 != null) {
               if (var38.size() < 1) {
                  throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: Expected 1 or more options, got:" + var38.size());
               }

               for (ai var40 : var38) {
                  af var41;
                  try {
                     var41 = (af)com.corrodinggames.rts.gameFramework.utility.ab.a(var40.a, null, af.class);
                  } catch (bo var48) {
                     throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var48.getMessage(), var48);
                  }

                  if (var52 == null) {
                     var52 = new ArrayList();
                  }

                  ae var42 = new ae();
                  var42.a = var41;
                  if (var37 != null) {
                     var42.e = var37;
                  } else if (var42.a == af.q) {
                     var42.e = 4;
                  }

                  if (var40.b != null) {
                     for (String var44 : var40.b.keySet()) {
                        String var45 = (String)var40.b.get(var44);
                        boolean var46 = false;
                        if (var44.equalsIgnoreCase("withtag")) {
                           if (var42.a != af.n && var42.a != af.q) {
                              throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var42.a.name() + " doesn't support parameter: " + var44);
                           }

                           var46 = true;
                        }

                        if (var44.equalsIgnoreCase("withprojectiletag")) {
                           if (var42.a != af.n) {
                              throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var42.a.name() + " doesn't support parameter: " + var44);
                           }

                           var46 = true;
                        }

                        if (var44.equalsIgnoreCase("withactiontag")) {
                           if (var42.a != af.f && var42.a != af.g) {
                              throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var42.a.name() + " doesn't support parameter: " + var44);
                           }

                           var46 = true;
                        }

                        if (!var46) {
                           throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: Unknown parameter: " + var44);
                        }

                        String var47 = com.corrodinggames.rts.gameFramework.f.p(var45);
                        if (var47 == null) {
                           throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var42.a.name() + " expected quoted string, got: " + var45);
                        }

                        if (var42.d != null) {
                           throw new bo("[" + var2 + "]" + var3 + "autoTriggerOnEvent: " + var42.a.name() + " tag was set twice");
                        }

                        var42.d = com.corrodinggames.rts.gameFramework.utility.ab.j(var2, var3 + "autoTriggerOnEvent", var47);
                     }
                  }

                  var52.add(var42);
               }
            }
         }

         LogicBoolean var53 = var1.a(var0, var2, var3 + "autoTrigger", (LogicBoolean)null);
         String var54 = var1.b(var2, var3 + "autoTrigger", (String)null);
         s var55 = (s)var1.a(var2, var3 + "autoTriggerCheckRate", var0.cb, s.class);
         var7.n = var50;
         if (var50 || var7.v != null) {
            if (var53 != null && var50) {
               r var56 = new r();
               var56.a = var53;
               var56.b = var54;
               var56.c = var55;
               var56.d = new com.corrodinggames.rts.game.units.custom.a.g(var7, var0.a(var7.k, "[" + var2 + "]" + var3, var2));
               var0.fW.add(var56);
            }

            if (var52 != null && var50) {
               com.corrodinggames.rts.game.units.custom.a.g var57 = new com.corrodinggames.rts.game.units.custom.a.g(
                  var7, var0.a(var7.k, "[" + var2 + "]" + var3, var2)
               );
               l var58 = var0;

               for (ae var60 : var52) {
                  var60.b = var57;
                  var60.c = var58;
                  var0.gq.add(var60);
               }
            }

            if (var7.k != null && var7.q != null && var7.q.b > 0) {
               var0.gi = true;
            }

            var0.gh.add(var7);
         }
      }
   }

   public static String a(l var0, String var1, String var2) {
      if (var2.startsWith("SHARED:")) {
         var2 = var2.substring("SHARED:".length());
         var1 = "units/shared/common.ini";
      }

      if (var2.startsWith("CORE:")) {
         var2 = var2.substring("CORE:".length());
         var1 = "units/common.ini";
      }

      if (var2.startsWith("ROOT:")) {
         var2 = var2.substring("ROOT:".length());
         if (var0.J == null) {
            var1 = "units/common.ini";
         } else {
            var1 = var0.J.q + "/common.ini";
         }
      }

      String var3 = com.corrodinggames.rts.gameFramework.f.h(var1) + "/";

      while (var2.startsWith("/") || var2.startsWith("\\")) {
         var2 = var2.substring(1);
      }

      return var3 + var2;
   }

   public static void a(long var0, ah var2) {
      double var3 = br.a(var0);
      var2.o += var3;
   }

   public static void i() {
      com.corrodinggames.rts.gameFramework.l.e("==Timing==");

      for (ah var3 : ah.values()) {
         com.corrodinggames.rts.gameFramework.l.e(var3.name() + ": " + br.a(var3.o));
      }
   }

   public static void j() {
      for (ah var3 : ah.values()) {
         var3.o = 0.0;
      }
   }

   public static com.corrodinggames.rts.gameFramework.m.e a(String var0, String var1, boolean var2, l var3, String var4, String var5) {
      try {
         return a(var0, var1, var2, var3);
      } catch (RuntimeException var7) {
         var7.printStackTrace();
         throw new RuntimeException("[" + var4 + "]" + var5 + ": " + var7.getMessage(), var7);
      }
   }

   public static com.corrodinggames.rts.gameFramework.m.e a(String var0, String var1, boolean var2, l var3) {
      long var4 = br.a();
      com.corrodinggames.rts.gameFramework.m.e var6 = b(var0, var1, var2, var3);
      a(var4, ah.b);
      return var6;
   }

   public static com.corrodinggames.rts.gameFramework.m.e b(String var0, String var1, boolean var2, l var3) {
      if (var1 == null) {
         return null;
      }

      if (var1.equalsIgnoreCase("NONE")) {
         return null;
      }

      if (var1.equals("")) {
         return null;
      }

      boolean var4 = false;
      if (var1.startsWith("SHADOW:")) {
         var1 = var1.substring("SHADOW:".length());
         var4 = true;
      }

      if (var1.startsWith("SHARED:")) {
         var1 = var1.substring("SHARED:".length());
         var0 = "units/shared/common.ini";
      }

      if (var1.startsWith("CORE:")) {
         var1 = var1.substring("CORE:".length());
         var0 = "units/common.ini";
      }

      if (var1.startsWith("ROOT:")) {
         var1 = var1.substring("ROOT:".length());
         if (var3.J == null) {
            var0 = "units/common.ini";
         } else {
            var0 = var3.J.q + "/common.ini";
         }
      }

      if (var1.startsWith("SHADOW:")) {
         var1 = var1.substring("SHADOW:".length());
         var4 = true;
      }

      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      String var7 = com.corrodinggames.rts.gameFramework.f.h(var0) + "/";
      String var8 = "[" + var2 + "," + var4 + "]" + var7 + var1;
      com.corrodinggames.rts.gameFramework.m.e var9 = c(var8);
      if (var9 != null) {
         return var9;
      }

      com.corrodinggames.rts.gameFramework.utility.j var6 = c(var7, var1, var3);
      int var11 = 0;
      if (e != null) {
         var11 = e.I;
      }

      com.corrodinggames.rts.gameFramework.m.e var10;
      if (var11 > 5) {
         com.corrodinggames.rts.gameFramework.l.e("Fast failing to oom image for this mod");
         var10 = var5.bO.r();
      } else {
         long var12 = br.a();

         try {
            var10 = var5.bO.a(var6, true);
         } catch (RuntimeException var16) {
            com.corrodinggames.rts.gameFramework.l.e("imageStream:" + var6);
            throw new RuntimeException("Error decode image from: " + com.corrodinggames.rts.gameFramework.e.a.d(var7 + var1), var16);
         }

         a(var12, ah.a);
         if (var10.A()) {
            com.corrodinggames.rts.gameFramework.l.e("oomErrors:" + l);
            l++;
            if (e != null) {
               e.I++;
               e.J++;
            }
         } else if (e != null && !e.z && com.corrodinggames.rts.gameFramework.l.aZ) {
            var10.z();
         }
      }

      try {
         var6.close();
      } catch (Exception var15) {
         var15.printStackTrace();
      }

      if (var10 == null) {
         throw new RuntimeException("Failed to decode image: " + com.corrodinggames.rts.gameFramework.e.a.e(var7 + var1));
      }

      var10.a(var2);
      if (var4) {
         com.corrodinggames.rts.gameFramework.m.e var17 = var10;
         var10 = com.corrodinggames.rts.game.units.am.a(var17, var10.p, var10.q);
      }

      a(var10);
      a(var8, var10);
      return var10;
   }

   public static void a(String var0, com.corrodinggames.rts.gameFramework.m.e var1) {
      g.put(var0, var1);
   }

   public static com.corrodinggames.rts.gameFramework.m.e c(String var0) {
      com.corrodinggames.rts.gameFramework.m.e var1 = (com.corrodinggames.rts.gameFramework.m.e)g.get(var0);
      if (var1 != null) {
         j++;
         a(var1);
         var1.t();
         return var1;
      }

      if (k) {
         com.corrodinggames.rts.gameFramework.l.e("loadImageInConf: cache miss: " + var0);
      }

      i++;
      return null;
   }

   public static com.corrodinggames.rts.gameFramework.a.i a(String var0, String var1, l var2) {
      long var3 = br.a();
      com.corrodinggames.rts.gameFramework.a.i var5 = b(var0, var1, var2);
      a(var3, ah.d);
      return var5;
   }

   public static com.corrodinggames.rts.gameFramework.a.i b(String var0, String var1, l var2) {
      if (var1 == null) {
         return null;
      }

      if (var1.equalsIgnoreCase("NONE")) {
         return null;
      }

      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (!var1.contains(".")) {
         return var3.bM.a(var1);
      }

      if (var1.startsWith("ROOT:")) {
         var1 = var1.substring("ROOT:".length());
         if (var2.J == null) {
            var0 = "units/common.ini";
         } else {
            var0 = var2.J.q + "/common.ini";
         }
      }

      if (var1.startsWith("CORE:")) {
         var1 = var1.substring("CORE:".length());
         var0 = "units/common.ini";
      }

      if (var1.startsWith("SHARED:")) {
         var1 = var1.substring("SHARED:".length());
         var0 = "units/shared/common.ini";
      }

      boolean var4 = false;
      String var5 = com.corrodinggames.rts.gameFramework.f.h(var0) + "/";
      String var6 = var5 + var1;
      com.corrodinggames.rts.gameFramework.a.i var7 = (com.corrodinggames.rts.gameFramework.a.i)h.get(var6);
      if (var7 != null) {
         a(var7);
         return var7;
      }

      if (!var1.toLowerCase(Locale.ROOT).endsWith(".ogg") && !var1.toLowerCase(Locale.ROOT).endsWith(".wav")) {
         throw new RuntimeException("Failed to open sound: " + var5 + "" + var1 + " only the ogg & wav sound formats are supported.");
      }

      com.corrodinggames.rts.gameFramework.utility.j var8 = c(var5, var1, var2);
      long var9 = br.a();
      com.corrodinggames.rts.gameFramework.a.i var11 = var3.bM.a(var1, var8, var4);

      try {
         var8.close();
      } catch (Exception var14) {
         var14.printStackTrace();
      }

      a(var9, ah.c);
      if (var11 == null) {
         boolean var12 = var1.toLowerCase(Locale.ROOT).endsWith(".ogg");
         String var13 = "Sound file found but failed to load: " + var6;
         if (var12) {
            var13 = var13 + " - Check if this file is truly a ogg";
         }

         var2.r(var13);
         return var3.bM.b("Failed to load");
      } else {
         a(var11);
         h.put(var6, var11);
         return var11;
      }
   }

   public static boolean a(String var0, String var1, String var2, com.corrodinggames.rts.gameFramework.i.b var3) {
      if (var1 == null) {
         return true;
      }

      if (!var1.contains("..")) {
         return true;
      }

      if (com.corrodinggames.rts.gameFramework.l.at()) {
         return true;
      }

      File var4 = new File(com.corrodinggames.rts.gameFramework.e.a.e(var2));
      String var5 = var4.getCanonicalPath();
      String var6 = new File(com.corrodinggames.rts.gameFramework.e.a.e("units")).getCanonicalPath();
      if (var5.startsWith(var6)) {
         return true;
      }

      String var7 = var3.k();
      boolean var8 = var5.startsWith(var7);
      if (!var8) {
         com.corrodinggames.rts.gameFramework.l.b("File: '" + var5 + "' is not within mod: '" + var7 + "'");
      }

      return var8;
   }

   public static String a(String var0, String var1) {
      if (!var0.endsWith("/")) {
         var0 = var0 + "/";
      }

      while (var1.startsWith("/") || var1.startsWith("\\")) {
         var1 = var1.substring(1);
      }

      return var0 + var1;
   }

   public static com.corrodinggames.rts.gameFramework.utility.j c(String var0, String var1, l var2) {
      String var3 = a(var0, var1);
      com.corrodinggames.rts.gameFramework.i.b var4 = null;
      if (var2 != null) {
         var4 = var2.J;
      } else {
         com.corrodinggames.rts.gameFramework.l.g("findAssetSteam meta==null");
      }

      try {
         if (var4 != null && !a(var0, var1, var3, var4)) {
            throw new RuntimeException("File is outside mod: " + var3);
         }
      } catch (IOException var6) {
         throw new RuntimeException(var6);
      }

      com.corrodinggames.rts.gameFramework.utility.j var5 = com.corrodinggames.rts.gameFramework.e.a.k(var3);
      if (var5 == null) {
         com.corrodinggames.rts.gameFramework.l.e("Orginal path: " + var3);
         throw new RuntimeException("IO Error: Failed to open: " + a(var4, var3, true));
      } else {
         return var5;
      }
   }

   public static void b(l var0) {
      ba[] var1 = var0.ax;

      for (int var2 = 0; var2 < var1.length; var2++) {
         ba var3 = var1[var2];
         float var4 = -1.0F;
         ba var5 = null;
         float var6 = 1.0F;
         if (var3.o) {
            var6 = 0.1F;
         }

         for (int var7 = 0; var7 < var1.length; var7++) {
            ba var8 = var1[var7];
            if (var3 != var8 && !var8.l) {
               float var9 = com.corrodinggames.rts.gameFramework.f.a(var3.d * var6, var3.e, var8.d * var6, var8.e);
               if (var5 == null || var9 < var4) {
                  var4 = var9;
                  var5 = var8;
               }
            }
         }

         var4 = com.corrodinggames.rts.gameFramework.f.a(var4) + 2.0F;
         var4 *= var4;
         ArrayList var13 = new ArrayList();

         for (int var14 = 0; var14 < var1.length; var14++) {
            ba var16 = var1[var14];
            if (var3 != var16 && !var16.l) {
               float var10 = com.corrodinggames.rts.gameFramework.f.a(var3.d * var6, var3.e, var16.d * var6, var16.e);
               if (var10 <= var4) {
                  var13.add(var16.a);
               }
            }
         }

         var3.S = new int[var13.size()];

         for (int var15 = 0; var15 < var13.size(); var15++) {
            var3.S[var15] = (Integer)var13.get(var15);
         }
      }
   }

   public static String k() {
      return "builtin_mods";
   }

   public static String l() {
      return "builtin_mods_enabled";
   }

   public static String m() {
      String var0;
      if (com.corrodinggames.rts.gameFramework.l.aU) {
         var0 = "/SD/mods/units";
      } else {
         var0 = "/SD/rustedWarfare/units";
      }

      return var0;
   }

   public static ArrayList a(String var0, String var1, String var2) {
      if (var2 != null && !"".equals(var2) && !"NONE".equalsIgnoreCase(var2)) {
         ArrayList var3 = new ArrayList();

         for (String var6 : com.corrodinggames.rts.gameFramework.utility.al.a(var2, ",", false)) {
            var6 = var6.trim();
            if (!"".equals(var6)) {
               String var7 = var6;
               String var8 = null;
               if (var6.contains("(") && var6.contains(")")) {
                  String[] var9 = com.corrodinggames.rts.gameFramework.utility.al.b(var6, "(");
                  if (var9 == null) {
                     throw new bo("[" + var0 + "]" + var1 + ": Unexpected format for '" + var7 + "' of " + var2);
                  }

                  var6 = var9[0];
                  var8 = var9[1].trim();
               }

               ai var18 = new ai();
               var18.a = var6;
               if (var8 != null) {
                  if (!var8.endsWith(")")) {
                     throw new bo("[" + var0 + "]" + var1 + ": Expected ')' in '" + var7 + "' of " + var2);
                  }

                  var8 = var8.substring(0, var8.length() - 1);

                  for (String var12 : com.corrodinggames.rts.gameFramework.utility.al.a(var8, ",", false, false)) {
                     if (!var12.trim().equals("")) {
                        String[] var13 = com.corrodinggames.rts.gameFramework.utility.al.b(var12, "=");
                        if (var13 == null) {
                           throw new RuntimeException("[" + var0 + "]" + var1 + ": Unexpected key format for '" + var7 + "' of " + var2);
                        }

                        String var14 = var13[0].trim();
                        String var15 = var13[1].trim();
                        if (var18.b == null) {
                           var18.b = new HashMap();
                        }

                        var18.b.put(var14, var15);
                     }
                  }
               }

               var3.add(var18);
            }
         }

         return var3;
      } else {
         return null;
      }
   }
}

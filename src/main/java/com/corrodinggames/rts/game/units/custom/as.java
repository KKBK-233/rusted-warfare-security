package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;

public class as implements Cloneable {
   public boolean a;
   public float b;
   public int c;
   public float d;
   public float e = 1.0F;
   public float f = 1.0F;
   public int g;
   public float h;
   public float i;
   public float j;
   public float k;
   public float l;
   public boolean m;
   public int n;
   public int o;
   public float p;
   public float q;
   public float r;
   static LinkedHashMap s = new LinkedHashMap();
   static LinkedHashMap t = new LinkedHashMap();

   public as(boolean var1) {
      this.a = var1;
   }

   public static VariableScope$CachedWriter a(String var0, l var1, String var2, String var3) {
      try {
         return VariableScope$CachedWriter.create(var0, new au(var1));
      } catch (bo var5) {
         throw new RuntimeException("[" + var2 + "]" + var3 + ": " + var5.getMessage(), var5);
      }
   }

   public as a() {
      try {
         as var1 = (as)super.clone();
         var1.a = false;
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }

   static void a(LinkedHashMap var0, at var1) {
      var0.put(var1.b, var1);
   }

   public as b() {
      as var1 = this.a();
      var1.a = false;
      return var1;
   }

   public static at a(int var0) {
      for (at var2 : s.values()) {
         if (var0 == var2.a) {
            return var2;
         }
      }

      return null;
   }

   public static void a(j var0, as var1, at[] var2) {
      for (at var6 : var2) {
         double var7 = var6.a(var0, var0.y);
         double var9 = var6.a(var0, var1);
         if (var7 != var9) {
            var0.dJ();
            var6.a(var0, var9);
         }
      }
   }

   public static void a(j var0, as var1, l var2) {
      boolean var3 = true;
      boolean var4 = var1 != var2.cL;
      if (var4) {
         for (String var6 : t.keySet()) {
            at var7 = (at)t.get(var6);
            double var8 = var7.a(var0, var2.cL);
            double var10 = var7.a(var0, var1);
            if (var8 != var10) {
               var0.dJ();
               var7.a(var0, var10);
            }
         }
      }
   }

   public static void a(as var0, j var1, com.corrodinggames.rts.gameFramework.j.as var2) {
      l var3 = var1.x;
      boolean var4 = var0 != var3.cL;
      if (!var4) {
         var2.a(true);
      } else {
         var2.a(false);
         short var5 = 0;

         for (String var7 : t.keySet()) {
            at var8 = (at)t.get(var7);
            double var9 = var8.a(var1, var3.cL);
            double var11 = var8.a(var1, var0);
            if (var9 != var11) {
               var5++;
            }
         }

         var2.a(var5);
         int var14 = 0;

         for (String var16 : t.keySet()) {
            at var17 = (at)t.get(var16);
            double var10 = var17.a(var1, var3.cL);
            double var12 = var17.a(var1, var0);
            if (var10 != var12) {
               if (var5 < ++var14) {
                  throw new IOException("numberOfChangedFields>fieldsWritten: " + var5 + ">" + var14);
               }

               var2.a((short)var17.a);
               var2.a(var12);
               var2.a(var10);
            }
         }
      }
   }

   public static void a(j var0, com.corrodinggames.rts.gameFramework.j.k var1, int var2) {
      l var3 = var0.x;
      boolean var4 = var1.e();
      if (!var4) {
         short var5 = var1.v();

         for (int var6 = 0; var6 < var5; var6++) {
            short var7 = var1.v();
            double var8 = var1.h();
            double var10 = var1.h();
            at var12 = a(var7);
            if (var12 == null) {
               throw new IOException("Field " + var7 + " doesn't exist");
            }

            var0.dJ();
            var12.a(var0, var8);
         }
      }
   }

   public static at[] a(com.corrodinggames.rts.gameFramework.utility.ab var0, String var1, String var2, at[] var3) {
      String var4 = var0.b(var1, var2, (String)null);

      try {
         return a(var4, var3);
      } catch (RuntimeException var6) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": " + var6.getMessage(), var6);
      }
   }

   public static at[] a(String var0, at[] var1) {
      if (var0 == null) {
         return var1;
      }

      ArrayList var2 = new ArrayList();

      for (String var6 : com.corrodinggames.rts.gameFramework.f.c(var0, ',')) {
         var6 = var6.trim();
         var6 = var6.toLowerCase(Locale.ROOT);
         at var7 = (at)t.get(var6);
         if (var2.contains(var7)) {
            throw new RuntimeException("Value: " + var6 + " is repeated");
         }

         if (var7 == null) {
            String var8 = "";

            for (String var10 : t.keySet()) {
               if (!var8.equals("")) {
                  var8 = var8 + ", ";
               }

               var8 = var8 + var10;
            }

            throw new RuntimeException("Unknown value: " + var6 + " (Expected: " + com.corrodinggames.rts.gameFramework.f.b(var8, 100) + ")");
         }

         var2.add(var7);
      }

      return var2.toArray(new at[0]);
   }

   static {
      a(s, new as$1(s.size(), "mass"));
      a(s, new as$12(s.size(), "maxenergy"));
      a(s, new as$13(s.size(), "energy"));
      a(s, new as$14(s.size(), "maxhp"));
      a(s, new as$15(s.size(), "hp"));
      a(s, new as$16(s.size(), "maxshield"));
      a(s, new as$17(s.size(), "shield"));
      a(s, new as$18(s.size(), "shieldregen"));
      a(s, new as$19(s.size(), "armour"));
      a(s, new as$2(s.size(), "maxattackrange"));
      a(s, new as$3(s.size(), "shootdelaymultiplier"));
      a(s, new as$4(s.size(), "shootdamagemultiplier"));
      a(s, new as$5(s.size(), "movespeed"));
      a(s, new as$6(s.size(), "maxturnspeed"));
      a(s, new as$7(s.size(), "fogofwarsightrange"));
      a(s, new as$8(s.size(), "nanorange"));
      a(s, new as$9(s.size(), "selfregenrate"));
      a(s, new as$10(s.size(), "targetHeight"));
      a(s, new as$11(s.size(), "nanoFactorySpeed"));

      for (String var1 : s.keySet()) {
         if (!var1.equals(var1.toLowerCase(Locale.ROOT))) {
            throw new RuntimeException(var1);
         }

         at var2 = (at)s.get(var1);
         if (!var2.b()) {
            t.put(var1, var2);
         }
      }
   }
}

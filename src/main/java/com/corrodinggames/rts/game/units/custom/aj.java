package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBooleanLoader;
import java.util.ArrayList;

public class aj {
   public static final aj a = a("");
   public ak[] b;
   public bc[] c;
   public String d;
   public int e = -1;
   public String f;
   public String g;
   l h;

   public static aj a(String var0) {
      aj var1 = new aj();
      ArrayList var2 = new ArrayList();
      bc var3 = new bc();
      var3.a = null;
      var3.b = var0;
      var2.add(var3);
      var1.c = var2.toArray(new bc[0]);
      var1.a();
      return var1;
   }

   public static aj a(bb var0) {
      if (var0 == null) {
         return null;
      }

      aj var1 = new aj();
      var1.h = l.b;
      var1.c = var0.b;
      var1.f = var0.e;
      if (var1.c != null) {
         for (bc var5 : var1.c) {
            if (var5.b != null && var5.b.contains("%{")) {
            }
         }
      }

      var1.c();
      return var1;
   }

   public aj() {
   }

   public aj(l var1, bb var2) {
      this.h = var1;
      this.c = var2.b;
      this.f = var2.e;
      if (this.c != null) {
         for (bc var6 : this.c) {
            if (var6.b != null && var6.b.contains("%{")) {
               this.a(var6.b, true);
            }
         }
      }

      this.a();
   }

   public void a() {
      this.a(true);
   }

   public void a(boolean var1) {
      this.c();
      if (this.d != null && this.d.contains("%{")) {
         this.b = this.a(this.d, var1);
      } else {
         this.b = null;
      }
   }

   public ak[] a(String var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      int var4 = 0;
      boolean var5 = false;

      while (true) {
         if (!var5) {
            int var11 = var1.indexOf("%{", var4);
            if (var11 == -1) {
               String var13 = var1.substring(var4, var1.length());
               if (!var13.equals("")) {
                  var3.add(new ar(var13));
               }
               break;
            }

            String var12 = var1.substring(var4, var11);
            if (!var12.equals("")) {
               var3.add(new ar(var12));
            }

            var5 = true;
            var4 = var11 + 2;
         } else {
            int var6 = var1.indexOf("}", var4);
            if (var6 == -1) {
               var3.add(new ar("< %{ NOT CLOSED >"));
               break;
            }

            String var7 = var1.substring(var4, var6);

            try {
               LogicBoolean var8 = LogicBooleanLoader.parseBooleanBlock(this.h, var7, false);
               var3.add(aq.a(var8));
            } catch (RuntimeException var10) {
               String var9 = "Error: " + var10.getMessage() + ", [parsing: '" + var7 + "']";
               this.g = var9;
               var3.add(new ar("Error:< " + var9 + " >"));
               if (var2) {
                  throw var10;
               }
            }

            var4 = var6 + 1;
            var5 = false;
         }
      }

      return var3.toArray(new ak[0]);
   }

   public String a(com.corrodinggames.rts.game.units.am var1) {
      if (!(var1 instanceof com.corrodinggames.rts.game.units.y)) {
         return "<No unit>:" + this.d;
      }

      com.corrodinggames.rts.game.units.y var2 = (com.corrodinggames.rts.game.units.y)var1;
      StringBuffer var3 = new StringBuffer();

      for (ak var7 : this.b) {
         var3.append(var7.a(var2));
      }

      return var3.toString();
   }

   public String b(com.corrodinggames.rts.game.units.am var1) {
      if (this.e == com.corrodinggames.rts.gameFramework.h.a.c) {
         return this.b != null ? this.a(var1) : this.d;
      }

      this.a(false);
      return this.b != null ? this.a(var1) : this.d;
   }

   public String b() {
      if (this.e == com.corrodinggames.rts.gameFramework.h.a.c) {
         return this.d;
      }

      this.a(false);
      return this.d;
   }

   public void c() {
      if (this.f != null) {
         this.e = com.corrodinggames.rts.gameFramework.h.a.c;
         this.d = com.corrodinggames.rts.gameFramework.h.a.a(this.f);
      } else {
         String var1 = com.corrodinggames.rts.gameFramework.h.a.c();

         for (bc var5 : this.c) {
            if (var1.equals(var5.a)) {
               this.e = com.corrodinggames.rts.gameFramework.h.a.c;
               this.d = var5.b;
               return;
            }
         }

         for (bc var9 : this.c) {
            if (var9.a == null) {
               this.e = com.corrodinggames.rts.gameFramework.h.a.c;
               this.d = var9.b;
               return;
            }
         }

         this.e = com.corrodinggames.rts.gameFramework.h.a.c;
         this.d = "<NO DEFAULT TEXT FOUND>";
      }
   }
}

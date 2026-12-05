package com.corrodinggames.rts.game.units.custom;

import java.util.ArrayList;

public class bb {
   public static final bb a = a("");
   public bc[] b;
   public String c;
   public int d = -1;
   public String e;

   public static bb a(String var0) {
      bb var1 = new bb();
      ArrayList var2 = new ArrayList();
      bc var3 = new bc();
      var3.a = null;
      var3.b = var0;
      var2.add(var3);
      var1.b = var2.toArray(new bc[0]);
      var1.b();
      return var1;
   }

   public static bb b(String var0) {
      bb var1 = new bb();
      var1.e = var0;
      var1.b();
      return var1;
   }

   public bb() {
   }

   public bb(bc[] var1) {
      this.b = var1;
   }

   public boolean a() {
      if (this.b != null) {
         for (bc var4 : this.b) {
            if (var4.b != null && !"".equals(var4.b)) {
               return false;
            }
         }
      }

      return true;
   }

   public void a(String var1, String var2) {
      if (this.b != null) {
         for (bc var6 : this.b) {
            var6.a(var1, var2);
         }
      } else {
         com.corrodinggames.rts.gameFramework.l.b("LocaleString: replaceAll with null strings");
      }

      this.d = -1;
   }

   public String b() {
      if (this.d == com.corrodinggames.rts.gameFramework.h.a.c) {
         return this.c;
      }

      if (this.e != null) {
         this.d = com.corrodinggames.rts.gameFramework.h.a.c;
         this.c = com.corrodinggames.rts.gameFramework.h.a.a(this.e);
         return this.c;
      }

      String var1 = com.corrodinggames.rts.gameFramework.h.a.c();

      for (bc var5 : this.b) {
         if (var1.equals(var5.a)) {
            this.d = com.corrodinggames.rts.gameFramework.h.a.c;
            this.c = var5.b;
            return this.c;
         }
      }

      for (bc var9 : this.b) {
         if (var9.a == null) {
            this.d = com.corrodinggames.rts.gameFramework.h.a.c;
            this.c = var9.b;
            return this.c;
         }
      }

      this.d = com.corrodinggames.rts.gameFramework.h.a.c;
      this.c = "<NO DEFAULT TEXT FOUND>";
      return this.c;
   }
}

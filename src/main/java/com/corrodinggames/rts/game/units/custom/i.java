package com.corrodinggames.rts.game.units.custom;

public class i {
   public com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();

   public i() {
   }

   public i(h var1) {
      if (var1 != null) {
         for (g var5 : var1.a) {
            this.a.add(var5);
         }
      }
   }

   public boolean a(h var1) {
      if (var1 == null) {
         return false;
      }

      boolean var2 = false;

      for (g var6 : var1.a) {
         if (this.a(var6)) {
            var2 = true;
         }
      }

      return var2;
   }

   public boolean a(g var1) {
      if (!this.a.contains(var1)) {
         this.a.add(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean b(h var1) {
      if (var1 == null) {
         return false;
      }

      boolean var2 = false;

      for (g var6 : var1.a) {
         if (this.a.remove(var6)) {
            var2 = true;
         }
      }

      return var2;
   }

   public h a() {
      return this.a.size() == 0 ? g.d : new h((g[])this.a.toArray(g.c));
   }
}

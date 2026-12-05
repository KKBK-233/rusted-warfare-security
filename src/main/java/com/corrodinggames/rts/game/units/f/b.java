package com.corrodinggames.rts.game.units.f;

import com.corrodinggames.rts.game.units.am;

public final class b {
   public static final am[] a = new am[0];
   public int b;
   transient am[] c = a;

   public boolean a(am var1) {
      am[] var2 = this.c;
      int var3 = this.b;
      if (var3 == var2.length) {
         am[] var4 = new am[var3 + (var3 < 6 ? 12 : var3 >> 1)];
         System.arraycopy(var2, 0, var4, 0, var3);
         var2 = var4;
         this.c = var4;
      }

      var2[var3] = var1;
      this.b = var3 + 1;
      return true;
   }

   public boolean b(am var1) {
      am[] var2 = this.c;
      int var3 = this.b;
      if (var1 != null) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (var1.equals(var2[var4])) {
               int var10001 = var4 + 1;
               var3--;
               System.arraycopy(var2, var10001, var2, var4, var3 - var4);
               var2[var3] = null;
               this.b = var3;
               return true;
            }
         }
      } else {
         for (int var7 = 0; var7 < var3; var7++) {
            if (var2[var7] == null) {
               int var8 = var7 + 1;
               var3--;
               System.arraycopy(var2, var8, var2, var7, var3 - var7);
               var2[var3] = null;
               this.b = var3;
               return true;
            }
         }
      }

      return false;
   }

   public final am[] a() {
      return this.c;
   }
}

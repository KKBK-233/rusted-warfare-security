package com.corrodinggames.rts.gameFramework.n;

public enum e {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h,
   i,
   j,
   k;

   e() {
   }

   public abstract String a();

   public static e a(String var0) {
      for (e var4 : values()) {
         if (var4.a().equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return null;
   }
}

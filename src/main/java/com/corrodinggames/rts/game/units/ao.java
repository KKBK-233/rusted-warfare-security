package com.corrodinggames.rts.game.units;

import java.util.Locale;

public enum ao {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h;

   public static strictfp ao a(String var0, String var1) {
      try {
         return valueOf(var0.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var8) {
         String var3 = "";

         for (ao var7 : values()) {
            var3 = var3 + ", " + var7.toString();
         }

         throw new IllegalArgumentException("Unknown movement type:'" + var0 + "' possible type:" + var3 + " on key:" + var1);
      }
   }
}

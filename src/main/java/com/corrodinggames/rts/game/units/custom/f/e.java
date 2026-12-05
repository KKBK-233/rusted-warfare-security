package com.corrodinggames.rts.game.units.custom.f;

import com.corrodinggames.rts.game.units.custom.bo;

public class e {
   public static void a(String var0) {
      String var1 = var0;
      if (var1.length() == 0) {
         throw new bo("name cannot be empty");
      }

      if (var1.contains(" ")
         || var1.contains("}")
         || var1.contains("$")
         || var1.contains(".")
         || var1.contains("{")
         || var1.contains("-")
         || var1.contains("+")
         || var1.contains(":")
         || var1.contains("(")) {
         throw new bo("invalid character in name");
      }

      if (Character.isDigit(var1.charAt(0))) {
         throw new bo("name cannot start with a digit");
      }
   }
}

package com.corrodinggames.rts.gameFramework;

import java.util.ArrayList;

public class bi extends ArrayList {
   public strictfp int a(int var1) {
      if (this.isEmpty()) {
         return 0;
      }

      int var2 = ((bh)this.get(0)).b;

      for (bh var4 : this) {
         if (var4.a > var1) {
            return var2;
         }

         var2 = var4.b;
      }

      return var2;
   }
}

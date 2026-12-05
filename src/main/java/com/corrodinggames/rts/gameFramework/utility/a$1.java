package com.corrodinggames.rts.gameFramework.utility;

import java.util.Comparator;

final class a$1 implements Comparator {
   a$1(Thread var1) {
      this.a = var1;
   }

   public int a(Thread var1, Thread var2) {
      if (var1 == var2) {
         return 0;
      } else if (var1 == this.a) {
         return 1;
      } else {
         return var2 == this.a ? -1 : var2.getName().compareTo(var1.getName());
      }
   }
}

package com.corrodinggames.rts.gameFramework;

import java.util.Comparator;

class x implements Comparator {
   public strictfp int a(w var1, w var2) {
      if (var1.em > var2.em) {
         return 1;
      } else if (var1.em < var2.em) {
         return -1;
      } else if (var1.en > var2.en) {
         return 1;
      } else if (var1.en < var2.en) {
         return -1;
      } else if (var1.ep > var2.ep) {
         return 1;
      } else {
         return var1.ep < var2.ep ? -1 : 0;
      }
   }
}

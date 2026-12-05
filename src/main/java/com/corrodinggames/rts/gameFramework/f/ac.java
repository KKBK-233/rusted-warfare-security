package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.gameFramework.bj;

public enum ac {
   a("A", null),
   b("B", bj.a),
   c("C", bj.b),
   d("D", bj.c),
   e("E", bj.d);

   private final String f;
   private final bj g;

   ac(String var3, bj var4) {
      this.f = var3;
      this.g = var4;
   }

   public bj a() {
      return this.g;
   }
}

package com.corrodinggames.rts.gameFramework;

import java.util.ArrayList;

public class bm extends bo {
   public strictfp bm(ArrayList var1) {
      for (bo var3 : var1) {
         this.a = this.a + var3.a;
         this.b = this.b + var3.b;
         this.c = this.c + var3.c;
         this.d = this.d + var3.d;
         this.e = this.e + var3.e;
         this.f = this.f + var3.f;
         this.g = this.g + var3.g;
         this.h = this.h + var3.h;
         this.i = this.i + var3.i;
         this.j = Math.max(this.j, var3.j);
         this.k = this.k + var3.k;
         this.l.a(var3.l);
      }
   }
}

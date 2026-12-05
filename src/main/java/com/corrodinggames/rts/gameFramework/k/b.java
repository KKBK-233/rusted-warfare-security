package com.corrodinggames.rts.gameFramework.k;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class b implements Iterator {
   private int b;
   private int c;
   private int d;

   private b(a var1) {
      this.a = var1;
      this.b = this.a.b;
      this.c = -1;
      this.d = com.corrodinggames.rts.gameFramework.k.a.a(this.a);
   }

   @Override
   public boolean hasNext() {
      return this.b != 0;
   }

   public n a() {
      a var1 = this.a;
      int var2 = this.b;
      if (com.corrodinggames.rts.gameFramework.k.a.b(var1) != this.d) {
         throw new ConcurrentModificationException();
      }

      if (var2 == 0) {
         throw new NoSuchElementException();
      }

      this.b = var2 - 1;
      return var1.c[this.c = var1.b - var2];
   }

   @Override
   public void remove() {
      n[] var1 = this.a.c;
      int var2 = this.c;
      if (com.corrodinggames.rts.gameFramework.k.a.c(this.a) != this.d) {
         throw new ConcurrentModificationException();
      }

      if (var2 < 0) {
         throw new IllegalStateException();
      }

      System.arraycopy(var1, var2 + 1, var1, var2, this.b);
      var1[--this.a.b] = null;
      this.c = -1;
      this.d = com.corrodinggames.rts.gameFramework.k.a.d(this.a);
   }
}

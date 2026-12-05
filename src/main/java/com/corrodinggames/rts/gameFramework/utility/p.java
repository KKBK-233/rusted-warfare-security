package com.corrodinggames.rts.gameFramework.utility;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class p implements Iterator {
   private int b;
   private int c;
   private int d;

   private p(o var1) {
      this.a = var1;
      this.b = this.a.c;
      this.c = -1;
      this.d = o.a(this.a);
   }

   @Override
   public boolean hasNext() {
      return this.b != 0;
   }

   @Override
   public Object next() {
      o var1 = this.a;
      int var2 = this.b;
      if (o.b(var1) != this.d) {
         throw new ConcurrentModificationException();
      }

      if (var2 == 0) {
         throw new NoSuchElementException();
      }

      this.b = var2 - 1;
      return var1.d[this.c = var1.c - var2];
   }

   @Override
   public void remove() {
      Object[] var1 = this.a.d;
      int var2 = this.c;
      if (o.c(this.a) != this.d) {
         throw new ConcurrentModificationException();
      }

      if (var2 < 0) {
         throw new IllegalStateException();
      }

      System.arraycopy(var1, var2 + 1, var1, var2, this.b);
      var1[--this.a.c] = null;
      this.c = -1;
      this.d = o.d(this.a);
   }
}

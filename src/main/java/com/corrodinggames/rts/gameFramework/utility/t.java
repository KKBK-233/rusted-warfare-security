package com.corrodinggames.rts.gameFramework.utility;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class t implements Iterator {
   private int b;
   private int c;
   private int d;

   private t(s var1) {
      this.a = var1;
      this.b = this.a.b;
      this.c = -1;
      this.d = s.a(this.a);
   }

   @Override
   public boolean hasNext() {
      return this.b != 0;
   }

   public com.corrodinggames.rts.gameFramework.w a() {
      s var1 = this.a;
      int var2 = this.b;
      if (s.b(var1) != this.d) {
         throw new ConcurrentModificationException("on:" + this.a.d + " (modCount:" + s.c(this.a) + " expectedModCount:" + this.d + ")");
      }

      if (var2 == 0) {
         throw new NoSuchElementException();
      }

      this.b = var2 - 1;
      return var1.c[this.c = var1.b - var2];
   }

   @Override
   public void remove() {
      com.corrodinggames.rts.gameFramework.w[] var1 = this.a.c;
      int var2 = this.c;
      if (s.d(this.a) != this.d) {
         throw new ConcurrentModificationException("on:" + this.a.d + " (modCount:" + s.e(this.a) + " expectedModCount:" + this.d + ")");
      }

      if (var2 < 0) {
         throw new IllegalStateException();
      }

      System.arraycopy(var1, var2 + 1, var1, var2, this.b);
      var1[--this.a.b] = null;
      this.c = -1;
      this.d = s.f(this.a);
   }
}

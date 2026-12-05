package com.corrodinggames.rts.gameFramework.utility;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class h implements Iterator {
   private int b;
   private int c;
   private int d;

   private h(g var1) {
      this.a = var1;
      this.b = g.a(this.a);
      this.c = g.b(this.a);
      this.d = -1;
   }

   @Override
   public boolean hasNext() {
      return this.b != this.c;
   }

   @Override
   public Object next() {
      if (this.b == this.c) {
         throw new NoSuchElementException();
      } else {
         Object var1 = g.c(this.a)[this.b];
         if (g.b(this.a) == this.c && var1 != null) {
            this.d = this.b;
            this.b = this.b + 1 & g.c(this.a).length - 1;
            return var1;
         } else {
            throw new ConcurrentModificationException();
         }
      }
   }

   @Override
   public void remove() {
      if (this.d < 0) {
         throw new IllegalStateException();
      }

      if (g.a(this.a, this.d)) {
         this.b = this.b - 1 & g.c(this.a).length - 1;
         this.c = g.b(this.a);
      }

      this.d = -1;
   }
}

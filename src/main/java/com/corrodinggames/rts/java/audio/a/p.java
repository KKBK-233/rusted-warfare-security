package com.corrodinggames.rts.java.audio.a;

import java.util.NoSuchElementException;

public class p extends r {
   q a = new q();

   public p(o var1) {
      super(var1);
   }

   public q a() {
      if (!this.b) {
         throw new NoSuchElementException();
      }

      if (!this.f) {
         throw new c("#iterator() cannot be used nested.");
      }

      Object[] var1 = this.c.b;
      this.a.a = var1[this.d];
      this.a.b = this.c.c[this.d];
      this.e = this.d;
      this.d();
      return this.a;
   }

   @Override
   public boolean hasNext() {
      if (!this.f) {
         throw new c("#iterator() cannot be used nested.");
      } else {
         return this.b;
      }
   }

   public p b() {
      return this;
   }
}

package com.corrodinggames.rts.gameFramework.d;

public enum h {
   a,
   b,
   c,
   d,
   e;

   public boolean a(h var1) {
      return var1 == null ? true : this.ordinal() < var1.ordinal();
   }
}

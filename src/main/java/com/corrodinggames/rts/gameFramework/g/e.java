package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.n;

public class e extends d {
   private final n a;

   public e(n var1) {
      this.a = var1;
   }

   @Override
   public boolean a() {
      return false;
   }

   @Override
   public String b() {
      return this.a.v == null ? "" : this.a.v;
   }

   @Override
   public int c() {
      return this.a.K();
   }

   @Override
   public int d() {
      return -1;
   }

   @Override
   public int a(f var1) {
      return var1.a(this.a);
   }
}

package com.corrodinggames.rts.gameFramework.j;

final class ad$2 extends w {
   strictfp ad$2(Object var1) {
      this.d = var1;
   }

   @Override
   public strictfp void a(String var1) {
      super.a(var1);
      synchronized (this.d) {
         this.d.notify();
      }
   }

   @Override
   public strictfp void a(String var1, x var2, Exception var3) {
      super.a(var1, var2, var3);
      synchronized (this.d) {
         this.d.notify();
      }
   }
}

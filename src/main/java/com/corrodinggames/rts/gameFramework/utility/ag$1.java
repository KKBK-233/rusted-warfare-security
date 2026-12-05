package com.corrodinggames.rts.gameFramework.utility;

final class ag$1 implements Runnable {
   ag$1(String var1, ah var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void run() {
      try {
         Thread.sleep(1500L);
      } catch (InterruptedException var2) {
         var2.printStackTrace();
      }

      com.corrodinggames.rts.gameFramework.l.e("Running delayed close of zip: " + this.a);
      this.b.a();
   }
}

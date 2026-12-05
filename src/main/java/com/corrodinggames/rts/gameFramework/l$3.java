package com.corrodinggames.rts.gameFramework;

class l$3 extends Thread {
   strictfp l$3(l var1) {
      this.a = var1;
   }

   @Override
   public strictfp void run() {
      try {
         sleep(3000L);
      } catch (InterruptedException var2) {
      }

      this.a.ab();
   }
}

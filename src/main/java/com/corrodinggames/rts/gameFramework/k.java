package com.corrodinggames.rts.gameFramework;

class k extends Thread {
   boolean a = true;

   @Override
   public void run() {
      for (; this.a; j.b()) {
         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var2) {
         }
      }
   }
}

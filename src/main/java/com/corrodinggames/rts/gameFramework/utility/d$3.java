package com.corrodinggames.rts.gameFramework.utility;

class d$3 implements Runnable {
   d$3(d var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      d.a(this.a, (d.a(this.a) + 1) % Integer.MAX_VALUE);
   }
}

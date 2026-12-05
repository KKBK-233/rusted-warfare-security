package com.corrodinggames.rts.appFramework;

class g$1 implements Runnable {
   g$1(g var1, int var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l.e("inner selectMenuOption: " + this.a);
      this.b.d(this.a);
   }
}

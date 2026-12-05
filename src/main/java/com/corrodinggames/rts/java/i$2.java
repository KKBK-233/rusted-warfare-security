package com.corrodinggames.rts.java;

class i$2 implements Runnable {
   i$2(i var1, String var2, String var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l.e("slick messageBox:" + this.a);
      this.c.a.p.b(this.b, this.a);
   }
}

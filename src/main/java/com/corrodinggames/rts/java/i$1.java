package com.corrodinggames.rts.java;

class i$1 implements Runnable {
   i$1(i var1, String var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l.e("slick post-alert:" + this.a);
      this.b.a.p.b("", this.a);
   }
}

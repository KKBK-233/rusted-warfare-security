package com.corrodinggames.rts.java;

class Main$4 implements Runnable {
   Main$4(Main var1, int var2, String var3, String var4, com.corrodinggames.rts.gameFramework.j.c var5) {
      this.e = var1;
      this.a = var2;
      this.b = var3;
      this.c = var4;
      this.d = var5;
   }

   @Override
   public void run() {
      this.e.p.c.getRoot().receiveChatMessage(this.a, this.b, this.c, this.d);
   }
}

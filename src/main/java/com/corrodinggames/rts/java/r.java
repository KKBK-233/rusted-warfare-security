package com.corrodinggames.rts.java;

public class r extends Thread {
   public r(o var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l.aq();

      try {
         while (true) {
            p var1 = (p)this.a.b.take();
            var1.a();
            this.a.c.a(var1);
         }
      } catch (InterruptedException var2) {
      }
   }
}

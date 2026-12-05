package com.corrodinggames.rts.gameFramework;

class au extends Thread {
   au(am var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      while (true) {
         float var1 = 1.0F;
         synchronized (this.a.c) {
            this.a.g = true;
            if (!this.a.f) {
               try {
                  this.a.c.wait(am.a.e());
               } catch (InterruptedException var7) {
               }
            }

            this.a.f = false;
            var1 = this.a.d;
         }

         synchronized (this.a.b) {
            if (!this.a.b(var1)) {
               return;
            }
         }
      }
   }
}

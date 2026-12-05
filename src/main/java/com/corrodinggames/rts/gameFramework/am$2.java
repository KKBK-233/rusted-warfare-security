package com.corrodinggames.rts.gameFramework;

class am$2 extends Thread {
   am$2(am var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      synchronized (this.a.b) {
         if (this.a.l) {
            this.a.k.b();
            if (!this.a.C) {
               this.a.k.a(this.a.a(), this.a.a());
            }
         }

         if (this.a.B) {
            this.a.A.b();
         }
      }
   }
}

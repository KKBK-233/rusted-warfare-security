package a.a;

import java.io.IOException;

class n implements Runnable {
   private n(h var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      synchronized (h.g(this.a)) {
         for (a.a.a.h var3 : h.g(this.a)) {
            try {
               h.c(this.a, var3);
            } catch (IOException var6) {
               var6.printStackTrace();
            }
         }
      }
   }
}

package a.a;

import java.io.IOException;

class l implements Runnable {
   private l(h var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      synchronized (h.g(this.a)) {
         if (h.g(this.a).isEmpty()) {
            try {
               h.b(this.a, new a.a.a.e(h.h(this.a).a()));
            } catch (IOException var4) {
               if (h.h()) {
                  var4.printStackTrace();
               }
            }
         }
      }
   }
}

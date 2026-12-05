package com.corrodinggames.rts.gameFramework.c;

import com.corrodinggames.rts.gameFramework.l;

class c implements Runnable {
   c(a var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      l var1 = l.B();
      if (this.a.f) {
         this.a.f = false;
      } else {
         if (com.corrodinggames.rts.gameFramework.c.a.c) {
            if (var1.bL == null) {
               return;
            }

            var1.bN.F = true;
            if (!var1.bN.j()) {
               com.corrodinggames.rts.gameFramework.c.a.e++;
            }

            if (com.corrodinggames.rts.gameFramework.c.a.e > 5.0F) {
               com.corrodinggames.rts.gameFramework.c.a.e = 0.0F;
               System.gc();
               System.gc();
               var1.bN.e();
            }
         }

         if (com.corrodinggames.rts.gameFramework.c.a.d && var1.bL != null) {
            var1.bL.g();
         }
      }
   }
}

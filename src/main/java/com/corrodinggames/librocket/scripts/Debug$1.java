package com.corrodinggames.librocket.scripts;

import com.corrodinggames.rts.gameFramework.j.c;

class Debug$1 implements Runnable {
   Debug$1(Debug var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      for (c var2 : this.this$0.backgroundClientConnections) {
         ;
      }
   }
}

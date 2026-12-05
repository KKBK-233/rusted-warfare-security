package com.corrodinggames.rts.gameFramework;

import android.util.Log;

class am$1 extends Thread {
   am$1(am var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      if (this.a.j) {
         Log.a("RustedWarfare", "Music:pause() unsynchronized");
         this.a.g();
      } else {
         synchronized (this.a.b) {
            Log.a("RustedWarfare", "Music:pause() synchronized");
            this.a.g();
         }
      }
   }
}

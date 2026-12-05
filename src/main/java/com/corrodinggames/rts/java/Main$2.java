package com.corrodinggames.rts.java;

import android.os.Looper;
import java.util.concurrent.Semaphore;

class Main$2 implements Runnable {
   Main$2(Main var1, Semaphore var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l.aq();
      Looper.a();
      this.a.release(1);
      Looper.c();
   }
}

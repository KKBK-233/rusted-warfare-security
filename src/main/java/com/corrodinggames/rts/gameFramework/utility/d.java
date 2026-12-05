package com.corrodinggames.rts.gameFramework.utility;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

public class d extends Thread {
   private static final e a = new d$1();
   private static final f b = new d$2();
   private e c = a;
   private f d = b;
   private final Handler e = new Handler(Looper.b());
   private final int f;
   private String g = "";
   private boolean h = false;
   private boolean i = false;
   private volatile int j = 0;
   private final Runnable k = new d$3(this);

   public d() {
      this(5000);
   }

   public d(int var1) {
      this.f = var1;
   }

   public d a(e var1) {
      if (var1 == null) {
         this.c = a;
      } else {
         this.c = var1;
      }

      return this;
   }

   @Override
   public void run() {
      this.setName("|ANR-WatchDog|");
      int var2 = -1;

      while (!this.isInterrupted()) {
         int var1 = this.j;
         this.e.a(this.k);

         try {
            Thread.sleep(this.f);
         } catch (InterruptedException var4) {
            this.d.a(var4);
            return;
         }

         if (this.j == var1) {
            if (this.i || !Debug.isDebuggerConnected()) {
               a var3;
               if (this.g != null) {
                  var3 = com.corrodinggames.rts.gameFramework.utility.a.a(this.g, this.h);
               } else {
                  var3 = com.corrodinggames.rts.gameFramework.utility.a.a();
               }

               this.c.a(var3);
               return;
            }

            if (this.j != var2) {
               Log.c("ANRWatchdog", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
            }

            var2 = this.j;
         }
      }
   }
}

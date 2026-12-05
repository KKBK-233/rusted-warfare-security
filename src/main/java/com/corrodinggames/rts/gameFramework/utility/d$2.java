package com.corrodinggames.rts.gameFramework.utility;

import android.util.Log;

final class d$2 implements f {
   @Override
   public void a(InterruptedException var1) {
      Log.c("ANRWatchdog", "Interrupted: " + var1.getMessage());
   }
}

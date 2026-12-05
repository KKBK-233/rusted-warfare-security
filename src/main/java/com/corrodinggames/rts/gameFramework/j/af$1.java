package com.corrodinggames.rts.gameFramework.j;

import java.util.TimerTask;

class af$1 extends TimerTask {
   strictfp af$1(af var1) {
      this.a = var1;
   }

   @Override
   public strictfp void run() {
      if (!this.a.d.C) {
         this.a.a();
      }
   }
}

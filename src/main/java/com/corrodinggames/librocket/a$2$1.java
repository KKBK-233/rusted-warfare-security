package com.corrodinggames.librocket;

import com.corrodinggames.librocket.scripts.Root;
import com.corrodinggames.rts.gameFramework.l;

class a$2$1 implements Runnable {
   a$2$1(a$2 var1, Root var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public void run() {
      if (this.b.a.a) {
         l.b("AskPasswordCallBack already called");
      } else {
         this.b.a.a = true;
         String var1 = this.a.getPopupText();
         this.a.closeAlertOnly();
         this.b.c.a(var1);
      }
   }
}

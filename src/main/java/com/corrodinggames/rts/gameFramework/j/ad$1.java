package com.corrodinggames.rts.gameFramework.j;

final class ad$1 extends ae {
   strictfp ad$1(Object var1) {
      this.a = var1;
   }

   @Override
   public strictfp void a(String var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.gameFramework.l.e("Entered password");
      if (var2.bX.C) {
         com.corrodinggames.rts.gameFramework.l.a("Cannot enter a password when we are a server");
      } else {
         var2.bX.n = var1;
      }

      synchronized (this.a) {
         this.a.notify();
      }
   }

   @Override
   public strictfp void a() {
      synchronized (this.a) {
         this.a.notify();
      }
   }
}

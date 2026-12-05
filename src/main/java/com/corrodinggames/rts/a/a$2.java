package com.corrodinggames.rts.a;

import com.corrodinggames.librocket.scripts.ScriptEngine;

final class a$2 extends c {
   strictfp a$2(ScriptEngine var1, String var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public strictfp void run() {
      try {
         ScriptEngine.inDebugScript = true;
         this.c = this.a.processArg(this.b);
      } finally {
         ScriptEngine.inDebugScript = false;
      }
   }
}

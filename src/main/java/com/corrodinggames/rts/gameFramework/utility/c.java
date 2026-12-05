package com.corrodinggames.rts.gameFramework.utility;

class c extends Throwable {
   private c(b var1, c var2) {
      super(b.a(var1), var2);
      this.a = var1;
   }

   @Override
   public Throwable fillInStackTrace() {
      this.setStackTrace(b.b(this.a));
      return this;
   }
}

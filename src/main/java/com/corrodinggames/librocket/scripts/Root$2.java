package com.corrodinggames.librocket.scripts;

class Root$2 implements Runnable {
   Root$2(Root var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      ScriptEngine.getInstance().addScriptToQueue("joinServerCallback();");
   }
}

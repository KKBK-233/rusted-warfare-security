package com.corrodinggames.librocket.scripts;

class Multiplayer$1 implements Runnable {
   Multiplayer$1(Multiplayer var1, String var2) {
      this.this$0 = var1;
      this.val$teamIdString = var2;
   }

   @Override
   public void run() {
      this.this$0.showPlayerConfigNow(this.val$teamIdString);
   }
}

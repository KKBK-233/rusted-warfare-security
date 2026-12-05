package com.corrodinggames.librocket.scripts;

import com.corrodinggames.rts.gameFramework.l;

class Root$10 implements Runnable {
   Root$10(Root var1, l var2, String var3) {
      this.this$0 = var1;
      this.val$game = var2;
      this.val$replayName = var3;
   }

   @Override
   public void run() {
      this.val$game.cb.e(this.val$replayName);
      this.this$0.closePopup();
      this.this$0.showMaps();
   }
}

package com.corrodinggames.librocket.scripts;

import com.corrodinggames.rts.gameFramework.l;

class Root$8 implements Runnable {
   Root$8(Root var1, l var2, String var3) {
      this.this$0 = var1;
      this.val$game = var2;
      this.val$saveName = var3;
   }

   @Override
   public void run() {
      this.val$game.ca.b(this.val$saveName);
      this.this$0.closePopup();
      this.this$0.showMaps();
   }
}

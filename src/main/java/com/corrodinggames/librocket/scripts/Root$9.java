package com.corrodinggames.librocket.scripts;

import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.l.a;
import java.io.File;

class Root$9 implements Runnable {
   Root$9(Root var1, l var2, String var3) {
      this.this$0 = var1;
      this.val$game = var2;
      this.val$replayName = var3;
   }

   @Override
   public void run() {
      this.this$0.closePopup();
      File var1 = this.val$game.cb.a(this.val$replayName, false);
      a.a(var1);
   }
}

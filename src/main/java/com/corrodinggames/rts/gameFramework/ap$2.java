package com.corrodinggames.rts.gameFramework;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnPreparedListener;

class ap$2 implements OnPreparedListener {
   ap$2(ap var1) {
      this.a = var1;
   }

   public void onPrepared(MediaPlayer var1) {
      var1.start();
   }
}

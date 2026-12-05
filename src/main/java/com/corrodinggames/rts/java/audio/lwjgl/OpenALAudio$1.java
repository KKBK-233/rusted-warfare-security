package com.corrodinggames.rts.java.audio.lwjgl;

import com.corrodinggames.rts.java.audio.AudioDevice;

class OpenALAudio$1 implements AudioDevice {
   OpenALAudio$1(OpenALAudio var1, boolean var2) {
      this.this$0 = var1;
      this.val$isMono = var2;
   }

   @Override
   public void writeSamples(float[] var1, int var2, int var3) {
   }

   @Override
   public void writeSamples(short[] var1, int var2, int var3) {
   }

   @Override
   public void setVolume(float var1) {
   }

   @Override
   public boolean isMono() {
      return this.val$isMono;
   }

   @Override
   public int getLatency() {
      return 0;
   }

   @Override
   public void dispose() {
   }
}

package com.corrodinggames.rts.java.audio.lwjgl;

import com.corrodinggames.rts.java.audio.a.a;
import com.corrodinggames.rts.java.audio.a.s;

public class Ogg$Music extends OpenALMusic {
   private OggInputStream input;
   private OggInputStream previousInput;

   public Ogg$Music(OpenALAudio var1, a var2) {
      super(var1, var2);
      if (!var1.noDevice) {
         this.input = new OggInputStream(var2.a());
         this.setup(this.input.getChannels(), this.input.getSampleRate());
      }
   }

   @Override
   public int read(byte[] var1) {
      if (this.input == null) {
         this.input = new OggInputStream(this.file.a(), this.previousInput);
         this.setup(this.input.getChannels(), this.input.getSampleRate());
         this.previousInput = null;
      }

      return this.input.read(var1);
   }

   @Override
   public void reset() {
      s.a(this.input);
      this.previousInput = null;
      this.input = null;
   }

   @Override
   protected void loop() {
      s.a(this.input);
      this.previousInput = this.input;
      this.input = null;
   }
}

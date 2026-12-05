package com.corrodinggames.rts.java.audio.lwjgl;

import com.corrodinggames.rts.gameFramework.br;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.java.audio.a.a;
import com.corrodinggames.rts.java.audio.a.s;
import java.io.IOException;

public class Ogg$MusicWithThreadedLoader extends OpenALMusic {
   private OggInputStream input;
   private OggInputStream previousInput;
   ThreadedWrappingAudioInputStream backgroundInput;

   public Ogg$MusicWithThreadedLoader(OpenALAudio var1, a var2) {
      super(var1, var2);
      if (!var1.noDevice) {
         this.input = new OggInputStream(var2.a());
         this.setup(this.input.getChannels(), this.input.getSampleRate());
         this.backgroundInput = new ThreadedWrappingAudioInputStream(this.input);
      }
   }

   @Override
   public int read(byte[] var1) {
      if (this.input == null) {
         this.input = new OggInputStream(this.file.a(), this.previousInput);
         this.setup(this.input.getChannels(), this.input.getSampleRate());
         this.previousInput = null;
         this.backgroundInput = new ThreadedWrappingAudioInputStream(this.input);
      }

      long var2 = br.a();
      int var4 = this.backgroundInput.read(var1);
      double var5 = br.a(var2);
      if (var5 > 0.5) {
         l.e("ogg read took:" + br.a(var5));
      }

      return var4;
   }

   @Override
   public void backgroundUpdate() {
      try {
         if (this.input != null && this.backgroundInput != null) {
            this.backgroundInput.backgroundFillBuffer();
         }
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   @Override
   public void reset() {
      s.a(this.input);
      this.previousInput = null;
      this.input = null;
      this.backgroundInput.close();
   }

   @Override
   protected void loop() {
      s.a(this.input);
      this.previousInput = this.input;
      this.input = null;
      this.backgroundInput.close();
   }
}

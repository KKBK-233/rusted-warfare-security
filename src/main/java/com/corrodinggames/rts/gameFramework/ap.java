package com.corrodinggames.rts.gameFramework;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ap extends as {
   MediaPlayer a;
   ao b;
   an c;

   public ap(an var1) {
      this.c = var1;
      Object var2 = null;
      if (var1.b.size() == 0) {
         throw new RuntimeException("Music player pool empty");
      }

      var2 = (MediaPlayer)var1.b.remove(0);
      var1.c.add(this);
      this.a = (MediaPlayer)var2;
   }

   @Override
   public void a(ar var1) {
      this.b = (ao)var1;
   }

   @Override
   public void a(boolean var1) {
      try {
         MediaPlayer var2 = this.a;
         var2.reset();
         AssetFileDescriptor var3 = null;
         if (this.b.b.startsWith("music")) {
            String var4 = com.corrodinggames.rts.gameFramework.e.a.e(this.b.b);

            try {
               var3 = this.c.e.w.d().b(var4);
            } catch (IOException var21) {
               throw new RuntimeException(var21);
            }

            var2.setDataSource(var3.getFileDescriptor(), var3.getStartOffset(), var3.getLength());
         } else {
            String var23 = com.corrodinggames.rts.gameFramework.e.a.e(this.b.b);
            if (com.corrodinggames.rts.gameFramework.utility.ae.a(var23) == null) {
               var2.setDataSource(var23);
            } else {
               com.corrodinggames.rts.gameFramework.utility.j var5 = com.corrodinggames.rts.gameFramework.e.a.k(var23);
               if (var5 == null) {
                  throw new RuntimeException("openAssetSteam() null for '" + var23 + "'");
               }

               File var6 = com.corrodinggames.rts.gameFramework.e.a.a(this.c.e.w, "music", "ogg");
               l.e("Temp file needed for this music from zipped/abstract mod file");

               try {
                  FileOutputStream var7 = new FileOutputStream(var6);
                  f.a(var5, var7);
                  var7.close();
                  var5.close();
                  FileInputStream var8 = new FileInputStream(var6);

                  try {
                     var2.setDataSource(var8.getFD(), 0L, var8.available());
                  } finally {
                     var8.close();
                  }
               } finally {
                  var6.delete();
               }
            }
         }

         if (var1) {
            var2.setLooping(true);
         }

         var2.setVolume(0.0F, 0.0F);
         var2.setOnInfoListener(new ap$1(this));
         var2.setOnPreparedListener(new ap$2(this));
         var2.prepareAsync();
         if (var3 != null) {
            var3.close();
         }
      } catch (Exception var22) {
         throw new RuntimeException(var22);
      }
   }

   @Override
   public void a() {
      this.a.pause();
   }

   @Override
   public void b() {
      this.a.start();
   }

   @Override
   public boolean c() {
      return this.a.isPlaying();
   }

   @Override
   public void d() {
      if (this.a != null) {
         this.a.stop();
      }
   }

   @Override
   public void e() {
      if (this.a != null) {
         this.a.stop();
      }

      this.a = null;
      this.c.c.remove(this);
      this.c.b.add(this.a);
   }

   @Override
   public void a(float var1) {
      this.a.setVolume(var1, var1);
   }
}

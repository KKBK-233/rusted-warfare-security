package com.corrodinggames.rts.gameFramework.a;

import android.content.Context;
import android.media.SoundPool;
import com.corrodinggames.rts.R$raw;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.ad;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

public class a extends h {
   LinkedBlockingQueue a = new LinkedBlockingQueue();
   final int b = 15;
   ad c = new ad(15);
   d d;
   int e = 1000;
   Context f;
   SoundPool g;

   public a() {
      for (int var1 = 0; var1 < 15; var1++) {
         this.c.a(new c());
      }
   }

   @Override
   public void a(Context var1) {
      if (this.f != null) {
         l.e("AndroidSoundFactory:setContext context already set");
      } else {
         this.f = var1;
         this.g = new SoundPool(16, 3, 0);
      }
   }

   @Override
   public void a() {
      if (this.d != null) {
         throw new RuntimeException("soundThread!=null");
      }

      this.d = new d(this);
      this.d.start();
   }

   @Override
   public i a(int var1) {
      String var2 = com.corrodinggames.rts.gameFramework.f.a(R$raw.class, var1);
      b var3 = new b(this, var2, this);
      var3.a = this;
      var3.b = this.g.load(this.f, var1, 1);
      return var3;
   }

   @Override
   public i a(String var1, j var2, boolean var3) {
      a var4 = this;
      if (!var3) {
         var4 = null;
      }

      int var10;
      if (!var2.a()) {
         try {
            File var11 = com.corrodinggames.rts.gameFramework.e.a.a(this.f, "audio", "ogg");

            try {
               FileOutputStream var12 = new FileOutputStream(var11);
               com.corrodinggames.rts.gameFramework.f.a(var2, var12);
               var12.close();

               try {
                  var2.close();
               } catch (Exception var31) {
                  var31.printStackTrace();
               }

               FileInputStream var13 = new FileInputStream(var11);

               try {
                  FileDescriptor var5 = var13.getFD();
                  long var6 = 0L;
                  long var8 = var13.available();
                  var10 = this.g.load(var5, var6, var8, 1);
               } finally {
                  var13.close();
               }
            } finally {
               var11.delete();
            }
         } catch (IOException var33) {
            var33.printStackTrace();
            return null;
         }
      } else {
         FileDescriptor var34;
         long var35;
         long var36;
         try {
            var34 = var2.b();
            var35 = 0L;
            var36 = var2.available();
         } catch (IOException var29) {
            var29.printStackTrace();
            return null;
         }

         var10 = this.g.load(var34, var35, var36, 1);

         try {
            var2.close();
         } catch (Exception var28) {
            var28.printStackTrace();
         }
      }

      b var37 = new b(this, var1, var4);
      var37.a = this;
      var37.b = var10;
      return var37;
   }
}

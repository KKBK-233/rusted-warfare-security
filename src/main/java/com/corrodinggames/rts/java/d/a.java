package com.corrodinggames.rts.java.d;

import android.graphics.Rect;
import android.graphics.RectF;
import com.LibRocket$CompiledGeometry;
import com.LibRocket$TextureHolder;
import com.corrodinggames.librocket.scripts.ScriptEngine;
import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.u;
import com.corrodinggames.rts.gameFramework.m.y;
import org.newdawn.slick.Color;
import org.newdawn.slick.Graphics;
import org.newdawn.slick.Image;
import org.newdawn.slick.ImageBuffer;
import org.newdawn.slick.opengl.TextureImpl;
import org.newdawn.slick.opengl.renderer.Renderer;
import org.newdawn.slick.opengl.renderer.SGL;

public class a extends com.corrodinggames.librocket.b {
   private static SGL k = Renderer.get();
   Graphics j;

   @Override
   public void a() {
      throw new RuntimeException("startNewFrame() not supported on SlickLibRocket");
   }

   public void a(Graphics var1) {
      this.j = var1;
      super.a();
   }

   @Override
   public boolean GenerateTexture(int var1, byte[] var2) {
      try {
         b var3 = (b)this.findTextureHolder(var1);
         ImageBuffer var4 = new ImageBuffer(var3.width, var3.height);
         byte[] var5 = var4.getRGBA();

         for (int var6 = 0; var6 < var2.length; var6++) {
            var5[var6] = var2[var6];
         }

         var3.h = new Image(var4);
         if (var3.h == null) {
            throw new RuntimeException("slickTextureHolder.image==null");
         } else {
            return true;
         }
      } catch (OutOfMemoryError var7) {
         l.a(u.g, var7);
         return false;
      } catch (Throwable var8) {
         ScriptEngine.throwDelayedException("GenerateTexture Failed", var8);
         return true;
      }
   }

   @Override
   public void RenderGeometryPossiblyCompiled(
      float[] var1, float[] var2, int[] var3, int[] var4, int var5, float var6, float var7, LibRocket$CompiledGeometry var8
   ) {
      try {
         if (this.debug) {
            System.out.println("SlickLibRocket:RenderGeometry(" + var1.length + "," + var5 + ")");
            System.out.println("indices.length=" + var4.length + "");
         }

         b var9 = null;
         if (var5 != 0) {
            var9 = (b)this.findTextureHolder(var5);
         }

         RectF var10 = null;
         if (var8 != null) {
            var10 = (RectF)var8.bbox;
         }

         if (var10 == null) {
            var10 = new RectF();

            for (byte var11 = 0; var11 < var4.length; var11 += 3) {
               int var12 = var4[var11];

               for (int var13 = 0; var13 <= 2; var13++) {
                  var12 = var4[var11 + var13];
                  float var14 = var1[var12 * 2 + 0];
                  float var15 = var1[var12 * 2 + 1];
                  if (var10.a()) {
                     var10.a(var14, var15, var14 + 1.0F, var15 + 1.0F);
                  } else {
                     var10.c(var14, var15);
                  }
               }
            }

            var10.g();
            if (var8 != null) {
               var8.bbox = var10;
            }
         }

         RectF var23 = new RectF(var10);
         var23.a(var6, var7);
         if (this.h && !com.corrodinggames.rts.gameFramework.f.a(var23, this.g)) {
            boolean var25 = true;
            if (var9 != null && var9.h == null && var9.b && var9.f == null) {
               var25 = false;
            }

            if (var25) {
               return;
            }
         }

         if (var9 != null && var9.j != null) {
            System.out.println("Loading image for: " + var9.index);
            var9.h = new Image(var9.j);
            if (var9.h == null) {
               throw new RuntimeException("slickTextureHolder.image==null");
            }

            var9.j = null;
         }

         this.j.pushTransform();
         this.j.setDrawMode(Graphics.MODE_NORMAL);
         this.j.translate(var6, var7);
         float var26 = 1.0F;
         float var27 = 1.0F;
         boolean var28 = false;
         float var29 = 1.0F;
         boolean var16 = false;
         Object var17 = null;
         if (var9 != null) {
            var28 = var9.d;
            var29 = var9.e;
            var17 = TextureImpl.getLastBind();
            if (var9.h == null && var9.b) {
               if (var9.f != null) {
                  y var18 = l.B().bO;
                  this.j.pushTransform();
                  var18.i();
                  float var19 = l.B().bA / 1000.0F / 10.0F * 360.0F % 360.0F;
                  this.j.translate(-var6, -var7);
                  Rect var20 = new Rect(this.f.a, this.f.b, this.f.c, this.f.d);
                  this.j.setClip(null);
                  this.j.setWorldClip(null);
                  var18.a(var20);
                  n var21 = n.k(0);
                  if (var21 == null) {
                     var21 = n.i;
                  }

                  ar.a(var9.f, var23.d(), var23.e(), var19, 3.0F, var21, var23.c() * 0.6F, var23.c(), false, false, 1, null);
                  var18.p();
                  var29 = 0.0F;
                  var18.j();
                  this.j.popTransform();
               } else if (this.d < 1) {
                  var9.a();
                  this.d++;
               }
            }

            if (var9.h != null) {
               var9.h.getTexture().bind();
               var26 = var9.h.getTextureWidth();
               var27 = var9.h.getTextureHeight();
               var16 = true;
            } else if (var9.b) {
               var29 = 0.1F;
            }
         }

         if (!var16) {
            TextureImpl.bindNone();
         }

         Color var31 = new Color(1.0F, 1.0F, 1.0F, var29);
         this.j.setColor(var31);
         k.glBegin(4);

         for (byte var32 = 0; var32 < var4.length; var32 += 3) {
            int var33 = var4[var32];
            if (!var28) {
               int var35 = var3[var33];
               var31.r = (var35 >> 24 & 0xFF) / 255.0F;
               var31.g = (var35 >> 16 & 0xFF) / 255.0F;
               var31.b = (var35 >> 8 & 0xFF) / 255.0F;
               var31.a = (var35 & 0xFF) / 255.0F;
               var31.a *= var29;
               var31.bind();
            }

            for (int var36 = 0; var36 <= 2; var36++) {
               var33 = var4[var32 + var36];
               k.glTexCoord2f(var2[var33 * 2 + 0] * var26, var2[var33 * 2 + 1] * var27);
               k.glVertex2f(var1[var33 * 2 + 0], var1[var33 * 2 + 1]);
            }
         }

         k.glEnd();
         this.j.popTransform();
      } catch (Throwable var22) {
         ScriptEngine.throwDelayedException("UI Render Failed", var22);
      }
   }

   @Override
   public LibRocket$TextureHolder getFromTextureHolderFactory() {
      return new b(this);
   }

   @Override
   public void EnableScissorRegion(boolean var1) {
      if (var1) {
         this.j.setWorldClip(this.f.a, this.f.b, this.f.b(), this.f.c());
         this.h = true;
      } else {
         this.j.clearWorldClip();
         this.h = false;
      }
   }
}

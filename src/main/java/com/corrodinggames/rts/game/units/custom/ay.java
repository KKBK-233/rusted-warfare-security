package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.LightingColorFilter;
import java.util.ArrayList;

public class ay {
   public static final ay defaultEffectTemplate = new ay("default");
   public String name;
   private az builtInEffect = null;
   public com.corrodinggames.rts.gameFramework.d.g imageStrip;
   public boolean createWhenOffscreen;
   public boolean createWhenZoomedOut;
   public boolean createWhenOverLiquid;
   public boolean createWhenOverLand;
   public float spawnChance = 1.0F;
   z ifSpawnFailsEmitEffects;
   public float life = 200.0F;
   public float lifeRandom;
   public boolean showInFog;
   public float xOffsetRelative;
   public float yOffsetRelative;
   public float hOffset;
   public boolean alwayStartDirAtZero;
   public float pivotOffset;
   public float pivotOffsetRandom;
   public float dirOffset;
   public float xOffsetRelativeRandom;
   public float yOffsetRelativeRandom;
   public float hOffsetRandom;
   public float dirOffsetRandom;
   public float xOffsetAbsolute;
   public float yOffsetAbsolute;
   public float xOffsetAbsoluteRandom;
   public float yOffsetAbsoluteRandom;
   public float xSpeedRelative;
   public float ySpeedRelative;
   public float hSpeed;
   public float dirSpeed;
   public float xSpeedRelativeRandom;
   public float ySpeedRelativeRandom;
   public float hSpeedRandom;
   public float dirSpeedRandom;
   public float xSpeedAbsolute;
   public float ySpeedAbsolute;
   public float xSpeedAbsoluteRandom;
   public float ySpeedAbsoluteRandom;
   public com.corrodinggames.rts.gameFramework.d.h priority = com.corrodinggames.rts.gameFramework.d.h.c;
   public float scaleTo = 1.0F;
   public float scaleFrom = 1.0F;
   public float alpha = 1.0F;
   public int color = -1;
   public LightingColorFilter cachedLightingColorFilter;
   public float teamColorRatio = 0.0F;
   public boolean shadow;
   public short drawLayer = 2;
   public float fadeInTime;
   public boolean fadeOut;
   public float delayedStartTimer;
   public float delayedStartTimerRandom;
   public int frameIndex;
   public int frameIndexRandom;
   public int stripIndex;
   public boolean attachedToUnit;
   public boolean liveAfterAttachedDies;
   public boolean atmospheric;
   public boolean physics;
   public float physicsGravity = 1.0F;
   public int animateFrameStart;
   public int animateFrameEnd;
   public int animateFrameStartRandomAdd;
   public boolean animateFramePingPong;
   public boolean animateFrameLooping;
   public float animateFrameSpeed;
   public float animateFrameSpeedRandom;
   public z alsoEmitEffects;
   public z alsoEmitEffectsOnDeath;
   public z trailEffect;
   public float trailEffectRate;
   public bl alsoPlaySound;
   public static ArrayList fields;

   public ay(az var1) {
      this.builtInEffect = var1;
   }

   ay(String var1) {
      this.name = var1;
   }

   public com.corrodinggames.rts.gameFramework.d.e a(
      float var1, float var2, float var3, float var4, com.corrodinggames.rts.gameFramework.w var5, int var6, short var7
   ) {
      com.corrodinggames.rts.gameFramework.l var8 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.spawnChance < 1.0F && com.corrodinggames.rts.gameFramework.f.c(0.0F, 1.0F) > this.spawnChance) {
         if (var6 < 5 && this.ifSpawnFailsEmitEffects != null) {
            this.ifSpawnFailsEmitEffects.a(var1, var2, var3, var4, var5, var6 + 1, var7);
         }

         return null;
      } else {
         float var9 = var1;
         float var10 = var2;
         float var11 = var3;
         if (this.builtInEffect != null) {
            com.corrodinggames.rts.gameFramework.d.e var24;
            if (this.builtInEffect == az.a) {
               var24 = var8.bR.a(var9, var10, var11, var4);
            } else if (this.builtInEffect == az.b) {
               var24 = var8.bR.b(var9, var10, var11, var4, 0);
               if (var24 != null) {
                  var24.G = 0.75F;
                  var24.F = 0.75F;
               }
            } else if (this.builtInEffect == az.c) {
               var24 = var8.bR.b(var9, var10, var11, var4, 0);
            } else if (this.builtInEffect == az.d) {
               var24 = var8.bR.c(var9, var10, var11, var4, 0);
            } else if (this.builtInEffect == az.e) {
               var24 = var8.bR.d(var9, var10, var11, 0);
            } else if (this.builtInEffect == az.f) {
               var8.bR.a(var9, var10, var11);
               var24 = null;
            } else if (this.builtInEffect == az.g) {
               var24 = var8.bR.b(var9, var10, var11);
            } else {
               if (this.builtInEffect != az.h) {
                  if (this.builtInEffect == az.i) {
                     return null;
                  }

                  throw new RuntimeException("Unhandled built-in type:" + this.builtInEffect);
               }

               com.corrodinggames.rts.gameFramework.d.f var25 = com.corrodinggames.rts.gameFramework.d.f.a(var9, var10);
               var25.j = -6684775;
               com.corrodinggames.rts.gameFramework.d.f var26 = com.corrodinggames.rts.gameFramework.d.f.b(var9, var10);
               var26.a = 500.0F;
               var26.j = -6684775;
               var8.bR.b(com.corrodinggames.rts.gameFramework.d.h.e);
               com.corrodinggames.rts.gameFramework.d.e var30 = var8.bR.c(var9, var10, var11, -1127220);
               if (var30 != null) {
                  var30.G = 0.15F;
                  var30.F = 1.0F;
                  var30.ar = 2;
                  var30.V = 35.0F;
                  var30.W = var30.V;
                  var30.U = 0.0F;
                  var30.x = -13378253;
               }

               var24 = null;
            }

            if (var24 == null) {
               return null;
            }

            var24.ar = 2;
            if (var5 != null) {
               com.corrodinggames.rts.gameFramework.d.c.a(var24, var5);
            }

            return var24;
         } else {
            if (!this.createWhenZoomedOut && !var8.dc) {
               return null;
            }

            if (!this.createWhenOverLiquid && com.corrodinggames.rts.gameFramework.utility.y.d(var9, var10)) {
               return null;
            }

            if (!this.createWhenOverLand && !com.corrodinggames.rts.gameFramework.utility.y.d(var9, var10)) {
               return null;
            }

            if (this.createWhenOffscreen) {
               var8.bR.b();
            } else {
               var8.bR.a();
            }

            boolean var12 = this.showInFog;
            boolean var13 = false;
            if (!var12 && this.attachedToUnit) {
               var13 = true;
               var12 = true;
            }

            com.corrodinggames.rts.gameFramework.d.e var14 = var8.bR.b(var9, var10, var11, com.corrodinggames.rts.gameFramework.d.d.a, var12, this.priority);
            if (var14 == null) {
               return null;
            }

            var14.a = this;
            var14.A = (short)(var7 + 1);
            if (var13 && !this.showInFog) {
               var14.e = false;
            }

            var14.V = this.life;
            var14.V = var14.V + this.a(this.lifeRandom);
            var14.W = var14.V;
            var14.aq = this.stripIndex;
            if (this.imageStrip != null) {
            }

            var14.ap = this.frameIndex;
            if (this.frameIndexRandom != 0) {
               var14.ap = var14.ap + com.corrodinggames.rts.gameFramework.f.a(-this.frameIndexRandom, this.frameIndexRandom);
               if (var14.ap < 0) {
                  var14.ap = 0;
               }
            }

            var4 += this.pivotOffset;
            var4 += this.a(this.pivotOffsetRandom);
            if (this.alwayStartDirAtZero) {
               var14.Y = 0.0F;
            } else {
               var14.Y = var4;
            }

            var14.Y = var14.Y + this.dirOffset;
            var14.Y = var14.Y + this.a(this.dirOffsetRandom);
            if (this.xOffsetAbsoluteRandom != 0.0F || this.yOffsetAbsoluteRandom != 0.0F || this.xOffsetAbsolute != 0.0F || this.yOffsetAbsolute != 0.0F) {
               float var15 = this.xOffsetAbsolute + this.a(this.xOffsetAbsoluteRandom);
               float var16 = this.yOffsetAbsolute + this.a(this.yOffsetAbsoluteRandom);
               var14.I += var15;
               var14.J += var16;
            }

            if (this.xOffsetRelativeRandom != 0.0F || this.yOffsetRelativeRandom != 0.0F || this.xOffsetRelative != 0.0F || this.yOffsetRelative != 0.0F) {
               float var27 = com.corrodinggames.rts.gameFramework.f.k(var4);
               float var31 = com.corrodinggames.rts.gameFramework.f.j(var4);
               float var17 = this.xOffsetRelative + this.a(this.xOffsetRelativeRandom);
               float var18 = this.yOffsetRelative + this.a(this.yOffsetRelativeRandom);
               var14.I += var27 * var18 - var31 * var17;
               var14.J += var31 * var18 + var27 * var17;
            }

            var14.K = var14.K + (this.hOffset + this.a(-this.hOffsetRandom, this.hOffsetRandom));
            var14.an = true;
            var14.r = true;
            var14.ar = this.drawLayer;
            var14.G = this.scaleFrom;
            var14.F = this.scaleTo;
            var14.E = this.alpha;
            var14.x = this.color;
            var14.B = this.cachedLightingColorFilter;
            if (this.teamColorRatio != 0.0F && var5 != null) {
               com.corrodinggames.rts.game.n var28 = null;
               if (var5 instanceof com.corrodinggames.rts.game.units.am) {
                  var28 = ((com.corrodinggames.rts.game.units.am)var5).bX;
               }

               if (var5 instanceof com.corrodinggames.rts.game.f) {
                  com.corrodinggames.rts.game.units.am var32 = ((com.corrodinggames.rts.game.f)var5).j;
                  if (var32 != null) {
                     var28 = var32.bX;
                  }
               }

               if (var28 != null) {
                  float var33 = 1.0F - this.teamColorRatio;
                  int var35 = Color.a(var14.x);
                  int var37 = (int)(Color.b(var14.x) * var33);
                  int var19 = (int)(Color.c(var14.x) * var33);
                  int var20 = (int)(Color.d(var14.x) * var33);
                  int var21 = var28.K();
                  var37 = (int)(var37 + Color.b(var21) * this.teamColorRatio);
                  var19 = (int)(var19 + Color.c(var21) * this.teamColorRatio);
                  var20 = (int)(var20 + Color.d(var21) * this.teamColorRatio);
                  var37 = com.corrodinggames.rts.gameFramework.f.b(var37, 0, 255);
                  var19 = com.corrodinggames.rts.gameFramework.f.b(var19, 0, 255);
                  var20 = com.corrodinggames.rts.gameFramework.f.b(var20, 0, 255);
                  var14.x = Color.a(var35, var37, var19, var20);
                  if (com.corrodinggames.rts.gameFramework.l.at()) {
                     var14.B = new LightingColorFilter(var14.x, 0);
                  }
               }
            }

            if (this.fadeInTime != 0.0F) {
               var14.s = true;
               var14.t = this.fadeInTime;
            }

            var14.as = this.shadow;
            var14.r = this.fadeOut;
            var14.U = this.delayedStartTimer;
            var14.U = var14.U + this.a(-this.delayedStartTimerRandom, this.delayedStartTimerRandom);
            var14.u = this.atmospheric;
            var14.v = this.physics;
            var14.w = this.physicsGravity;
            var14.q = this.priority;
            var14.P = this.xSpeedAbsolute + this.a(this.xSpeedAbsoluteRandom);
            var14.Q = this.ySpeedAbsolute + this.a(this.ySpeedAbsoluteRandom);
            if (this.xSpeedRelative != 0.0F || this.ySpeedRelative != 0.0F || this.xSpeedRelativeRandom != 0.0F || this.ySpeedRelativeRandom != 0.0F) {
               float var29 = com.corrodinggames.rts.gameFramework.f.k(var4);
               float var34 = com.corrodinggames.rts.gameFramework.f.j(var4);
               float var36 = this.xSpeedRelative + this.a(this.xSpeedRelativeRandom);
               float var40 = this.ySpeedRelative + this.a(this.ySpeedRelativeRandom);
               var14.P += var29 * var40 - var34 * var36;
               var14.Q += var34 * var40 + var29 * var36;
            }

            var14.R = this.hSpeed + this.a(this.hSpeedRandom);
            var14.Z = this.dirSpeed + this.a(this.dirSpeedRandom);
            if (this.animateFrameStart != this.animateFrameEnd) {
               var14.ae = true;
            }

            var14.af = this.animateFrameStart;
            if (this.animateFrameStartRandomAdd != 0) {
               var14.af = var14.af + com.corrodinggames.rts.gameFramework.f.a(0, this.animateFrameStartRandomAdd);
            }

            var14.ag = this.animateFrameEnd;
            var14.ak = this.animateFrameStart;
            var14.ah = this.animateFramePingPong;
            var14.ai = this.animateFrameLooping;
            var14.aj = this.animateFrameSpeed;
            var14.aj = var14.aj + this.a(this.animateFrameSpeedRandom);
            if (var5 != null && this.attachedToUnit) {
               com.corrodinggames.rts.gameFramework.d.c.a(var14, var5);
            }

            if (this.alsoPlaySound != null) {
               this.alsoPlaySound.a(var1, var2, 1.0F);
            }

            if (var6 < 5 && this.alsoEmitEffects != null) {
               this.alsoEmitEffects.a(var1, var2, var3, var4, var5, var6 + 1, (short)0);
            }

            return var14;
         }
      }
   }

   public final float a(float var1) {
      return var1 == 0.0F ? 0.0F : com.corrodinggames.rts.gameFramework.f.c(-var1, var1);
   }

   public final float a(float var1, float var2) {
      return var1 == var2 ? var1 : com.corrodinggames.rts.gameFramework.f.c(var1, var2);
   }

   public void a(l var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3) {
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      this.createWhenOffscreen = var2.a(var3, "createWhenOffscreen", false);
      this.createWhenZoomedOut = var2.a(var3, "createWhenZoomedOut", true);
      this.createWhenOverLiquid = var2.a(var3, "createWhenOverLiquid", true);
      this.createWhenOverLand = var2.a(var3, "createWhenOverLand", true);
      if (!this.createWhenOverLiquid && !this.createWhenOverLand) {
         throw new RuntimeException(var3 + " effect cannot have both createWhenOverLiquid and createWhenOverLand set to false, it would never be created");
      }

      this.spawnChance = var2.a(var3, "spawnChance", 1.0F);
      this.life = var2.a(var3, "life", 200.0F);
      this.lifeRandom = var2.a(var3, "lifeRandom", 0.0F);
      this.showInFog = var2.a(var3, "showInFog", false);
      this.xOffsetRelative = var2.a(var3, "xOffsetRelative", 0.0F);
      this.yOffsetRelative = var2.a(var3, "yOffsetRelative", 0.0F);
      this.hOffset = var2.a(var3, "hOffset", 0.0F);
      this.alwayStartDirAtZero = var2.a(var3, "alwaysStartDirAtZero", "alwayStartDirAtZero", Boolean.valueOf(false));
      this.pivotOffset = var2.a(var3, "pivotOffset", 0.0F);
      this.pivotOffsetRandom = var2.a(var3, "pivotOffsetRandom", 0.0F);
      this.dirOffset = var2.a(var3, "dirOffset", 0.0F);
      this.xOffsetRelativeRandom = var2.a(var3, "xOffsetRelativeRandom", 0.0F);
      this.yOffsetRelativeRandom = var2.a(var3, "yOffsetRelativeRandom", 0.0F);
      this.hOffsetRandom = var2.a(var3, "hOffsetRandom", 0.0F);
      this.dirOffsetRandom = var2.a(var3, "dirOffsetRandom", 0.0F);
      this.xOffsetAbsolute = var2.a(var3, "xOffsetAbsolute", 0.0F);
      this.yOffsetAbsolute = var2.a(var3, "yOffsetAbsolute", 0.0F);
      this.xOffsetAbsoluteRandom = var2.a(var3, "xOffsetAbsoluteRandom", 0.0F);
      this.yOffsetAbsoluteRandom = var2.a(var3, "yOffsetAbsoluteRandom", 0.0F);
      this.xSpeedRelative = var2.a(var3, "xSpeedRelative", 0.0F);
      this.ySpeedRelative = var2.a(var3, "ySpeedRelative", 0.0F);
      this.hSpeed = var2.a(var3, "hSpeed", 0.0F);
      this.dirSpeed = var2.a(var3, "dirSpeed", 0.0F);
      this.xSpeedRelativeRandom = var2.a(var3, "xSpeedRelativeRandom", 0.0F);
      this.ySpeedRelativeRandom = var2.a(var3, "ySpeedRelativeRandom", 0.0F);
      this.hSpeedRandom = var2.a(var3, "hSpeedRandom", 0.0F);
      this.dirSpeedRandom = var2.a(var3, "dirSpeedRandom", 0.0F);
      this.xSpeedAbsolute = var2.a(var3, "xSpeedAbsolute", 0.0F);
      this.ySpeedAbsolute = var2.a(var3, "ySpeedAbsolute", 0.0F);
      this.xSpeedAbsoluteRandom = var2.a(var3, "xSpeedAbsoluteRandom", 0.0F);
      this.ySpeedAbsoluteRandom = var2.a(var3, "ySpeedAbsoluteRandom", 0.0F);
      this.scaleTo = var2.a(var3, "scaleTo", this.scaleTo);
      this.scaleFrom = var2.a(var3, "scaleFrom", this.scaleFrom);
      this.alpha = var2.a(var3, "alpha", this.alpha);
      this.color = var2.a(var3, "color", this.color);
      if (com.corrodinggames.rts.gameFramework.l.at() && this.color != 0 && this.color != -1) {
         this.cachedLightingColorFilter = new LightingColorFilter(this.color, 0);
      }

      this.teamColorRatio = var2.a(var3, "teamColorRatio", this.teamColorRatio);
      if (!(this.teamColorRatio < 0.0F) && !(this.teamColorRatio > 1.0F)) {
         this.shadow = var2.a(var3, "shadow", false);
         this.drawLayer = 2;
         if (var2.a(var3, "drawUnderUnits", false)) {
            this.drawLayer = 1;
         }

         String var5 = var2.b(var3, "drawType", (String)null);
         if (var5 != null && !var5.equals("normal")) {
            if (!var5.equals("displacement")) {
               throw new bo("Unknown drawType: " + var5);
            }

            this.drawLayer = 3;
         }

         this.fadeInTime = var2.a(var3, "fadeInTime", 0.0F);
         this.fadeOut = var2.a(var3, "fadeOut", true);
         this.delayedStartTimer = var2.b(var3, "delayedStartTimer", 0.0F);
         this.delayedStartTimerRandom = var2.a(var3, "delayedStartTimerRandom", 0.0F);
         this.frameIndex = var2.b(var3, "frameIndex", 0);
         this.frameIndexRandom = var2.b(var3, "frameIndexRandom", 0);
         String var6 = var2.b(var3, "stripIndex", "0");
         this.stripIndex = var4.bR.a(var6);
         if (this.stripIndex == -1) {
            throw new RuntimeException("Failed to find stripIndex with name:" + var6);
         }

         this.attachedToUnit = var2.a(var3, "attachedToUnit", true);
         this.liveAfterAttachedDies = var2.a(var3, "liveAfterAttachedDies", true);
         this.atmospheric = var2.a(var3, "atmospheric", false);
         this.physics = var2.a(var3, "physics", false);
         this.physicsGravity = var2.a(var3, "physicsGravity", 1.0F);
         String var7 = var2.b(var3, "priority", (String)null);
         if (var7 != null) {
            try {
               this.priority = com.corrodinggames.rts.gameFramework.d.h.valueOf(var7);
            } catch (IllegalArgumentException var11) {
               throw new RuntimeException("Unknown priority:" + var7);
            }
         }

         int var8 = var2.b(var3, "total_frames", 1);
         if (var8 < 1) {
            throw new bo("TOTAL_FRAMES cannot be: " + var8 + " (must be 1 or more)");
         }

         com.corrodinggames.rts.gameFramework.m.e var9 = var1.a(var2, var3, "image");
         if (var9 != null) {
            this.imageStrip = new com.corrodinggames.rts.gameFramework.d.g();
            this.imageStrip.i = var9;
            this.imageStrip.b = this.imageStrip.i.m() / var8;
            this.imageStrip.c = this.imageStrip.i.l();
            this.imageStrip.b = var2.b(var3, "frame_width", this.imageStrip.b);
            this.imageStrip.c = var2.b(var3, "frame_height", this.imageStrip.c);
            if (var8 == 1 && this.imageStrip.b >= this.imageStrip.i.m()) {
               this.imageStrip.k = true;
            } else if (this.imageStrip.c < this.imageStrip.i.l()) {
               this.imageStrip.h = this.imageStrip.i.m() / this.imageStrip.b;
               if (this.imageStrip.h < 1) {
                  this.imageStrip.h = 1;
               }
            }

            this.imageStrip.d = 0;
            this.imageStrip.e = 0;
            this.imageStrip.f = this.imageStrip.b;
            this.imageStrip.g = this.imageStrip.c;
            String var10 = var2.b(var3, "imageShadow", (String)null);
            if (var10 != null) {
               this.imageStrip.j = ag.a(var1.F, var10, var1.ab, var1, var3, "imageShadow");
               this.shadow = true;
            }

            if (this.shadow && this.imageStrip.j == null) {
               throw new bo("imageShadow is required if image and shadow:true is used");
            }
         }

         this.animateFrameStart = var2.b(var3, "animateFrameStart", 0);
         this.animateFrameStartRandomAdd = var2.b(var3, "animateFrameStartRandomAdd", 0);
         this.animateFrameEnd = var2.b(var3, "animateFrameEnd", 0);
         this.animateFramePingPong = var2.a(var3, "animateFramePingPong", false);
         this.animateFrameLooping = var2.a(var3, "animateFrameLooping", false);
         this.animateFrameSpeed = var2.b(var3, "animateFrameSpeed", 0.5F);
         this.animateFrameSpeedRandom = var2.b(var3, "animateFrameSpeedRandom", 0.0F);
         if (var9 != null && (this.imageStrip.b >= this.imageStrip.i.m() || var8 != 1) && this.animateFrameEnd > var8) {
            throw new bo("animateFrameEnd:" + this.animateFrameEnd + " cannot be larger than TOTAL_FRAMES: " + var8 + " (when using custom image)");
         }

         this.alsoEmitEffects = var1.c(var2.b(var3, "alsoEmitEffects", (String)null));
         this.alsoEmitEffectsOnDeath = var1.c(var2.b(var3, "alsoEmitEffectsOnDeath", (String)null));
         this.trailEffect = var1.c(var2.b(var3, "trailEffect", (String)null));
         this.trailEffectRate = var2.b(var3, "trailEffectRate", 6.0F);
         this.ifSpawnFailsEmitEffects = var1.c(var2.b(var3, "ifSpawnFailsEmitEffects", (String)null));
         this.alsoPlaySound = bl.a(var1, var2.b(var3, "alsoPlaySound", (String)null), null);
      } else {
         throw new RuntimeException(var3 + " teamColorRatio should be between 0-1 got:" + this.teamColorRatio);
      }
   }
}

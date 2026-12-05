package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;

public abstract class p extends s {
   public p(String var1) {
      super("c__cut_" + var1);
      this.g = 0.0F;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public as i() {
      return null;
   }

   @Override
   public u e() {
      return u.i;
   }

   @Override
   public t f() {
      return t.g;
   }

   @Override
   public boolean g() {
      return false;
   }

   public com.corrodinggames.rts.game.units.y K() {
      com.corrodinggames.rts.game.units.y var1 = null;

      for (com.corrodinggames.rts.gameFramework.w var3 : com.corrodinggames.rts.gameFramework.w.er) {
         if (var3 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var4 = (com.corrodinggames.rts.game.units.y)var3;
            if (var4.cG) {
               var1 = var4;
            }
         }
      }

      return var1;
   }

   public boolean L() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.units.y var2 = this.K();
      if (var2 != null) {
         return var2 instanceof com.corrodinggames.rts.game.units.h ? true : var1.bs == var2.bX;
      } else {
         return false;
      }
   }

   @Override
   public String d() {
      return this.b();
   }

   @Override
   public boolean h_() {
      return false;
   }

   @Override
   public boolean s() {
      return !this.L();
   }

   @Override
   public boolean G() {
      return false;
   }

   @Override
   public float l() {
      return !com.corrodinggames.rts.gameFramework.f.g.bP ? 1.0F : 1.0F;
   }
}

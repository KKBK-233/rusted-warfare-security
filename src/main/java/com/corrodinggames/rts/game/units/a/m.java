package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

public class m extends s {
   boolean a;

   public m(boolean var1) {
      super("c_2");
      this.a = var1;
   }

   @Override
   public String a() {
      return !this.a
         ? com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.reclaimBuildingTarget.description")
         : com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.reclaimTarget.description");
   }

   @Override
   public String b() {
      return !this.a
         ? com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.reclaimBuildingTarget")
         : com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.reclaimTarget");
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   public ar K() {
      return null;
   }

   @Override
   public u e() {
      return u.e;
   }

   @Override
   public t f() {
      return t.f;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public boolean h() {
      return true;
   }

   @Override
   public boolean o(am var1) {
      if (var1 == null) {
         return true;
      } else {
         return !this.a ? var1.bI() : true;
      }
   }

   @Override
   public float l() {
      return !com.corrodinggames.rts.gameFramework.f.g.bP ? 0.6F : 1.0F;
   }
}

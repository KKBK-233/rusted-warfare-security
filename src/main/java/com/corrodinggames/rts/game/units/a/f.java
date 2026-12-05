package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

public class f extends s {
   public f() {
      super("c_8");
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   @Override
   public int c() {
      return 0;
   }

   public ar n() {
      return null;
   }

   @Override
   public u e() {
      return u.l;
   }

   @Override
   public t f() {
      return t.a;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.guardUnit.description");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.guardUnit");
   }

   @Override
   public boolean s() {
      return true;
   }

   @Override
   public float l() {
      return !com.corrodinggames.rts.gameFramework.f.g.bP ? 0.6F : 0.5F;
   }

   @Override
   public boolean h() {
      return true;
   }

   @Override
   public boolean o_() {
      return true;
   }
}

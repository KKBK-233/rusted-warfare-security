package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

public class o extends s {
   public o() {
      super("c_1");
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.setRally.description");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.setRally");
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
      return u.d;
   }

   @Override
   public t f() {
      return t.b;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.e j() {
      return com.corrodinggames.rts.gameFramework.l.B().bS.bj;
   }

   @Override
   public boolean h() {
      return true;
   }
}

package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class q$1 extends com.corrodinggames.rts.game.units.a.s {
   q$1(int var1) {
      super(var1);
   }

   @Override
   public String a() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.launchNuke");
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.launchNuke");
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public int b(am var1, boolean var2) {
      q var3 = (q)var1;
      return var3.c;
   }

   public ar K() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.u e() {
      return com.corrodinggames.rts.game.units.a.u.g;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.f;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      q var3 = (q)var1;
      return var3.c > 0;
   }
}

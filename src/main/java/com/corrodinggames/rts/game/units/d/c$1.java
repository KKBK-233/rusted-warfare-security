package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

final class c$1 extends com.corrodinggames.rts.game.units.a.s {
   c$1(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "";
   }

   @Override
   public String b() {
      return com.corrodinggames.rts.gameFramework.h.a.a("gui.actions.antiNukeCount");
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return this.b(var1, false) != 0;
   }

   public ar K() {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.u e() {
      return com.corrodinggames.rts.game.units.a.u.a;
   }

   @Override
   public com.corrodinggames.rts.game.units.a.t f() {
      return com.corrodinggames.rts.game.units.a.t.a;
   }

   @Override
   public int b(am var1, boolean var2) {
      c var3 = (c)var1;
      return var3.d;
   }
}

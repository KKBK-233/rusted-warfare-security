package com.corrodinggames.rts.game.units.d.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.a.t;
import com.corrodinggames.rts.game.units.a.w;

final class a$1 extends w {
   a$1(int var1) {
      super(var1);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "-Increases HP, attack damage, and range";
   }

   @Override
   public String b() {
      return "Upgrade";
   }

   @Override
   public int c() {
      return 1200;
   }

   @Override
   public float K() {
      return 0.001F;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      b var3 = (b)var1;
      return !var3.j && var3.a(this.N(), var2) <= 0 ? super.a(var1, var2) : false;
   }

   @Override
   public boolean b(am var1) {
      b var2 = (b)var1;
      return !var2.j;
   }

   public ar L() {
      return null;
   }

   @Override
   public t f() {
      return t.c;
   }
}

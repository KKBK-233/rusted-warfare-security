package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;

public class f extends a {
   public f() {
      this.u = true;
      this.t = true;
      this.b = "shield";
      this.c = bb.a("shield");
   }

   @Override
   public double a(am var1) {
      return var1.cx;
   }

   @Override
   public void a(am var1, double var2) {
      var1.cx = (float)var2;
   }

   @Override
   public void b(am var1, double var2) {
      var1.cx = (float)(var1.cx + var2);
   }
}

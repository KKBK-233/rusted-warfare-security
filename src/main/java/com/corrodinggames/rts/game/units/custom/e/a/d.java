package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;

public class d extends a {
   public d() {
      this.u = true;
      this.t = true;
      this.b = "energy";
      this.c = bb.a("energy");
   }

   @Override
   public double a(am var1) {
      return var1.cB;
   }

   @Override
   public void a(am var1, double var2) {
      var1.cB = (float)var2;
   }

   @Override
   public void b(am var1, double var2) {
      var1.cB = (float)(var1.cB + var2);
   }
}

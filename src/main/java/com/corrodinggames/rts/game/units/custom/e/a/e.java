package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.custom.bb;

public class e extends a {
   public e() {
      this.u = true;
      this.t = true;
      this.b = "hp";
      this.c = bb.a("hp");
   }

   @Override
   public double a(am var1) {
      return var1.cu;
   }

   @Override
   public void a(am var1, double var2) {
      var1.o((float)var2);
   }

   @Override
   public void b(am var1, double var2) {
      var1.o(var1.cu + (float)var2);
   }
}

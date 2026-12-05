package com.corrodinggames.rts.game.units.g;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.j.as;
import com.corrodinggames.rts.gameFramework.j.k;

public class d extends a {
   float b;

   @Override
   public b b() {
      return com.corrodinggames.rts.game.units.g.b.a;
   }

   @Override
   public void a(y var1, as var2) {
      var2.a(this.b);
      super.a(var1, var2);
   }

   @Override
   public void a(y var1, k var2) {
      this.b = var2.g();
      super.a(var1, var2);
   }
}

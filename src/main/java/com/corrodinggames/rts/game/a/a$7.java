package com.corrodinggames.rts.game.a;

import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.as;

class a$7 extends d {
   a$7(a var1, String var2) {
      super(var1, var2);
      this.a = var1;
   }

   @Override
   public boolean a(as var1) {
      return com.corrodinggames.rts.game.a.a.a(this.a, var1) && this.a(var1, ao.d);
   }
}

package com.corrodinggames.rts.game.a.a;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.j.as;
import com.corrodinggames.rts.gameFramework.j.k;
import com.corrodinggames.rts.gameFramework.utility.u;

public abstract class c extends a {
   u a = new u();

   @Override
   public void a(k var1) {
      super.a(var1);
      int var2 = var1.f();

      for (int var3 = 0; var3 < var2; var3++) {
         y var4 = var1.p();
         if (var4 != null) {
            this.a.a(var4);
         }
      }
   }

   @Override
   public void a(as var1) {
      super.a(var1);
      int var2 = this.a.size();
      var1.a(var2);

      for (y var4 : this.a) {
         var1.a(var4);
      }
   }

   public abstract boolean c(com.corrodinggames.rts.game.a.a var1, y var2);

   @Override
   public void a(com.corrodinggames.rts.game.a.a var1, y var2) {
      if (this.c(var1, var2) && !this.a.contains(var2)) {
         this.a.a(var2);
      }
   }

   @Override
   public void b(com.corrodinggames.rts.game.a.a var1, y var2) {
   }
}

package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;
import java.io.IOException;

public class y extends s {
   public boolean a;

   public y(boolean var1) {
      super("c_5");
      this.g = -9990.0F;
      this.a = var1;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   @Override
   public int c() {
      return 0;
   }

   @Override
   public as i() {
      return null;
   }

   @Override
   public u e() {
      return u.i;
   }

   @Override
   public t f() {
      return t.g;
   }

   @Override
   public boolean g() {
      return false;
   }

   public com.corrodinggames.rts.game.units.y K() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      am[] var2 = var1.bS.bZ.a();
      int var3 = 0;

      for (int var4 = var1.bS.bZ.size(); var3 < var4; var3++) {
         am var5 = var2[var3];
         if (var5 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var6 = (com.corrodinggames.rts.game.units.y)var5;
            if (var6.cG) {
               return var6;
            }
         }
      }

      return null;
   }

   public boolean L() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.units.y var2 = this.K();
      if (var2 != null) {
         return var2 instanceof com.corrodinggames.rts.game.units.h ? true : var1.bs == var2.bX;
      } else {
         return false;
      }
   }

   @Override
   public String d() {
      String var1 = "UnitInfo";
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.units.y var3 = this.K();
      if (var3 != null) {
         if (var3 instanceof com.corrodinggames.rts.game.units.h) {
            return "Editor";
         }

         if (!this.a) {
            var1 = var2.bS.g.a(var3, false);
         } else {
            com.corrodinggames.rts.game.n var4 = var3.bX;
            var1 = var2.bS.g.a(var4);
         }
      }

      return var1;
   }

   @Override
   public boolean h_() {
      return true;
   }

   @Override
   public String b() {
      return "UnitInfo";
   }

   @Override
   public String d(am var1) {
      if (this.a) {
         return "";
      } else {
         return var1 != null ? var1.r().e() : "UnitInfo";
      }
   }

   @Override
   public boolean s() {
      return this.a ? !this.L() : true;
   }

   @Override
   public boolean u() {
      return !this.a;
   }

   @Override
   public boolean C() {
      return true;
   }

   @Override
   public String a() {
      if (this.a) {
         return "";
      }

      com.corrodinggames.rts.game.units.y var1 = this.K();
      if (var1 != null) {
         boolean var2 = false;
         String var3 = com.corrodinggames.rts.gameFramework.f.a.a(var1, false, true, var2);
         boolean var4 = false;
         if (var4) {
            com.corrodinggames.rts.gameFramework.j.f var5 = new com.corrodinggames.rts.gameFramework.j.f();

            try {
               var1.a(var5);
            } catch (IOException var7) {
               var7.printStackTrace();
            }

            var3 = var3 + "\n" + var5.a;
         }

         return var3;
      } else {
         return "";
      }
   }

   @Override
   public boolean G() {
      return true;
   }
}

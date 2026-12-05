package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;

public class d extends s {
   int a;
   com.corrodinggames.rts.game.units.a b;

   public d() {
      super("c_7");
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   @Override
   public int c() {
      return 0;
   }

   public ar n() {
      return null;
   }

   @Override
   public u e() {
      return u.k;
   }

   @Override
   public t f() {
      return t.a;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "Attack Mode";
   }

   @Override
   public String b() {
      com.corrodinggames.rts.game.units.a var1 = this.q();
      return var1 != null ? var1.name() : "NA";
   }

   @Override
   public boolean h_() {
      return false;
   }

   @Override
   public void c(am var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.units.a var3 = this.r();
      com.corrodinggames.rts.game.units.a var4 = this.a(var3);
      com.corrodinggames.rts.game.n var5 = null;
      var5 = var1.bX;
      com.corrodinggames.rts.gameFramework.e var6 = var2.cf.b(var5);

      for (am var8 : am.bE) {
         if (var8 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var9 = (com.corrodinggames.rts.game.units.y)var8;
            if (var9.cG) {
               var6.a(var9);
            }
         }
      }

      var6.a(var4);
      this.a = var2.bS.Y;
      this.b = var4;
   }

   public com.corrodinggames.rts.game.units.a a(com.corrodinggames.rts.game.units.a var1) {
      if (var1 == com.corrodinggames.rts.game.units.a.b) {
         return com.corrodinggames.rts.game.units.a.e;
      } else {
         return var1 == com.corrodinggames.rts.game.units.a.b ? com.corrodinggames.rts.game.units.a.f : com.corrodinggames.rts.game.units.a.b;
      }
   }

   public com.corrodinggames.rts.game.units.a q() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      com.corrodinggames.rts.game.units.a var2 = this.r();
      this.a = var1.bS.Y;
      this.b = var2;
      return var2;
   }

   public com.corrodinggames.rts.game.units.a r() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.a == var1.bS.Y && this.b != null) {
         return this.b;
      }

      com.corrodinggames.rts.game.units.a var2 = null;
      boolean var3 = false;
      boolean var4 = false;

      for (am var6 : am.bE) {
         if (var6 instanceof com.corrodinggames.rts.game.units.y) {
            com.corrodinggames.rts.game.units.y var7 = (com.corrodinggames.rts.game.units.y)var6;
            if (var7.cG) {
               if (var2 != null && var2 != var7.P) {
                  var2 = com.corrodinggames.rts.game.units.a.g;
               } else {
                  var2 = var7.P;
               }
            }
         }
      }

      return var2;
   }

   @Override
   public boolean b(am var1) {
      return true;
   }

   @Override
   public String d() {
      return this.b();
   }

   @Override
   public boolean s() {
      return true;
   }
}

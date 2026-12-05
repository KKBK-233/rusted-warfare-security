package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;
import java.util.ArrayList;

public class z extends s {
   as a;
   ArrayList b = new ArrayList();
   int c = 0;
   boolean d;
   com.corrodinggames.rts.game.units.y e = null;
   int f;

   public z(as var1) {
      super("s_" + var1.v());
      this.g = -9999.0F;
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
      return this.a;
   }

   @Override
   public u e() {
      return u.i;
   }

   @Override
   public t f() {
      return com.corrodinggames.rts.gameFramework.l.at() && !com.corrodinggames.rts.gameFramework.f.g.bO ? t.h : t.g;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public boolean c(am var1, boolean var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (!var2) {
         if (var3.bS.q() == 1) {
            return false;
         }

         boolean var4 = false;

         for (am var6 : am.bE) {
            if (var6.cG && var6.r() != this.a) {
               var3.bS.l(var6);
               var4 = true;
            }
         }

         if (!var4) {
            return false;
         }
      } else {
         for (am var8 : am.bE) {
            if (var8.cG && var8.r() == this.a) {
               var3.bS.l(var8);
            }
         }
      }

      return true;
   }

   @Override
   public String d() {
      String var1 = "UnitInfo";
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      return this.e instanceof com.corrodinggames.rts.game.units.h ? "Editor" : "" + this.a.e() + " x" + this.c;
   }

   @Override
   public String b() {
      return "UnitInfo";
   }

   @Override
   public String w(am var1) {
      return this.e instanceof com.corrodinggames.rts.game.units.h ? "Editor" : this.a.e();
   }

   @Override
   public boolean h_() {
      return true;
   }

   @Override
   public boolean s() {
      return true;
   }

   @Override
   public boolean u() {
      return true;
   }

   @Override
   public boolean C() {
      return true;
   }

   @Override
   public String a() {
      String var1 = "";
      if (this.e instanceof com.corrodinggames.rts.game.units.h) {
         return "";
      }

      if (this.d) {
         var1 = "(Left click to exclusively select / Right click to unselect)\n";
      }

      return var1 + this.a.f();
   }

   public void K() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (this.f != var1.bS.Y) {
         this.f = var1.bS.Y;
         this.c = 0;
         this.d = false;
         this.e = null;
         am[] var2 = var1.bS.bZ.a();
         int var3 = 0;

         for (int var4 = var1.bS.bZ.size(); var3 < var4; var3++) {
            am var5 = var2[var3];
            if (var5 instanceof com.corrodinggames.rts.game.units.y) {
               com.corrodinggames.rts.game.units.y var6 = (com.corrodinggames.rts.game.units.y)var5;
               if (var6.cG) {
                  if (var6.r() == this.a) {
                     this.c++;
                     if (this.e == null) {
                        this.e = var6;
                     }
                  } else {
                     this.d = true;
                  }
               }
            }
         }
      }
   }

   @Override
   public float m_() {
      return this.g - this.c;
   }

   @Override
   public boolean G() {
      return true;
   }

   @Override
   public boolean o_() {
      return true;
   }
}

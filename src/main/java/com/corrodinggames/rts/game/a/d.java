package com.corrodinggames.rts.game.a;

import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.as;
import java.util.ArrayList;
import java.util.Collections;

public abstract class d {
   String b;
   public ArrayList c;
   private ArrayList a;

   public d(a var1, String var2) {
      this.d = var1;
      this.c = new ArrayList();
      this.a = new ArrayList();
      this.b = var2;
      var1.bq.add(this);
   }

   public boolean b(as var1) {
      for (e var3 : this.c) {
         if (var3.a == var1) {
            return true;
         }
      }

      return false;
   }

   public abstract boolean a(as var1);

   public float c(as var1) {
      return 10.0F;
   }

   public ArrayList a() {
      Collections.shuffle(this.a);
      return this.a;
   }

   public void b() {
      this.c = new ArrayList();
      float var1 = 0.0F;

      for (as var3 : ar.ae) {
         if (this.a(var3)) {
            float var4 = this.c(var3);
            var1 += var4;
            this.c.add(new e(this, var3, var4));
         }
      }

      this.a = new ArrayList(this.c);
      if (this.c.size() == 0) {
         com.corrodinggames.rts.gameFramework.l.e("AI: rebuildUnitMix: no units in unitMix:" + this.b);
      }
   }

   public as c() {
      return this.a(null, -1);
   }

   public as a(ao var1) {
      return this.a(var1, -1);
   }

   public boolean a(as var1, ao var2) {
      if (var2 == null) {
         return true;
      }

      ao var3 = var1.o();
      if (var3 == ao.g) {
         var3 = ao.b;
      }

      if (var3 == ao.h) {
         var3 = ao.f;
      }

      return var3 == var2;
   }

   public as a(ao var1, int var2) {
      if (this.c.size() == 0) {
         com.corrodinggames.rts.gameFramework.l.e("AI: getRandomUnitType: no units in unitMix:" + this.b);
         return null;
      }

      float var3 = 0.0F;
      int var4 = 0;

      for (e var6 : this.c) {
         if (this.a(var6.a, var1) && (var2 == -1 || var6.a.c() <= var2)) {
            var3 += var6.b;
            var4++;
         }
      }

      if (var4 == 0) {
         return null;
      }

      float var9 = com.corrodinggames.rts.gameFramework.f.c(0.0F, var3);
      float var10 = 0.0F;

      for (e var8 : this.c) {
         if (this.a(var8.a, var1) && (var2 == -1 || var8.a.c() <= var2)) {
            var10 += var8.b;
            if (var10 > var9) {
               return var8.a;
            }
         }
      }

      com.corrodinggames.rts.gameFramework.l.e(
         "Did not find getRandomUnit, this should only happen very rarely, name:"
            + this.b
            + " unitMix.size:"
            + this.c.size()
            + " minPrice:"
            + var2
            + " movementType:"
            + var1
            + " totalUnits:"
            + var4
      );
      return ((e)this.c.get(this.c.size() - 1)).a;
   }
}

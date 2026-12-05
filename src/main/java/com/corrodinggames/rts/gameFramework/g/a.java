package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.n;
import com.corrodinggames.rts.gameFramework.l;
import java.util.ArrayList;

public class a {
   private final f a;
   private final c b;
   private final ArrayList c = new ArrayList();

   public a() {
      this(f.a, com.corrodinggames.rts.gameFramework.g.c.a);
   }

   public a(f var1, c var2) {
      this.a = var1;
      this.b = var2;
   }

   public void a() {
      if (this.a != f.a) {
         ArrayList var1 = n.b(false);
         if (this.b == com.corrodinggames.rts.gameFramework.g.c.a) {
            for (n var3 : var1) {
               this.c.add(new e(var3));
            }
         } else if (this.b == com.corrodinggames.rts.gameFramework.g.c.b) {
            for (Integer var4 : n.f()) {
               ArrayList var5 = new ArrayList();

               for (n var7 : var1) {
                  if (var7.r == var4) {
                     var5.add(var7);
                  }
               }

               this.c.add(new b(var4, var5));
            }
         } else if (this.b == com.corrodinggames.rts.gameFramework.g.c.c) {
            int var10 = 0;
            ArrayList var12 = n.f();

            for (Integer var16 : var12) {
               ArrayList var19 = new ArrayList();

               for (n var8 : var1) {
                  if (var8.r == var16) {
                     var19.add(var8);
                  }
               }

               if (var10 < var19.size()) {
                  var10 = var19.size();
               }
            }

            if (var10 <= 1) {
               for (n var17 : var1) {
                  this.c.add(new e(var17));
               }
            } else {
               for (Integer var18 : var12) {
                  ArrayList var20 = new ArrayList();

                  for (n var24 : var1) {
                     if (var24.r == var18) {
                        var20.add(var24);
                     }
                  }

                  this.c.add(new b(var18, var20));

                  for (n var25 : var20) {
                     this.c.add(new e(var25));
                  }
               }
            }
         }

         this.b();
      }
   }

   public void b() {
      for (d var2 : this.c) {
         var2.b(this.a);
      }
   }

   public void c() {
      int var1 = this.a.ordinal() + 1;
      if (var1 >= f.values().length) {
         var1 = 0;
      }

      f var2 = f.values()[var1];
      c var3 = com.corrodinggames.rts.gameFramework.g.c.c;
      l var4 = l.B();
      var4.a(var2, var3);
   }

   public String a(d var1) {
      return this.b == com.corrodinggames.rts.gameFramework.g.c.c && var1 instanceof e ? "   " + a(this.a, d.b(var1)) : a(this.a, d.b(var1));
   }

   public static String a(f var0, int var1) {
      switch (var0) {
         case a:
            return "" + var1;
         case b:
            return "+" + com.corrodinggames.rts.game.units.custom.e.a.c.D.a(var1, true);
         default:
            return com.corrodinggames.rts.game.units.custom.e.a.c.D.a(var1, true);
      }
   }

   public ArrayList d() {
      return this.c;
   }

   public f e() {
      return this.a;
   }

   public c f() {
      return this.b;
   }
}

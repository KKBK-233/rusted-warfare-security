package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.n;
import java.util.ArrayList;

public class b extends d {
   private final String a;
   private final int b;
   private final ArrayList c;

   public b(int var1, ArrayList var2) {
      this.b = var1;
      this.c = var2;
      this.a = "Team " + n.a(var1);
   }

   @Override
   public boolean a() {
      return true;
   }

   @Override
   public String b() {
      return this.a;
   }

   @Override
   public int c() {
      return n.i(this.b);
   }

   @Override
   public int d() {
      return n.i(this.b);
   }

   @Override
   public int a(f var1) {
      int var2 = 0;

      for (n var4 : this.c) {
         var2 += var1.a(var4);
      }

      return var2;
   }
}

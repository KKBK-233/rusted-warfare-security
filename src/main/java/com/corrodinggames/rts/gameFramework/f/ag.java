package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;

public class ag extends ai {
   public Paint a;
   public int b;

   ag(ae var1, String var2, Paint var3) {
      super(var1, var2);
      this.c = var1;
      this.b = 0;
      this.a = var3;
   }

   ag(ae var1, String var2, Paint var3, int var4) {
      super(var1, var2);
      this.c = var1;
      this.b = 0;
      this.a = var3;
      this.b = var4;
   }

   @Override
   public Paint b(Paint var1) {
      if (this.a == null) {
         if (this.b != 0) {
            ae.f.a(var1);
            ae.f.b(this.b);
            return ae.f;
         } else {
            return var1;
         }
      } else if (this.b != 0) {
         ae.f.a(this.a);
         ae.f.b(this.b);
         return ae.f;
      } else {
         return this.a;
      }
   }

   public ag a(String var1) {
      return new ag(this.c, var1, this.a, this.b);
   }
}

package com.corrodinggames.rts.gameFramework;

public class ag extends af {
   int e;

   @Override
   public boolean a(af var1) {
      if (!(var1 instanceof ag)) {
         return false;
      }

      ag var2 = (ag)var1;
      return this.e != var2.e ? false : super.a(var1);
   }

   @Override
   public boolean a() {
      if (ac.b.a(this.e, this.b, false)) {
         if (!this.c) {
            this.c = true;
            return true;
         } else {
            return false;
         }
      } else {
         if (ac.b.a(this.e, this.b, true)) {
            this.c = true;
         } else if (this.c) {
            this.c = false;
         }

         return false;
      }
   }

   @Override
   public boolean b() {
      return ac.b.a(this.e, this.b, false);
   }

   @Override
   public String c() {
      return this.e == 0 ? "" : ac.b.c(this.e, this.b);
   }

   @Override
   public boolean d() {
      return this.e == 0;
   }
}

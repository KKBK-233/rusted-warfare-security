package com.corrodinggames.rts.gameFramework;

import java.util.ArrayList;

enum at {
   a,
   b,
   c;

   String[] d;

   at() {
   }

   void a() {
      this.d = com.corrodinggames.rts.gameFramework.e.a.a(this.d(), false);
      if (this.d == null) {
         this.d = new String[0];
         l.n("Failed to open music folder: " + this.d());
      } else {
         l var1 = l.B();
         ArrayList var2 = new ArrayList();

         for (String var6 : this.d) {
            var6 = com.corrodinggames.rts.gameFramework.e.a.o(var6);
            if (am.a(this.a(var6), true) != null) {
               l.e("Loaded track:" + var6);
               var2.add(var6);
            } else {
               l.b("Skipping track:" + var6);
            }

            var1.a("music", false);
         }

         this.d = var2.toArray(new String[0]);
      }
   }

   String[] b() {
      return this.d;
   }

   static void c() {
      a.a();
      b.a();
      c.a();
   }

   abstract String d();

   String a(String var1) {
      return this.d() + "/" + var1;
   }
}

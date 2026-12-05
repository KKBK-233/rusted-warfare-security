package com.corrodinggames.rts.gameFramework.utility;

public class ae {
   static Object a = new Object();
   static ag b = new ag();
   static af c;

   public static boolean a() {
      return com.corrodinggames.rts.gameFramework.l.at();
   }

   public static af a(String var0) {
      if (ag.i(var0)) {
         return b;
      }

      if (a() && com.corrodinggames.rts.gameFramework.utility.a.a.l(var0)) {
         if (c == null) {
            synchronized (a) {
               if (c == null) {
                  c = new com.corrodinggames.rts.gameFramework.utility.a.a();
               }
            }
         }

         return c;
      } else {
         return null;
      }
   }

   public static af b(String var0) {
      if (a() && com.corrodinggames.rts.gameFramework.utility.a.a.l(var0)) {
         if (c == null) {
            synchronized (a) {
               if (c == null) {
                  c = new com.corrodinggames.rts.gameFramework.utility.a.a();
               }
            }
         }

         return c;
      } else {
         return null;
      }
   }

   public static void c(String var0) {
      if (b != null && ag.i(var0)) {
         b.k(var0);
      }
   }

   public static void b() {
      if (b != null) {
         b.a();
      }

      if (c != null) {
         c.a();
      }
   }
}

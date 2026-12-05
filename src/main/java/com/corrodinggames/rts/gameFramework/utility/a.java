package com.corrodinggames.rts.gameFramework.utility;

import android.os.Looper;
import java.util.TreeMap;
import java.util.Map.Entry;

public class a extends Error {
   private a(c var1) {
      super("Application Not Responding", var1);
   }

   @Override
   public Throwable fillInStackTrace() {
      this.setStackTrace(new StackTraceElement[0]);
      return this;
   }

   static a a(String var0, boolean var1) {
      Thread var2 = Looper.b().e();
      TreeMap var3 = new TreeMap(new a$1(var2));

      for (Entry var5 : Thread.getAllStackTraces().entrySet()) {
         if (var5.getKey() == var2 || ((Thread)var5.getKey()).getName().startsWith(var0) && (var1 || ((StackTraceElement[])var5.getValue()).length > 0)) {
            var3.put(var5.getKey(), var5.getValue());
         }
      }

      if (!var3.containsKey(var2)) {
         var3.put(var2, var2.getStackTrace());
      }

      c var7 = null;

      for (Entry var6 : var3.entrySet()) {
         b var10002 = new b(a((Thread)var6.getKey()), (StackTraceElement[])var6.getValue(), null);
         var10002.getClass();
         var7 = new c(var10002, var7, null);
      }

      return new a(var7);
   }

   static a a() {
      Thread var0 = Looper.b().e();
      StackTraceElement[] var1 = var0.getStackTrace();
      return new a(new c(new b(a(var0), var1, null), null, null));
   }

   private static String a(Thread var0) {
      return var0.getName() + " (state = " + var0.getState() + ")";
   }
}

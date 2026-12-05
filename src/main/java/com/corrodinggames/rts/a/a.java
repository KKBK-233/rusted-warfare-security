package com.corrodinggames.rts.a;

import com.corrodinggames.librocket.scripts.ScriptEngine;
import com.corrodinggames.librocket.scripts.ScriptEngine$Action;
import com.corrodinggames.rts.gameFramework.l;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Locale;

public class a implements Runnable {
   public ServerSocket a;
   public boolean b = true;
   public static boolean c = false;
   public static boolean d = false;
   static ArrayList e = new ArrayList();

   public static strictfp boolean a() {
      return c;
   }

   public static strictfp void a(String var0) {
      c = true;
      e.add(var0);
   }

   public static strictfp void b() {
      if (e.size() != 0) {
         a$1 var0 = new a$1();
         Thread var1 = new Thread(var0);
         var1.start();
      }
   }

   public static strictfp void a(int var0, String var1) {
      try {
         c = true;
         l.aT = true;
         a var2 = new a();
         if (var0 != -1) {
            var2.a = new ServerSocket(var0);
            Thread var3 = new Thread(var2);
            var3.start();
         }
      } catch (IOException var4) {
         throw new RuntimeException(var4);
      }
   }

   private strictfp a() {
   }

   @Override
   public strictfp void run() {
      try {
         while (this.b) {
            Socket var1 = this.a.accept();

            try {
               var1.setTcpNoDelay(true);
               b var2 = new b(this, var1);
               Thread var3 = new Thread(var2);
               var3.run();
            } catch (IOException var4) {
               l.e("Got IOException on debugSocket connection");
               var4.printStackTrace();
               throw new RuntimeException(var4);
            }
         }
      } catch (IOException var5) {
         throw new RuntimeException(var5);
      }
   }

   public static strictfp String b(String var0) {
      String var2 = null;
      Object var3 = null;
      int var4 = var0.indexOf(" ");
      if (var4 == -1) {
         var4 = var0.length();
      }

      String var1 = var0.substring(0, var4).toLowerCase(Locale.ENGLISH);
      if (var4 != -1 && var0.length() >= var4 + 1) {
         var2 = var0.substring(var4 + 1);
         var3 = var2.split(" ");
      }

      if (ScriptEngine.getInstance() == null) {
         l.b("DebugSocketConnection: waiting for ScriptEngine to start....");

         for (int var5 = 0; var5 < 100; var5++) {
            if (ScriptEngine.getInstance() != null) {
               l.b("started");
               break;
            }

            try {
               Thread.sleep(100L);
            } catch (InterruptedException var12) {
               var12.printStackTrace();
            }
         }
      }

      if (var1.equalsIgnoreCase("ping")) {
         return "pong";
      }

      if (var1.equalsIgnoreCase("crash")) {
         throw new RuntimeException("test crash");
      }

      if (var1.equalsIgnoreCase("script")) {
         if (var2 == null) {
            return "argString==null";
         }

         ScriptEngine var15 = ScriptEngine.getInstance();
         ScriptEngine$Action var16 = var15.addScriptToQueue(var2);
         boolean var17 = false;
         String var18 = var16.waitForCompletionOrCrash(var17);
         return var18 == null ? "done" : var18;
      } else {
         if (!var1.equalsIgnoreCase("function") && !var1.equalsIgnoreCase("functionNoTimeout")) {
            return "unknown command";
         }

         if (var2 == null) {
            return "argString==null";
         }

         ScriptEngine var14 = ScriptEngine.getInstance();
         String var6 = var2;
         a$2 var7 = new a$2(var14, var6);
         ScriptEngine$Action var8 = var14.addRunnableToQueue(var7);
         var8.tryToCatchCrash = true;
         boolean var9 = false;
         if (var1.equalsIgnoreCase("functionNoTimeout")) {
            var9 = true;
         }

         String var10 = var8.waitForCompletionOrCrash(var9);
         if (var10 == null) {
            String var20 = "ok\n";
            if (var7.c == null) {
               var20 = var20 + "<NULL>";
            } else {
               var20 = var20 + "" + var7.c;
            }

            return var20 + "\u0000";
         } else {
            String var11 = "crash\n";
            var11 = var11 + var10;
            return var11 + "\u0000";
         }
      }
   }
}

package com.corrodinggames.rts.gameFramework.j;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ao implements Runnable {
   public final boolean a = false;
   public static boolean b = true;
   private final ad r;
   volatile boolean c = true;
   ServerSocket d;
   int e;
   boolean f;
   long g = -1L;
   final boolean h = false;
   final boolean i = true;
   final Object j = new Object();
   ArrayList k = new ArrayList();
   final Object l = new Object();
   int m = 0;
   int n = 0;
   boolean o;
   boolean p;
   boolean q;

   strictfp ao(ad var1) {
      this.r = var1;
   }

   public strictfp boolean a(InetAddress var1, boolean var2) {
      if (var1 == null) {
         com.corrodinggames.rts.gameFramework.l.e("isIpAllowed: inetAddress==null");
         return true;
      }

      if (!b) {
         return true;
      }

      long var3 = System.currentTimeMillis();
      if (var3 > this.g + 60000L) {
         this.g = var3;
         synchronized (this.l) {
            this.k.clear();
         }

         this.m = 0;
         this.n = 0;
         this.o = false;
         this.p = false;
         this.q = false;
      }

      synchronized (this.l) {
         boolean var6 = false;

         for (ap var8 : this.k) {
            if (var1.equals(var8.a)) {
               var8.b++;
               byte var9 = 30;
               if (this.n > 100) {
                  var9 = 10;
               }

               if (this.n > 250) {
                  var9 = 5;
               }

               if (var8.b > var9) {
                  if (!var8.c) {
                     var8.c = true;
                     com.corrodinggames.rts.gameFramework.l.e("DOS: Too many attempts:" + var8.b + " ip:" + var1.toString());
                  }

                  if (var8.b > 300 && !var8.d) {
                     var8.d = true;
                     com.corrodinggames.rts.gameFramework.l.e("DOS: Excessive attempts:" + var8.b + " ip:" + var1.toString());
                  }

                  return false;
               }

               var6 = true;
               break;
            }
         }

         if (!var6) {
            if (var2) {
               this.m++;
            }

            if (this.k.size() > 200) {
               ap var16 = null;

               for (ap var22 : this.k) {
                  if (var16 == null || var16.b > var22.b) {
                     var16 = var22;
                  }
               }

               if (var16 != null) {
                  this.k.remove(var16);
               }
            }

            ap var17 = new ap(this);
            var17.a = var1;
            this.k.add(var17);
         }
      }

      if (this.m > 500) {
         if (!this.p) {
            this.p = true;
            com.corrodinggames.rts.gameFramework.l.e("DOS: Too many unique attempts: " + this.m + ". udp:" + this.f);
         }

         return false;
      } else {
         int var14 = 0;
         int var15 = 0;

         for (c var21 : this.r.aM) {
            var15++;
            if (var21.e != null && var1.equals(var21.e)) {
               var14++;
            }
         }

         byte var19 = 20;
         if (var15 > 150) {
            var19 = 10;
         }

         if (var15 > 200) {
            var19 = 5;
         }

         if (var14 > var19) {
            if (!this.q) {
               this.q = true;
               com.corrodinggames.rts.gameFramework.l.e("DOS: Too open connections from same ip:" + var1.toString() + " (count:" + var14 + ") max:" + var19);
            }

            return false;
         } else if (var15 > 300) {
            if (!this.o) {
               this.o = true;
               com.corrodinggames.rts.gameFramework.l.e("DOS: Too open connections locking down:" + var1.toString() + " (count:" + var15 + ")");
            }

            return false;
         } else {
            this.n++;
            return true;
         }
      }
   }

   public strictfp void a() {
      this.r.d("Recreating server socket " + (this.f ? "udp" : "tcp"));
      synchronized (this.j) {
         if (this.d != null) {
            try {
               this.d.close();
            } catch (IOException var4) {
               var4.printStackTrace();
            }

            this.d = null;
         }

         if (!this.c) {
            throw new IOException("recreate on non-active socket");
         }

         this.a(this.f);
      }
   }

   public strictfp void a(boolean var1) {
      this.e = this.r.m;
      this.r.d("starting socket.. " + (var1 ? "udp" : "tcp") + " port: " + this.e);
      this.f = var1;
      if (!var1) {
         this.d = new ServerSocket(this.e);
      } else {
         a.a.b var2 = new a.a.b(this.r.m, 0, null, true);
         var2.a(new ao$1(this));
         this.d = var2;
      }
   }

   @Override
   public strictfp void run() {
      com.corrodinggames.rts.gameFramework.l.aq();
      Thread.currentThread().setName("NewConnectionWorker-" + (this.f ? "udp" : "tcp") + " - " + this.e);
      int var1 = 0;
      int var2 = 0;
      this.r.d("reading..");

      while (this.c) {
         Socket var3;
         try {
            var3 = this.d.accept();
         } catch (IOException var10) {
            if (!this.c) {
               com.corrodinggames.rts.gameFramework.l.e("ServerSocket-accept(" + (this.f ? "udp" : "tcp") + "): Got expected IOException after closed socket");
               break;
            }

            com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
            var1++;
            com.corrodinggames.rts.gameFramework.l.e(
               "ServerSocket-accept(" + (this.f ? "udp" : "tcp") + ") failed: " + var10.getMessage() + " (closed:" + this.d.isClosed() + ")"
            );
            if (var1 > 100) {
               com.corrodinggames.rts.gameFramework.l.e("Too many server socket fails");
               this.b();
               return;
            }

            try {
               this.a();
            } catch (IOException var9) {
               var9.printStackTrace();
               com.corrodinggames.rts.gameFramework.l.B().i("Warning server socket got closed and could not be recreated");
               this.b();
               return;
            }

            if (var2 < 3) {
               int var6 = var5.bX.D();
               if (var6 > 0) {
                  String var7 = "Warning: server socket got closed and needed to be recreated, players were likely disconnected (but can rejoin).";
                  if (com.corrodinggames.rts.gameFramework.l.aZ) {
                     var7 = var7 + "\n This likely due to iOS removing sockets of background apps. Avoid minimising the game when hosting.";
                  }

                  com.corrodinggames.rts.gameFramework.l.B().i(var7);
                  var2++;
               }
            }
            continue;
         }

         try {
            var3.setTcpNoDelay(true);
            var3.setSoTimeout(15000);
            String var4 = "<unknown>";
            InetAddress var11 = var3.getInetAddress();
            if (var11 != null) {
               var4 = var11.getHostAddress();
            }

            if (!this.a(var11, true)) {
               var3.close();
            } else {
               c var12 = new c(this.r, var3);
               String var13 = "Accepted new connection id:" + var12.c + ".. (ip:" + var4 + ")";
               if (this.f) {
                  var13 = var13 + " (udp)";
               }

               this.r.d(var13);
               var12.h = this.f;
               var12.e = var11;
               var12.d();
               this.r.aM.add(var12);
            }
         } catch (IOException var8) {
            com.corrodinggames.rts.gameFramework.l.e("Got IOException on new player connection");
            var8.printStackTrace();
         }
      }
   }

   public strictfp void b() {
      synchronized (this.j) {
         this.c = false;
         if (this.d != null) {
            try {
               this.d.close();
            } catch (IOException var4) {
               var4.printStackTrace();
            }

            this.d = null;
         }
      }
   }
}

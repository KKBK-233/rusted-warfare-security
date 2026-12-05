package com.corrodinggames.rts.gameFramework.k;

import java.util.PriorityQueue;

public final class d extends j {
   public static int a;
   public static int b;
   public static int c;
   public static int d;
   public static int e;
   public static int f;
   public static int g;
   public static double h;
   public static double i;
   int j;
   int k;
   int l;
   int m;
   int n;
   n[] o = new n[975];
   com.corrodinggames.rts.gameFramework.utility.m p = new com.corrodinggames.rts.gameFramework.utility.m(100);
   final PriorityQueue q = new PriorityQueue();
   final com.corrodinggames.rts.gameFramework.utility.m r = new com.corrodinggames.rts.gameFramework.utility.m(300);
   int s;
   int t;
   public static int u;

   private strictfp void c() {
      if (this.k == this.m) {
         this.d();
      } else {
         int var1 = this.n;
         n[] var2 = this.o;
         if (this.j == -2) {
            for (int var3 = 0; var3 <= var1; var3++) {
               n var4 = var2[var3];
               int var5 = var4.c;
               if (this.k == var5) {
                  this.j = var3;
                  this.k = var5;
                  return;
               }
            }
         }

         int var8 = -1;
         int var9 = Integer.MAX_VALUE;

         for (int var10 = 0; var10 <= var1; var10++) {
            n var6 = var2[var10];
            int var7 = var6.c;
            if (var9 > var7) {
               var8 = var10;
               var9 = var7;
            }
         }

         if (this.k != var9) {
            g++;
         }

         this.j = var8;
         this.k = var9;
      }
   }

   private strictfp void a(int var1, n var2) {
      this.o[var1] = var2;
      int var3 = var2.c;
      if (this.j == -1 || this.k >= var3) {
         if (this.k > var3) {
         }

         if (this.k != var3) {
            g++;
         }

         this.j = var1;
         this.k = var3;
      }

      if (this.l == -1 || this.m < var3) {
         this.l = var1;
         this.m = var3;
      }
   }

   private strictfp void d() {
      this.j = -1;
      this.k = Integer.MAX_VALUE;
      this.l = -1;
      this.m = Integer.MIN_VALUE;

      for (int var1 = 0; var1 <= this.n; var1++) {
         n var2 = this.o[var1];
         if (var2 == null) {
            com.corrodinggames.rts.gameFramework.l.e("n:" + var1);
            com.corrodinggames.rts.gameFramework.l.e("lowestBufferLastIndex:" + this.n);
            throw new RuntimeException("null with n:" + var1 + ", lowestBufferLastIndex:" + this.n);
         }

         int var3 = var2.c;
         if (this.k > var3) {
            this.j = var1;
            this.k = var3;
         }

         if (this.m < var3) {
            this.l = var1;
            this.m = var3;
         }
      }
   }

   private strictfp void e() {
      if (this.n < 30) {
         n var3 = (n)this.q.poll();
         if (var3 != null) {
            this.b(var3);
         }

         n var2 = (n)this.q.peek();
         if (var2 != null) {
            this.s = var2.c;
         }
      } else {
         this.s = Integer.MAX_VALUE;
         n var1 = (n)this.q.peek();
         if (var1 != null) {
            this.s = var1.c;
         }
      }
   }

   public strictfp d() {
      this.f();
   }

   private strictfp void b(n var1) {
      this.n++;
      this.a(this.n, var1);
      if (this.n > a) {
         a = this.n;
      }
   }

   private strictfp void c(n var1) {
      this.q.offer(var1);
      if (var1.c < this.s) {
         this.s = var1.c;
      }

      if (this.q.size() > b) {
         b = this.q.size();
      }
   }

   @Override
   public strictfp void a(n var1) {
      d++;
      boolean var2 = false;
      if (this.n < this.o.length - 1) {
         var2 = true;
      }

      if (var2) {
         if (var1.c <= this.s) {
            this.b(var1);
         } else {
            this.c(var1);
         }
      } else if (var1.c < this.m) {
         n var3 = this.o[this.l];
         this.o[this.l] = var1;
         this.d();
         this.c(var3);
      } else {
         this.c(var1);
      }
   }

   @Override
   public strictfp n a() {
      if (this.j == -2) {
         int var1 = this.k;
         this.c();
         this.t++;
         if (u < this.t) {
            u = this.t;
         }

         e++;
         if (var1 == this.k) {
            f++;
         }
      } else {
         this.t = 0;
      }

      if (this.k < this.s && this.j != -1) {
         n[] var4 = this.o;
         n var2 = var4[this.j];
         if (this.n != this.j) {
            var4[this.j] = var4[this.n];
            var4[this.n] = null;
         } else {
            var4[this.n] = null;
         }

         this.n--;
         this.j = -2;
         return var2;
      } else {
         n var3 = (n)this.q.poll();
         this.e();
         return var3;
      }
   }

   @Override
   public strictfp void b() {
      this.a((m)null);
   }

   public strictfp void a(m var1) {
      for (int var2 = 0; var2 < this.o.length; var2++) {
         if (this.o[var2] != null) {
            if (var1 != null) {
               var1.a(this.o[var2]);
            }

            this.o[var2] = null;
         }
      }

      this.n = -1;

      for (n var3 : this.q) {
         if (var1 != null) {
            var1.a(var3);
         }
      }

      this.q.clear();
      this.f();
   }

   private strictfp void f() {
      this.j = -1;
      this.k = Integer.MAX_VALUE;
      this.l = -1;
      this.m = Integer.MIN_VALUE;
      this.s = Integer.MAX_VALUE;
   }
}

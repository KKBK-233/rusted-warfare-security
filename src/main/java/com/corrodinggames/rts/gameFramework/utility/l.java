package com.corrodinggames.rts.gameFramework.utility;

import java.io.IOException;
import java.io.Reader;

public class l extends Reader {
   private Reader a;
   private char[] b;
   private int c;
   private int d;
   private int e = -1;
   private int f = -1;

   public l(Reader var1) {
      this(var1, 8192);
   }

   public l(Reader var1, int var2) {
      super(var1);
      if (var2 <= 0) {
         throw new IllegalArgumentException("size <= 0");
      }

      this.a = var1;
      this.b = new char[var2];
   }

   @Override
   public void close() {
      synchronized (this.lock) {
         if (!this.c()) {
            this.a.close();
            this.b = null;
         }
      }
   }

   private int b() {
      if (this.e != -1 && this.c - this.e < this.f) {
         if (this.e == 0 && this.f > this.b.length) {
            int var3 = this.b.length * 2;
            if (var3 > this.f) {
               var3 = this.f;
            }

            char[] var2 = new char[var3];
            System.arraycopy(this.b, 0, var2, 0, this.b.length);
            this.b = var2;
         } else if (this.e > 0) {
            System.arraycopy(this.b, this.e, this.b, 0, this.b.length - this.e);
            this.c = this.c - this.e;
            this.d = this.d - this.e;
            this.e = 0;
         }

         int var4 = this.a.read(this.b, this.c, this.b.length - this.c);
         if (var4 != -1) {
            this.d += var4;
         }

         return var4;
      } else {
         int var1 = this.a.read(this.b, 0, this.b.length);
         if (var1 > 0) {
            this.e = -1;
            this.c = 0;
            this.d = var1;
         }

         return var1;
      }
   }

   private boolean c() {
      return this.b == null;
   }

   @Override
   public void mark(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      }

      synchronized (this.lock) {
         this.d();
         this.f = var1;
         this.e = this.c;
      }
   }

   private void d() {
      if (this.c()) {
         throw new IOException("BufferedReader is closed");
      }
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   @Override
   public int read() {
      synchronized (this.lock) {
         this.d();
         return this.c >= this.d && this.b() == -1 ? -1 : this.b[this.c++];
      }
   }

   public static void a(int var0, int var1, int var2) {
      if ((var1 | var2) < 0 || var1 > var0 || var0 - var1 < var2) {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public int read(char[] var1, int var2, int var3) {
      synchronized (this.lock) {
         this.d();
         a(var1.length, var2, var3);
         int var5 = var3;

         while (var5 > 0) {
            int var6 = this.d - this.c;
            if (var6 > 0) {
               int var7 = var6 >= var5 ? var5 : var6;
               System.arraycopy(this.b, this.c, var1, var2, var7);
               this.c += var7;
               var2 += var7;
               var5 -= var7;
            }

            if (var5 == 0 || var5 < var3 && !this.a.ready()) {
               break;
            }

            if ((this.e == -1 || this.c - this.e >= this.f) && var5 >= this.b.length) {
               int var11 = this.a.read(var1, var2, var5);
               if (var11 > 0) {
                  var5 -= var11;
                  this.e = -1;
               }
               break;
            }

            if (this.b() == -1) {
               break;
            }
         }

         int var10 = var3 - var5;
         return var10 <= 0 && var10 != var3 ? -1 : var10;
      }
   }

   public String a() {
      synchronized (this.lock) {
         this.d();
         if (this.c == this.d && this.b() == -1) {
            return null;
         }

         for (int var2 = this.c; var2 < this.d; var2++) {
            char var3 = this.b[var2];
            if (var3 <= '\r') {
               if (var3 == '\n') {
                  String var11 = new String(this.b, this.c, var2 - this.c);
                  this.c = var2 + 1;
                  return var11;
               }

               if (var3 == '\r') {
                  String var4 = new String(this.b, this.c, var2 - this.c);
                  this.c = var2 + 1;
                  if ((this.c < this.d || this.b() != -1) && this.b[this.c] == '\n') {
                     this.c++;
                  }

                  return var4;
               }
            }
         }

         char var9 = 0;
         StringBuilder var10 = new StringBuilder(80);
         var10.append(this.b, this.c, this.d - this.c);

         while (true) {
            this.c = this.d;
            if (var9 == '\n') {
               return var10.toString();
            }

            if (this.b() == -1) {
               return var10.length() <= 0 && var9 == 0 ? null : var10.toString();
            }

            for (int var12 = this.c; var12 < this.d; var12++) {
               char var5 = this.b[var12];
               if (var9 != 0) {
                  if (var9 == '\r' && var5 == '\n') {
                     if (var12 > this.c) {
                        var10.append(this.b, this.c, var12 - this.c - 1);
                     }

                     this.c = var12 + 1;
                     return var10.toString();
                  }

                  if (var12 > this.c) {
                     var10.append(this.b, this.c, var12 - this.c - 1);
                  }

                  this.c = var12;
                  return var10.toString();
               }

               if (var5 == '\n' || var5 == '\r') {
                  var9 = var5;
               }
            }

            if (var9 == 0) {
               var10.append(this.b, this.c, this.d - this.c);
            } else {
               var10.append(this.b, this.c, this.d - this.c - 1);
            }

            try {
               Thread.sleep(5L);
            } catch (InterruptedException var7) {
            }
         }
      }
   }

   @Override
   public boolean ready() {
      synchronized (this.lock) {
         this.d();
         return this.d - this.c > 0 || this.a.ready();
      }
   }

   @Override
   public void reset() {
      synchronized (this.lock) {
         this.d();
         if (this.e == -1) {
            throw new IOException("Invalid mark");
         }

         this.c = this.e;
      }
   }

   @Override
   public long skip(long var1) {
      if (var1 < 0L) {
         throw new IllegalArgumentException("byteCount < 0: " + var1);
      }

      synchronized (this.lock) {
         this.d();
         if (var1 < 1L) {
            return 0L;
         }

         if (this.d - this.c >= var1) {
            this.c = (int)(this.c + var1);
            return var1;
         }

         long var4 = this.d - this.c;

         for (this.c = this.d; var4 < var1; this.c = this.d) {
            if (this.b() == -1) {
               return var4;
            }

            if (this.d - this.c >= var1 - var4) {
               this.c = (int)(this.c + (var1 - var4));
               return var1;
            }

            var4 += this.d - this.c;
         }

         return var1;
      }
   }
}

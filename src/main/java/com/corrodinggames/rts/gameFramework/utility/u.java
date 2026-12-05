package com.corrodinggames.rts.gameFramework.utility;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

public final class u extends AbstractList implements Serializable, Cloneable, RandomAccess {
   public static final com.corrodinggames.rts.game.units.am[] a = new com.corrodinggames.rts.game.units.am[0];
   public int b;
   transient com.corrodinggames.rts.game.units.am[] c = a;

   public com.corrodinggames.rts.game.units.am[] a() {
      return this.c;
   }

   public boolean a(com.corrodinggames.rts.game.units.am var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var3 == var2.length) {
         com.corrodinggames.rts.game.units.am[] var4 = new com.corrodinggames.rts.game.units.am[var3 + (var3 < 6 ? 12 : var3 >> 1)];
         System.arraycopy(var2, 0, var4, 0, var3);
         var2 = var4;
         this.c = var4;
      }

      var2[var3] = var1;
      this.b = var3 + 1;
      this.modCount++;
      return true;
   }

   public final void b(com.corrodinggames.rts.game.units.am var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var3 == var2.length) {
         com.corrodinggames.rts.game.units.am[] var4 = new com.corrodinggames.rts.game.units.am[var3 + (var3 < 6 ? 12 : var3 >> 1)];
         System.arraycopy(var2, 0, var4, 0, var3);
         var2 = var4;
         this.c = var4;
      }

      var2[var3] = var1;
      this.b = var3 + 1;
   }

   public void a(int var1, com.corrodinggames.rts.game.units.am var2) {
      com.corrodinggames.rts.game.units.am[] var3 = this.c;
      int var4 = this.b;
      if (var1 > var4 || var1 < 0) {
         a(var1, var4);
      }

      if (var4 < var3.length) {
         System.arraycopy(var3, var1, var3, var1 + 1, var4 - var1);
      } else {
         com.corrodinggames.rts.game.units.am[] var5 = new com.corrodinggames.rts.game.units.am[c(var4)];
         System.arraycopy(var3, 0, var5, 0, var1);
         System.arraycopy(var3, var1, var5, var1 + 1, var4 - var1);
         var3 = var5;
         this.c = var5;
      }

      var3[var1] = var2;
      this.b = var4 + 1;
      this.modCount++;
   }

   private static int c(int var0) {
      int var1 = var0 < 6 ? 12 : var0 >> 1;
      return var0 + var1;
   }

   @Override
   public boolean addAll(Collection var1) {
      com.corrodinggames.rts.game.units.am[] var2 = (com.corrodinggames.rts.game.units.am[])var1.toArray();
      int var3 = var2.length;
      if (var3 == 0) {
         return false;
      }

      com.corrodinggames.rts.game.units.am[] var4 = this.c;
      int var5 = this.b;
      int var6 = var5 + var3;
      if (var6 > var4.length) {
         int var7 = c(var6 - 1);
         com.corrodinggames.rts.game.units.am[] var8 = new com.corrodinggames.rts.game.units.am[var7];
         System.arraycopy(var4, 0, var8, 0, var5);
         var4 = var8;
         this.c = var8;
      }

      System.arraycopy(var2, 0, var4, var5, var3);
      this.b = var6;
      this.modCount++;
      return true;
   }

   @Override
   public boolean addAll(int var1, Collection var2) {
      int var3 = this.b;
      if (var1 > var3 || var1 < 0) {
         a(var1, var3);
      }

      com.corrodinggames.rts.game.units.am[] var4 = (com.corrodinggames.rts.game.units.am[])var2.toArray();
      int var5 = var4.length;
      if (var5 == 0) {
         return false;
      }

      com.corrodinggames.rts.game.units.am[] var6 = this.c;
      int var7 = var3 + var5;
      if (var7 <= var6.length) {
         System.arraycopy(var6, var1, var6, var1 + var5, var3 - var1);
      } else {
         int var8 = c(var7 - 1);
         com.corrodinggames.rts.game.units.am[] var9 = new com.corrodinggames.rts.game.units.am[var8];
         System.arraycopy(var6, 0, var9, 0, var1);
         System.arraycopy(var6, var1, var9, var1 + var5, var3 - var1);
         var6 = var9;
         this.c = var9;
      }

      System.arraycopy(var4, 0, var6, var1, var5);
      this.b = var7;
      this.modCount++;
      return true;
   }

   static IndexOutOfBoundsException a(int var0, int var1) {
      throw new IndexOutOfBoundsException("Invalid index " + var0 + ", size is " + var1);
   }

   @Override
   public void clear() {
      if (this.b != 0) {
         Arrays.fill(this.c, 0, this.b, null);
         this.b = 0;
         this.modCount++;
      }
   }

   @Override
   public Object clone() {
      try {
         u var1 = (u)super.clone();
         var1.c = (com.corrodinggames.rts.game.units.am[])this.c.clone();
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new AssertionError();
      }
   }

   public com.corrodinggames.rts.game.units.am a(int var1) {
      if (var1 >= this.b) {
         a(var1, this.b);
      }

      return this.c[var1];
   }

   @Override
   public final int size() {
      return this.b;
   }

   @Override
   public final boolean isEmpty() {
      return this.b == 0;
   }

   @Override
   public boolean contains(Object var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var1 != null) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (var1.equals(var2[var4])) {
               return true;
            }
         }
      } else {
         for (int var5 = 0; var5 < var3; var5++) {
            if (var2[var5] == null) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public int indexOf(Object var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var1 != null) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (var1.equals(var2[var4])) {
               return var4;
            }
         }
      } else {
         for (int var5 = 0; var5 < var3; var5++) {
            if (var2[var5] == null) {
               return var5;
            }
         }
      }

      return -1;
   }

   @Override
   public int lastIndexOf(Object var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      if (var1 != null) {
         for (int var3 = this.b - 1; var3 >= 0; var3--) {
            if (var1.equals(var2[var3])) {
               return var3;
            }
         }
      } else {
         for (int var4 = this.b - 1; var4 >= 0; var4--) {
            if (var2[var4] == null) {
               return var4;
            }
         }
      }

      return -1;
   }

   public com.corrodinggames.rts.game.units.am b(int var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var1 >= var3) {
         a(var1, var3);
      }

      com.corrodinggames.rts.game.units.am var4 = var2[var1];
      int var10001 = var1 + 1;
      var3--;
      System.arraycopy(var2, var10001, var2, var1, var3 - var1);
      var2[var3] = null;
      this.b = var3;
      this.modCount++;
      return var4;
   }

   @Override
   public boolean remove(Object var1) {
      com.corrodinggames.rts.game.units.am[] var2 = this.c;
      int var3 = this.b;
      if (var1 != null) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (var1.equals(var2[var4])) {
               int var10001 = var4 + 1;
               var3--;
               System.arraycopy(var2, var10001, var2, var4, var3 - var4);
               var2[var3] = null;
               this.b = var3;
               this.modCount++;
               return true;
            }
         }
      } else {
         for (int var7 = 0; var7 < var3; var7++) {
            if (var2[var7] == null) {
               int var8 = var7 + 1;
               var3--;
               System.arraycopy(var2, var8, var2, var7, var3 - var7);
               var2[var3] = null;
               this.b = var3;
               this.modCount++;
               return true;
            }
         }
      }

      return false;
   }

   @Override
   protected void removeRange(int var1, int var2) {
      if (var1 != var2) {
         com.corrodinggames.rts.game.units.am[] var3 = this.c;
         int var4 = this.b;
         if (var1 >= var4) {
            throw new IndexOutOfBoundsException("fromIndex " + var1 + " >= size " + this.b);
         }

         if (var2 > var4) {
            throw new IndexOutOfBoundsException("toIndex " + var2 + " > size " + this.b);
         }

         if (var1 > var2) {
            throw new IndexOutOfBoundsException("fromIndex " + var1 + " > toIndex " + var2);
         }

         System.arraycopy(var3, var2, var3, var1, var4 - var2);
         int var5 = var2 - var1;
         Arrays.fill(var3, var4 - var5, var4, null);
         this.b = var4 - var5;
         this.modCount++;
      }
   }

   public com.corrodinggames.rts.game.units.am b(int var1, com.corrodinggames.rts.game.units.am var2) {
      com.corrodinggames.rts.game.units.am[] var3 = this.c;
      if (var1 >= this.b) {
         a(var1, this.b);
      }

      com.corrodinggames.rts.game.units.am var4 = var3[var1];
      var3[var1] = var2;
      return var4;
   }

   @Override
   public Object[] toArray() {
      int var1 = this.b;
      Object[] var2 = new Object[var1];
      System.arraycopy(this.c, 0, var2, 0, var1);
      return var2;
   }

   @Override
   public Object[] toArray(Object[] var1) {
      int var2 = this.b;
      if (var1.length < var2) {
         Object[] var3 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var2);
         var1 = var3;
      }

      System.arraycopy(this.c, 0, var1, 0, var2);
      if (var1.length > var2) {
         var1[var2] = null;
      }

      return var1;
   }

   @Override
   public Iterator iterator() {
      return new v(this, null);
   }

   @Override
   public int hashCode() {
      com.corrodinggames.rts.game.units.am[] var1 = this.c;
      int var2 = 1;
      int var3 = 0;

      for (int var4 = this.b; var3 < var4; var3++) {
         com.corrodinggames.rts.game.units.am var5 = var1[var3];
         var2 = 31 * var2 + (var5 == null ? 0 : var5.hashCode());
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof List)) {
         return false;
      }

      List var2 = (List)var1;
      int var3 = this.b;
      if (var2.size() != var3) {
         return false;
      }

      com.corrodinggames.rts.game.units.am[] var4 = this.c;
      if (var2 instanceof RandomAccess) {
         for (int var5 = 0; var5 < var3; var5++) {
            com.corrodinggames.rts.game.units.am var6 = var4[var5];
            Object var7 = var2.get(var5);
            if (var6 == null ? var7 != null : !var6.equals(var7)) {
               return false;
            }
         }
      } else {
         Iterator var9 = var2.iterator();

         for (int var10 = 0; var10 < var3; var10++) {
            com.corrodinggames.rts.game.units.am var11 = var4[var10];
            Object var8 = var9.next();
            if (var11 == null ? var8 != null : !var11.equals(var8)) {
               return false;
            }
         }
      }

      return true;
   }
}

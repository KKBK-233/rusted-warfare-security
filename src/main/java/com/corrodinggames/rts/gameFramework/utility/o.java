package com.corrodinggames.rts.gameFramework.utility;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

public final class o extends AbstractList implements Serializable, Cloneable, RandomAccess {
   public m a = new m();
   public m b = new m();
   public int c;
   transient Object[] d = x.g;

   public void a(Object var1) {
      r var2;
      if (this.b.a != 0) {
         var2 = (r)this.b.b();
      } else {
         var2 = new r();
      }

      var2.a = q.a;
      var2.b = var1;
      this.a.add(var2);
   }

   public void b(Object var1) {
      r var2;
      if (this.b.a != 0) {
         var2 = (r)this.b.b();
      } else {
         var2 = new r();
      }

      var2.a = q.b;
      var2.b = var1;
      this.a.add(var2);
   }

   public void a() {
      this.modCount++;
      if (this.a.a != 0) {
         for (r var2 : this.a) {
            if (var2.a == q.a) {
               Object var3 = var2.b;
               if (var3 == null) {
                  throw new RuntimeException("Trying to insert null into array");
               }

               this.add(var3);
            } else {
               if (var2.a != q.b) {
                  throw new RuntimeException("Unknown operationType:" + var2.a);
               }

               this.remove(var2.b);
            }

            var2.b = null;
         }

         if (this.a.size() < 100) {
            this.b.addAll(this.a);
         }

         this.a.clear();
      }
   }

   public Object[] b() {
      return this.d;
   }

   @Override
   public boolean add(Object var1) {
      Object[] var2 = this.d;
      int var3 = this.c;
      if (var3 == var2.length) {
         Object[] var4 = new Object[var3 + (var3 < 6 ? 12 : var3 >> 1)];
         System.arraycopy(var2, 0, var4, 0, var3);
         var2 = var4;
         this.d = var4;
      }

      var2[var3] = var1;
      this.c = var3 + 1;
      this.modCount++;
      return true;
   }

   @Override
   public void add(int var1, Object var2) {
      Object[] var3 = this.d;
      int var4 = this.c;
      if (var1 > var4 || var1 < 0) {
         a(var1, var4);
      }

      if (var4 < var3.length) {
         System.arraycopy(var3, var1, var3, var1 + 1, var4 - var1);
      } else {
         Object[] var5 = new Object[a(var4)];
         System.arraycopy(var3, 0, var5, 0, var1);
         System.arraycopy(var3, var1, var5, var1 + 1, var4 - var1);
         var3 = var5;
         this.d = var5;
      }

      var3[var1] = var2;
      this.c = var4 + 1;
      this.modCount++;
   }

   private static int a(int var0) {
      int var1 = var0 < 6 ? 12 : var0 >> 1;
      return var0 + var1;
   }

   @Override
   public boolean addAll(Collection var1) {
      Object[] var2 = var1.toArray();
      int var3 = var2.length;
      if (var3 == 0) {
         return false;
      }

      Object[] var4 = this.d;
      int var5 = this.c;
      int var6 = var5 + var3;
      if (var6 > var4.length) {
         int var7 = a(var6 - 1);
         Object[] var8 = new Object[var7];
         System.arraycopy(var4, 0, var8, 0, var5);
         var4 = var8;
         this.d = var8;
      }

      System.arraycopy(var2, 0, var4, var5, var3);
      this.c = var6;
      this.modCount++;
      return true;
   }

   @Override
   public boolean addAll(int var1, Collection var2) {
      int var3 = this.c;
      if (var1 > var3 || var1 < 0) {
         a(var1, var3);
      }

      Object[] var4 = var2.toArray();
      int var5 = var4.length;
      if (var5 == 0) {
         return false;
      }

      Object[] var6 = this.d;
      int var7 = var3 + var5;
      if (var7 <= var6.length) {
         System.arraycopy(var6, var1, var6, var1 + var5, var3 - var1);
      } else {
         int var8 = a(var7 - 1);
         Object[] var9 = new Object[var8];
         System.arraycopy(var6, 0, var9, 0, var1);
         System.arraycopy(var6, var1, var9, var1 + var5, var3 - var1);
         var6 = var9;
         this.d = var9;
      }

      System.arraycopy(var4, 0, var6, var1, var5);
      this.c = var7;
      this.modCount++;
      return true;
   }

   static IndexOutOfBoundsException a(int var0, int var1) {
      throw new IndexOutOfBoundsException("Invalid index " + var0 + ", size is " + var1);
   }

   @Override
   public synchronized void clear() {
      this.a.clear();
      if (this.c != 0) {
         Arrays.fill(this.d, 0, this.c, null);
         this.c = 0;
         this.modCount++;
      }
   }

   @Override
   public Object clone() {
      try {
         o var1 = (o)super.clone();
         var1.d = (Object[])this.d.clone();
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new AssertionError();
      }
   }

   @Override
   public Object get(int var1) {
      if (var1 >= this.c) {
         a(var1, this.c);
      }

      return this.d[var1];
   }

   @Override
   public int size() {
      return this.c;
   }

   @Override
   public boolean isEmpty() {
      return this.c == 0;
   }

   @Override
   public boolean contains(Object var1) {
      Object[] var2 = this.d;
      int var3 = this.c;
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
      Object[] var2 = this.d;
      int var3 = this.c;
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
      Object[] var2 = this.d;
      if (var1 != null) {
         for (int var3 = this.c - 1; var3 >= 0; var3--) {
            if (var1.equals(var2[var3])) {
               return var3;
            }
         }
      } else {
         for (int var4 = this.c - 1; var4 >= 0; var4--) {
            if (var2[var4] == null) {
               return var4;
            }
         }
      }

      return -1;
   }

   @Override
   public Object remove(int var1) {
      Object[] var2 = this.d;
      int var3 = this.c;
      if (var1 >= var3) {
         a(var1, var3);
      }

      Object var4 = var2[var1];
      int var10001 = var1 + 1;
      var3--;
      System.arraycopy(var2, var10001, var2, var1, var3 - var1);
      var2[var3] = null;
      this.c = var3;
      this.modCount++;
      return var4;
   }

   @Override
   public boolean remove(Object var1) {
      Object[] var2 = this.d;
      int var3 = this.c;
      if (var1 != null) {
         for (int var4 = 0; var4 < var3; var4++) {
            if (var1.equals(var2[var4])) {
               int var10001 = var4 + 1;
               var3--;
               System.arraycopy(var2, var10001, var2, var4, var3 - var4);
               var2[var3] = null;
               this.c = var3;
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
               this.c = var3;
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
         Object[] var3 = this.d;
         int var4 = this.c;
         if (var1 >= var4) {
            throw new IndexOutOfBoundsException("fromIndex " + var1 + " >= size " + this.c);
         }

         if (var2 > var4) {
            throw new IndexOutOfBoundsException("toIndex " + var2 + " > size " + this.c);
         }

         if (var1 > var2) {
            throw new IndexOutOfBoundsException("fromIndex " + var1 + " > toIndex " + var2);
         }

         System.arraycopy(var3, var2, var3, var1, var4 - var2);
         int var5 = var2 - var1;
         Arrays.fill(var3, var4 - var5, var4, null);
         this.c = var4 - var5;
         this.modCount++;
      }
   }

   @Override
   public Object set(int var1, Object var2) {
      Object[] var3 = this.d;
      if (var1 >= this.c) {
         a(var1, this.c);
      }

      Object var4 = var3[var1];
      var3[var1] = var2;
      return var4;
   }

   @Override
   public Object[] toArray() {
      int var1 = this.c;
      Object[] var2 = new Object[var1];
      System.arraycopy(this.d, 0, var2, 0, var1);
      return var2;
   }

   @Override
   public Object[] toArray(Object[] var1) {
      int var2 = this.c;
      if (var1.length < var2) {
         Object[] var3 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var2);
         var1 = var3;
      }

      System.arraycopy(this.d, 0, var1, 0, var2);
      if (var1.length > var2) {
         var1[var2] = null;
      }

      return var1;
   }

   @Override
   public Iterator iterator() {
      return new p(this, null);
   }

   @Override
   public int hashCode() {
      Object[] var1 = this.d;
      int var2 = 1;
      int var3 = 0;

      for (int var4 = this.c; var3 < var4; var3++) {
         Object var5 = var1[var3];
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
      int var3 = this.c;
      if (var2.size() != var3) {
         return false;
      }

      Object[] var4 = this.d;
      if (var2 instanceof RandomAccess) {
         for (int var5 = 0; var5 < var3; var5++) {
            Object var6 = var4[var5];
            Object var7 = var2.get(var5);
            if (var6 == null ? var7 != null : !var6.equals(var7)) {
               return false;
            }
         }
      } else {
         Iterator var9 = var2.iterator();

         for (int var10 = 0; var10 < var3; var10++) {
            Object var11 = var4[var10];
            Object var8 = var9.next();
            if (var11 == null ? var8 != null : !var11.equals(var8)) {
               return false;
            }
         }
      }

      return true;
   }
}

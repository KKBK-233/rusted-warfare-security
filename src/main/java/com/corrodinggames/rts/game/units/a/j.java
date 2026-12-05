package com.corrodinggames.rts.game.units.a;

import android.graphics.Rect;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.ar;
import java.util.ArrayList;

public class j extends s {
   public k a;
   static ArrayList b = new ArrayList();
   static Rect c;

   public j() {
      this(k.a);
   }

   public j(k var1) {
      super("c_6_" + var1.name());
      this.a = var1;
   }

   @Override
   public int b(am var1, boolean var2) {
      return -1;
   }

   @Override
   public int c() {
      return 0;
   }

   public ar w() {
      return null;
   }

   @Override
   public u e() {
      return u.j;
   }

   @Override
   public t f() {
      return t.a;
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public String a() {
      return "Ping Map" + this.a.a();
   }

   @Override
   public String b() {
      return this.a.b();
   }

   public String K() {
      return this.a.c();
   }

   @Override
   public boolean h_() {
      return false;
   }

   @Override
   public boolean s() {
      return true;
   }

   public static j a(c var0) {
      for (s var2 : b) {
         if (var2.d(var0)) {
            return (j)var2;
         }
      }

      return null;
   }

   @Override
   public ArrayList q(am var1) {
      return b;
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.e j() {
      return com.corrodinggames.rts.gameFramework.d.c.s[9].i;
   }

   @Override
   public Rect v() {
      int var1 = 7 + this.a.ordinal();
      c.a(29 * var1, 0, 29 * var1 + 28, 28);
      return c;
   }

   static {
      for (k var3 : k.values()) {
         b.add(new j(var3));
      }

      c = new Rect();
   }
}

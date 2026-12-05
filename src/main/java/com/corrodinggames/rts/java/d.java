package com.corrodinggames.rts.java;

public class d implements com.corrodinggames.rts.appFramework.f {
   public int a;
   public int b;
   h c;
   com.corrodinggames.rts.appFramework.m d;
   public Object e = new Object();
   public Object f = new Object();
   com.corrodinggames.rts.gameFramework.m.n g = new com.corrodinggames.rts.gameFramework.m.n();

   public d() {
      this.c = new h();
   }

   @Override
   public void j() {
   }

   @Override
   public void a() {
   }

   @Override
   public boolean b() {
      return true;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.a d() {
      return null;
   }

   @Override
   public boolean e() {
      return false;
   }

   @Override
   public boolean f() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return var1 != null && var1.bQ.slick2dFullScreen;
   }

   @Override
   public Object g() {
      return null;
   }

   public int o() {
      return this.a;
   }

   public int p() {
      return this.b;
   }

   @Override
   public void h() {
   }

   @Override
   public com.corrodinggames.rts.appFramework.g i() {
      return this.c;
   }

   @Override
   public com.corrodinggames.rts.appFramework.m k() {
      return this.d;
   }

   @Override
   public void a(float var1, int var2) {
      synchronized (this.f) {
         this.f.notifyAll();
      }
   }

   @Override
   public void b(float var1, int var2) {
   }

   @Override
   public void l() {
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.l b(boolean var1) {
      return this.g;
   }

   @Override
   public void a(com.corrodinggames.rts.gameFramework.m.l var1, boolean var2) {
   }

   @Override
   public void m() {
   }

   @Override
   public boolean n() {
      return true;
   }

   @Override
   public void a(boolean var1) {
   }
}

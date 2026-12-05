package com.corrodinggames.rts.gameFramework.m;

import android.graphics.Bitmap;

public class ad extends e {
   e x;

   public ad(e var1) {
      this.x = var1;
      this.k = var1.k;
   }

   @Override
   public String a() {
      return this.x.a();
   }

   @Override
   public Bitmap b() {
      return this.x.b();
   }

   @Override
   public e c() {
      return this.x.c();
   }

   @Override
   public void a(boolean var1) {
   }

   @Override
   public void a(Bitmap var1) {
   }

   @Override
   public void g() {
      this.x.g();
   }

   @Override
   public void a(e var1) {
      this.x.a(var1);
   }

   @Override
   public e h() {
      return this;
   }

   @Override
   public e a(int var1, int var2, boolean var3) {
      return this;
   }

   @Override
   public void i() {
   }

   @Override
   public void j() {
   }

   @Override
   public int a(int var1, int var2) {
      return this.x.a(var1, var2);
   }

   @Override
   public void a(int var1, int var2, int var3) {
   }

   @Override
   public int l() {
      return this.x.l();
   }

   @Override
   public int m() {
      return this.x.m();
   }

   @Override
   public void n() {
   }

   @Override
   public void o() {
   }

   @Override
   public void p() {
   }

   @Override
   public void r() {
   }

   @Override
   public void t() {
   }

   @Override
   public int u() {
      return this.x.u();
   }

   @Override
   public void v() {
   }

   @Override
   public void w() {
   }

   @Override
   public String toString() {
      return "MutableBitmapOrTexture(" + this.x.toString() + ")";
   }

   @Override
   public ae B() {
      return this.x.i;
   }

   @Override
   public void a(ae var1) {
   }
}

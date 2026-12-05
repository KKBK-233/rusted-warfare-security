package com.corrodinggames.rts.gameFramework.m;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.PorterDuff.Mode;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.locks.Lock;

public class z implements y {
   e a;
   e b;

   @Override
   public y a(e var1) {
      return this.b(var1);
   }

   @Override
   public y b(e var1) {
      return new z();
   }

   @Override
   public boolean a() {
      return false;
   }

   @Override
   public void a(Context var1) {
   }

   @Override
   public void b() {
      this.a = new e();
      this.b = new e();
   }

   @Override
   public l d() {
      return null;
   }

   @Override
   public void a(l var1) {
   }

   @Override
   public void a(a var1) {
   }

   @Override
   public e a(int var1) {
      return this.a(var1, true);
   }

   @Override
   public e a(int var1, boolean var2) {
      return new e();
   }

   @Override
   public e a(InputStream var1, boolean var2) {
      return new e();
   }

   @Override
   public e a(int var1, int var2, boolean var3) {
      return this.b(var1, var2, var3);
   }

   @Override
   public e b(int var1, int var2, boolean var3) {
      return new e();
   }

   @Override
   public void e() {
   }

   @Override
   public void a(e var1, float var2, float var3, float var4, Paint var5) {
   }

   @Override
   public void a(e var1, Rect var2, float var3, float var4, float var5, Paint var6) {
   }

   @Override
   public void a(e var1, Rect var2, Rect var3, Paint var4) {
   }

   @Override
   public void b(e var1, Rect var2, Rect var3, Paint var4) {
      this.a(var1, var2, var3, var4);
   }

   @Override
   public void a(Rect var1, Paint var2) {
      this.b(var1, var2);
   }

   @Override
   public void a(boolean var1) {
   }

   @Override
   public void f() {
   }

   @Override
   public void a(e var1, Rect var2, RectF var3, Paint var4) {
   }

   @Override
   public void a(e var1, float var2, float var3, Paint var4) {
   }

   @Override
   public void a(e var1, float var2, float var3, Paint var4, float var5, float var6) {
   }

   @Override
   public void b(e var1, float var2, float var3, Paint var4) {
   }

   @Override
   public void a(e var1, Rect var2, Paint var3) {
   }

   @Override
   public void a(e var1, Rect var2, Paint var3, int var4, int var5, int var6, int var7) {
   }

   @Override
   public void a(e var1, RectF var2, Paint var3, float var4, float var5, int var6, int var7) {
   }

   @Override
   public void b(int var1) {
   }

   @Override
   public void a(int var1, Mode var2) {
   }

   @Override
   public void a(String var1, float var2, float var3, Paint var4, Paint var5, float var6) {
   }

   @Override
   public void a(String var1, float var2, float var3, Paint var4) {
   }

   @Override
   public void b(Rect var1, Paint var2) {
   }

   @Override
   public void a(RectF var1, Paint var2) {
   }

   @Override
   public void g() {
   }

   @Override
   public void h() {
   }

   @Override
   public void c(Rect var1, Paint var2) {
   }

   @Override
   public void a(Rect var1) {
   }

   @Override
   public void a(RectF var1) {
   }

   @Override
   public void a(float var1, float var2, float var3, Paint var4) {
   }

   @Override
   public void b(float var1, float var2, float var3, Paint var4) {
      this.a(var1, var2, var3, var4);
   }

   @Override
   public void a(float[] var1, int var2, int var3, Paint var4) {
   }

   @Override
   public void i() {
   }

   @Override
   public void j() {
   }

   @Override
   public void k() {
      this.i();
   }

   @Override
   public void l() {
      this.j();
   }

   @Override
   public void a(float var1, float var2, float var3) {
   }

   @Override
   public void a(float var1, float var2) {
   }

   @Override
   public void a(float var1, float var2, float var3, float var4) {
   }

   @Override
   public void b(float var1, float var2) {
   }

   @Override
   public void a(m var1) {
      var1.a(this);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, Paint var5) {
   }

   @Override
   public int m() {
      return 0;
   }

   @Override
   public int n() {
      return 0;
   }

   @Override
   public void a(int var1, int var2) {
   }

   @Override
   public void o() {
   }

   @Override
   public void a(Paint var1) {
   }

   @Override
   public void a(ae var1) {
   }

   @Override
   public void p() {
   }

   @Override
   public void q() {
   }

   @Override
   public int a(String var1, Paint var2) {
      return 1;
   }

   @Override
   public int b(String var1, Paint var2) {
      return 1;
   }

   @Override
   public e r() {
      return this.b;
   }

   @Override
   public void a(e var1, File var2) {
      throw new RuntimeException("writeImageToFile not yet supported");
   }

   @Override
   public void a(Lock var1) {
   }

   @Override
   public void b(Lock var1) {
   }

   @Override
   public float s() {
      return 1.0F;
   }
}

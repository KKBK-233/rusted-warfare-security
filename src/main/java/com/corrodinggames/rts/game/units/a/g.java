package com.corrodinggames.rts.game.units.a;

import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.as;
import com.corrodinggames.rts.gameFramework.f.ae;
import java.util.ArrayList;

public class g extends s {
   public s a;
   public com.corrodinggames.rts.game.units.y b;
   public b c = com.corrodinggames.rts.game.units.a.b.emptyActionFilter;
   static com.corrodinggames.rts.gameFramework.utility.u d;
   static final com.corrodinggames.rts.gameFramework.utility.u e = new com.corrodinggames.rts.gameFramework.utility.u();

   private void K() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (d != null) {
         throw new RuntimeException("savedSelectedUnitsCache!=null");
      }

      d = var1.bS.bZ;
      e.clear();
      e.a(this.b);
      var1.bS.bZ = e;
   }

   private void L() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (d == null) {
         throw new RuntimeException("savedSelectedUnitsCache==null");
      }

      var1.bS.bZ = d;
      d = null;
      e.clear();
   }

   @Override
   public float m_() {
      return super.m_();
   }

   @Override
   public int a(s var1) {
      return super.a(var1);
   }

   @Override
   public String b() {
      return this.a.b();
   }

   @Override
   public String d(am var1) {
      return this.a.d(this.b);
   }

   @Override
   public String a() {
      return this.a.a();
   }

   @Override
   public String e(am var1) {
      return this.a.e(this.b);
   }

   @Override
   public int c() {
      return this.a.c();
   }

   @Override
   public int b(am var1, boolean var2) {
      return this.a.b(this.b, var2);
   }

   @Override
   public boolean n_() {
      return this.a.n_();
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return this.a.a(this.b, var2);
   }

   @Override
   public int t() {
      return this.a.t();
   }

   @Override
   public void f(am var1) {
      this.a.f(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(var1);
   }

   @Override
   public boolean g(am var1) {
      return this.a.g(this.b);
   }

   @Override
   public boolean u() {
      return this.a.u();
   }

   @Override
   public boolean h() {
      return this.a.h();
   }

   @Override
   public as i() {
      return this.a.i();
   }

   @Override
   public boolean g() {
      return this.a.g();
   }

   @Override
   public u e() {
      return this.a.e();
   }

   @Override
   public t f() {
      return this.a.f();
   }

   @Override
   public String d() {
      this.K();
      String var1 = this.a.d();
      this.L();
      return var1;
   }

   @Override
   public boolean h_() {
      return this.a.h_();
   }

   @Override
   public void a(am var1, ae var2, Paint var3, Paint var4) {
      this.K();
      this.a.a(this.b, var2, var3, var4);
      this.L();
   }

   @Override
   public void a(am var1, ae var2) {
      this.K();
      this.a.a(this.b, var2);
      this.L();
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.e j() {
      return this.a.j();
   }

   @Override
   public com.corrodinggames.rts.gameFramework.m.e h(am var1) {
      return this.a.h(var1);
   }

   @Override
   public Rect v() {
      return this.a.v();
   }

   @Override
   public am i(am var1) {
      return this.a.i(this.b);
   }

   @Override
   public int hashCode() {
      return this.a.hashCode();
   }

   @Override
   public String toString() {
      return this.a.toString();
   }

   public g(s var1, com.corrodinggames.rts.game.units.y var2, c var3) {
      super(var3);
      this.a = var1;
      this.b = var2;
      this.g = this.a.g;
   }

   public s p_() {
      return this.a;
   }

   @Override
   public boolean x() {
      return this.a.x();
   }

   @Override
   public boolean s() {
      return this.a.s();
   }

   @Override
   public as y() {
      return this.a.y();
   }

   @Override
   public c z() {
      return this.a.N();
   }

   @Override
   public void a(am var1, am var2) {
      super.a(var1, var2);
   }

   @Override
   public boolean a(am var1, com.corrodinggames.rts.game.n var2) {
      return this.a.a(this.b, var2);
   }

   @Override
   public boolean A() {
      return this.a.A();
   }

   @Override
   public boolean a(am var1) {
      return this.a.a((am)this.b);
   }

   @Override
   public com.corrodinggames.rts.game.units.custom.d.b B() {
      return this.a.B();
   }

   @Override
   public String j(am var1) {
      return this.a.j(this.b);
   }

   @Override
   public boolean d(am var1, boolean var2) {
      return this.a.d(this.b, var2);
   }

   @Override
   public boolean k(am var1) {
      return this.a.k(this.b);
   }

   @Override
   public boolean l(am var1) {
      return this.a.l(this.b);
   }

   @Override
   public boolean C() {
      return this.a.C();
   }

   @Override
   public boolean D() {
      return this.a.D();
   }

   @Override
   public as E() {
      return this.a.E();
   }

   @Override
   public boolean F() {
      return this.a.F();
   }

   @Override
   public boolean m(am var1) {
      return this.a.m(this.b);
   }

   @Override
   public boolean n(am var1) {
      return this.a.n(this.b);
   }

   @Override
   public boolean c(am var1, boolean var2) {
      return this.a.c(this.b, var2);
   }

   @Override
   public boolean o(am var1) {
      return this.a.o(this.b);
   }

   @Override
   public boolean G() {
      return this.a.G();
   }

   @Override
   public void c(am var1) {
      this.a.c(this.b);
   }

   @Override
   public float l() {
      return this.a.l();
   }

   @Override
   public int m() {
      return this.a.m();
   }

   @Override
   public boolean H() {
      return this.a.H();
   }

   @Override
   public boolean I() {
      return this.a.I();
   }

   @Override
   public float p(am var1) {
      return this.a.p(this.b);
   }

   @Override
   public ArrayList q(am var1) {
      return this.a.q(this.b);
   }

   @Override
   public boolean r(am var1) {
      return !this.c.isAvailable(this, var1) ? false : this.a.r(this.b);
   }

   @Override
   public boolean b(am var1) {
      return !this.c.isAvailable(this, var1) ? false : this.a.b(this.b);
   }

   @Override
   public int J() {
      return this.a.J();
   }

   @Override
   public boolean s(am var1) {
      return this.a.s(this.b);
   }

   @Override
   public boolean t(am var1) {
      return this.a.t(this.b);
   }

   public boolean a(g var1) {
      return this.a == var1.a && this.b == var1.b && this.N() == var1.N() && this.c == var1.c;
   }
}

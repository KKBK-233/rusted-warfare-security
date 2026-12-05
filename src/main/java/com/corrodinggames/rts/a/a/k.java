package com.corrodinggames.rts.a.a;

public class k extends l {
   public com.corrodinggames.rts.gameFramework.k.n a(int var1) {
      com.corrodinggames.rts.gameFramework.k.n var2 = new com.corrodinggames.rts.gameFramework.k.n();
      var2.a((short)var1, (short)0);
      var2.a(0, 0, 0);
      return var2;
   }

   public void a() {
      com.corrodinggames.rts.gameFramework.l.e("== Testing FastNodeQueue ==");
      com.corrodinggames.rts.gameFramework.k.d var1 = new com.corrodinggames.rts.gameFramework.k.d();
      this.a(var1);
      com.corrodinggames.rts.gameFramework.l.e("== Testing FastNodeQueue2 ==");
      com.corrodinggames.rts.gameFramework.k.e var2 = new com.corrodinggames.rts.gameFramework.k.e();
      this.a(var2);
   }

   public void a(com.corrodinggames.rts.gameFramework.k.j var1) {
      com.corrodinggames.rts.gameFramework.k.n var2 = this.a(1);
      com.corrodinggames.rts.gameFramework.k.n var3 = this.a(2);
      com.corrodinggames.rts.gameFramework.k.n var4 = this.a(3);
      com.corrodinggames.rts.gameFramework.k.n var5 = this.a(4);
      com.corrodinggames.rts.gameFramework.l.e("sequential");
      var1.b();
      var1.a(var2);
      var1.a(var3);
      var1.a(var4);
      var1.a(var5);
      n.a(var1.a(), var2);
      n.a(var1.a(), var3);
      n.a(var1.a(), var4);
      n.a(var1.a(), var5);
      com.corrodinggames.rts.gameFramework.l.e("reverse sequence");
      var1.b();
      var1.a(var5);
      var1.a(var4);
      var1.a(var3);
      var1.a(var2);
      n.a(var1.a(), var2);
      n.a(var1.a(), var3);
      n.a(var1.a(), var4);
      n.a(var1.a(), var5);
      com.corrodinggames.rts.gameFramework.l.e("sequential with noise");
      var1.b();
      var1.a(var2);

      for (int var6 = 0; var6 < 1000; var6++) {
         var1.a(this.a(100 + var6));
      }

      n.a(var1.a(), var2);
      var1.a(var3);
      var1.a(var4);

      for (int var7 = 0; var7 < 1000; var7++) {
         var1.a(this.a(100 + var7));
      }

      n.a(var1.a(), var3);
      var1.a(var5);
      n.a(var1.a(), var4);
      n.a(var1.a(), var5);
      com.corrodinggames.rts.gameFramework.l.e("reverse sequence with noise");
      var1.b();
      var1.a(var5);
      var1.a(var4);

      for (int var8 = 0; var8 < 1000; var8++) {
         var1.a(this.a(100 + var8));
      }

      var1.a(var3);

      for (int var9 = 0; var9 < 1000; var9++) {
         var1.a(this.a(100 + var9));
      }

      var1.a(var2);
      n.a(var1.a(), var2);
      n.a(var1.a(), var3);
      n.a(var1.a(), var4);
      n.a(var1.a(), var5);
   }
}

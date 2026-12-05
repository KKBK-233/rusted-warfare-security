package com.corrodinggames.rts.gameFramework.a;

import android.content.Context;
import com.corrodinggames.rts.R$raw;
import com.corrodinggames.rts.gameFramework.utility.j;

public class f extends h {
   @Override
   public void a(Context var1) {
   }

   @Override
   public i a(int var1) {
      String var2 = com.corrodinggames.rts.gameFramework.f.a(R$raw.class, var1);
      return new g(var2, this);
   }

   @Override
   public i a(String var1, j var2, boolean var3) {
      return new g(var1, this);
   }

   public static i b() {
      return new g("Null (from out of memory)", null);
   }

   public static i a(String var0) {
      return new g("Null sound - " + var0, null);
   }
}

package com.corrodinggames.rts.java;

import com.corrodinggames.rts.gameFramework.ai;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;

public class v extends ai {
   @Override
   public boolean a(int var1, int var2, boolean var3) {
      return super.a(var1, var2, var3);
   }

   @Override
   public boolean a(int var1, int var2) {
      return false;
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public float b(int var1, int var2) {
      return 0.0F;
   }

   @Override
   public String c(int var1, int var2) {
      return com.corrodinggames.rts.gameFramework.l.j(var2) + SlickToAndroidKeycodes.a(var1);
   }
}

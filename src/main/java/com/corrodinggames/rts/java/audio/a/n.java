package com.corrodinggames.rts.java.audio.a;

class n {
   static final float[] a = new float[16384];

   static {
      for (int var0 = 0; var0 < 16384; var0++) {
         a[var0] = (float)Math.sin((var0 + 0.5F) / 16384.0F * (float) (Math.PI * 2));
      }

      for (byte var1 = 0; var1 < 360; var1 += 90) {
         a[(int)(var1 * 45.511112F) & 16383] = (float)Math.sin(var1 * (float) (Math.PI / 180.0));
      }
   }
}

package android.graphics;

public enum Bitmap$Config {
   a(2),
   b(4),
   @Deprecated
   c(5),
   d(6);

   final int e;
   private static Bitmap$Config[] f = new Bitmap$Config[]{null, null, a, null, b, c, d};

   Bitmap$Config(int var3) {
      this.e = var3;
   }

   static Bitmap$Config a(int var0) {
      return f[var0];
   }
}

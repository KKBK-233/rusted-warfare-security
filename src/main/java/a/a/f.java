package a.a;

class f implements s {
   private f(b var1) {
      this.a = var1;
   }

   @Override
   public void a(h var1) {
      if (var1 instanceof e) {
         synchronized (b.e(this.a)) {
            while (b.e(this.a).size() > 50) {
               try {
                  b.e(this.a).wait();
               } catch (InterruptedException var5) {
                  var5.printStackTrace();
               }
            }

            b.e(this.a).add((e)var1);
            b.e(this.a).notify();
         }
      }
   }

   @Override
   public void b(h var1) {
   }

   @Override
   public void c(h var1) {
      if (var1 instanceof e) {
         b.a(this.a, ((e)var1).c());
      }
   }

   @Override
   public void d(h var1) {
      if (var1 instanceof e) {
         b.a(this.a, ((e)var1).c());
      }
   }

   @Override
   public void e(h var1) {
   }
}

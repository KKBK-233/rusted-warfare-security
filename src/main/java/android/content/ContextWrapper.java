package android.content;

import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ContextWrapper extends Context {
   Context a;

   public ContextWrapper(Context var1) {
      this.a = var1;
   }

   public Context k() {
      return this.a;
   }

   @Override
   public AssetManager d() {
      return this.a.d();
   }

   @Override
   public Resources e() {
      return this.a.e();
   }

   @Override
   public PackageManager f() {
      return this.a.f();
   }

   @Override
   public Context g() {
      return this.a.g();
   }

   @Override
   public String h() {
      return this.a.h();
   }

   @Override
   public SharedPreferences a(String var1, int var2) {
      return this.a.a(var1, var2);
   }

   @Override
   public FileInputStream a(String var1) {
      return this.a.a(var1);
   }

   @Override
   public FileOutputStream b(String var1, int var2) {
      return this.a.b(var1, var2);
   }

   @Override
   public File b(String var1) {
      return this.a.b(var1);
   }

   @Override
   public File i() {
      return this.a.i();
   }

   @Override
   public File j() {
      return this.a.j();
   }

   @Override
   public void a(Intent var1) {
      this.a.a(var1);
   }

   @Override
   public Object c(String var1) {
      return this.a.c(var1);
   }
}

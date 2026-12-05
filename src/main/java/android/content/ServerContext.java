package android.content;

import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ServerContext extends Context {
   AssetManager a = new AssetManager();

   @Override
   public AssetManager d() {
      return this.a;
   }

   @Override
   public Resources e() {
      return null;
   }

   @Override
   public PackageManager f() {
      return null;
   }

   @Override
   public Context g() {
      return this;
   }

   @Override
   public String h() {
      return null;
   }

   @Override
   public SharedPreferences a(String var1, int var2) {
      return null;
   }

   @Override
   public FileInputStream a(String var1) {
      return null;
   }

   @Override
   public FileOutputStream b(String var1, int var2) {
      return null;
   }

   @Override
   public File b(String var1) {
      return null;
   }

   @Override
   public File i() {
      return null;
   }

   @Override
   public File j() {
      return null;
   }

   @Override
   public void a(Intent var1) {
   }

   @Override
   public Object c(String var1) {
      return null;
   }
}

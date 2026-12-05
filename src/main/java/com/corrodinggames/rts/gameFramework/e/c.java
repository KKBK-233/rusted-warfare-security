package com.corrodinggames.rts.gameFramework.e;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import com.corrodinggames.rts.gameFramework.l;
import com.corrodinggames.rts.gameFramework.utility.ae;
import com.corrodinggames.rts.gameFramework.utility.af;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class c {
   public String a = "FileLoader: ";
   public boolean b = false;
   public boolean c = false;
   public boolean d = false;
   String e;
   String f;

   public String a() {
      String var1 = this.e;
      this.e = null;
      return var1;
   }

   public void a(String var1) {
      this.e = var1;
   }

   public String a(String var1, String var2) {
      File var3 = new File(var1);
      File[] var4 = var3.listFiles();
      if (var4 == null) {
         l.e(this.a + "findFileExtension('" + var1 + "','" + var2 + "'): path is not a folder");
         return null;
      }

      for (File var8 : var4) {
         String var9 = var8.getName();
         if (var9.contains(".")) {
            var9 = var9.substring(0, var9.lastIndexOf(46));
         }

         if (var9.equals(var2)) {
            return var1 + "/" + var8.getName();
         }
      }

      l.e(this.a + "Could not find file with path: " + var1 + " file:" + var2);
      return null;
   }

   public boolean b(String var1) {
      if (l.aU) {
         return false;
      } else {
         return var1.startsWith("/") ? false : !var1.startsWith("/SD/");
      }
   }

   public boolean c(String var1) {
      if (!var1.startsWith("/") && !var1.startsWith("\\")) {
         if (l.aU) {
            if (var1.startsWith("mods")) {
               return true;
            }

            if (l.aZ && var1.startsWith("converted-sounds")) {
               return true;
            }
         }

         var1 = var1.split("\\\\")[0];
         return var1.endsWith(":");
      } else {
         return true;
      }
   }

   public String d(String var1) {
      l var2 = l.B();
      if (var1.contains("MOD|")) {
         String[] var3 = var1.split("/");
         if (var3.length >= 2) {
            String var4 = var3[var3.length - 1];
            boolean var5 = false;

            for (int var6 = var3.length - 2; var6 >= 0; var6--) {
               String var7 = var3[var6];
               if (var7.startsWith("MOD|")) {
                  String var8 = var7.substring("MOD|".length());
                  com.corrodinggames.rts.gameFramework.i.b var9 = var2.bZ.c(var8);
                  if (var9 != null) {
                     var4 = com.corrodinggames.rts.gameFramework.f.b(var9.g(), var4);
                     l.e(this.a + "Path changed to mod path:" + var4);
                     var5 = true;
                     break;
                  }

                  l.e(this.a + "Failed to find mod with hash:" + var8);
               }

               var4 = var7 + File.separator + var4;
            }

            if (var5) {
               var1 = var4;
            }
         }

         if (var1.contains("MOD|")) {
            l.e(this.a + "Path still contains prefix: " + var1);
         }
      }

      if (var1.contains("NEW_PATH|")) {
         String[] var10 = var1.split("/");
         if (var10.length >= 2) {
            String var11 = var10[var10.length - 1];
            boolean var12 = false;

            for (int var13 = var10.length - 2; var13 >= 0; var13--) {
               String var14 = var10[var13];
               if (var14.startsWith("NEW_PATH|")) {
                  String var15 = var14.substring("NEW_PATH|".length());
                  if (var15.equals("maps2")) {
                     var11 = "/SD/rustedWarfare/maps" + File.separator + var11;
                     l.e(this.a + "Path changed to maps2 path:" + var11);
                     var12 = true;
                     break;
                  }
               }

               var11 = var14 + File.separator + var11;
            }

            if (var12) {
               var1 = var11;
            }
         }
      }

      return var1;
   }

   public String e(String var1) {
      boolean var2 = false;
      if (var1 == null) {
         return "<null>";
      }

      var1 = this.f(var1);
      af var3 = ae.b(var1);
      return var3 != null ? var3.f(var1) : var1;
   }

   public String f(String var1) {
      var1 = this.d(var1);
      if (l.aU) {
         if (var1.startsWith("/SD/rusted_warfare_maps")) {
            var1 = "/SD/mods/maps" + var1.substring("/SD/rusted_warfare_maps".length());
            l.e(this.a + "convertAbstractPath: Changing to:" + var1);
         }

         if (var1.startsWith("/SD/rustedWarfare/maps")) {
            var1 = "/SD/mods/maps" + var1.substring("/SD/rustedWarfare/maps".length());
            l.e(this.a + "convertAbstractPath2: Changing to:" + var1);
         }

         if (var1.startsWith("/SD/") || var1.startsWith("\\SD\\")) {
            String var5 = var1.substring("/SD/".length());
            String var6 = "rustedWarfare/";
            if (var5.startsWith(var6)) {
               var5 = var5.substring(var6.length());
            }

            return this.b() + var5;
         } else {
            return this.c(var1) ? var1 : "assets/" + var1;
         }
      } else if (var1.startsWith("/SD/")) {
         String var2 = var1.substring("/SD/".length());
         String var3 = "rustedWarfare/";
         if (var2.startsWith(var3)) {
            var2 = var2.substring(var3.length());
         }

         return this.b() + var2;
      } else {
         return var1;
      }
   }

   private String f() {
      if (this.f == null) {
         this.f = Environment.getExternalStorageDirectory() + "";
      }

      return this.f;
   }

   public boolean a(String var1, boolean var2) {
      String var3 = this.f(var1);
      af var4;
      if (var2) {
         var4 = ae.b(var3);
      } else {
         var4 = ae.a(var3);
      }

      if (var4 != null) {
         return var4.d(var3);
      }

      if (this.b(var1)) {
         if (this.d) {
            return false;
         } else if (!l.B().bK.a(var3)) {
            l.e(this.a + "isDirectory: asset file doesn't exist:" + var3);
            return false;
         } else {
            String var6 = com.corrodinggames.rts.gameFramework.f.k(var1);
            return !var6.contains(".");
         }
      } else {
         File var5 = new File(var3);
         if (!var5.exists()) {
            l.e(this.a + "isDirectory: file doesn't exist:" + var3);
            return false;
         } else {
            return var5.isDirectory();
         }
      }
   }

   public boolean g(String var1) {
      String var2 = this.f(var1);
      af var3 = ae.a(var2);
      if (var3 != null) {
         boolean var6 = var3.a(var2);
         if (this.c) {
            l.e("fileExists: " + var6 + " with reader: " + var3 + " convertedDir:" + var2);
         }

         return var6;
      } else if (this.b(var1)) {
         if (this.d) {
            if (this.c) {
               l.e("fileExists: false with disableAssets");
            }

            return false;
         } else {
            boolean var5 = l.B().bK.a(var2);
            if (this.c) {
               l.e("fileExists: " + var5 + " with abstractPathAsset convertedDir:" + var2);
            }

            return var5;
         }
      } else {
         File var4 = new File(var2);
         if (var4 != null && var4.exists()) {
            return true;
         }

         if (this.c) {
            l.e("fileExists: false with normal file convertedDir:" + var2);
         }

         return false;
      }
   }

   public String[] b(String var1, boolean var2) {
      try {
         String var4 = this.f(var1);
         af var5 = ae.a(var4);
         String[] var3;
         if (var5 != null) {
            var3 = var5.b(var4);
         } else if (this.b(var1)) {
            if (this.d) {
               return null;
            }

            var3 = l.B().bK.b(var4);
         } else {
            File var6 = new File(var4);
            if (var6 == null || !var6.exists()) {
               String var14 = "listDir: path doesn't exist:" + var4;
               l.b(var14);
               com.corrodinggames.rts.gameFramework.e.a.b(var14);
               return null;
            }

            var3 = var6.list();
            if (var3 == null) {
               if (var6 != null && !var6.isDirectory()) {
                  com.corrodinggames.rts.gameFramework.e.a.b("path is not a directory, .rwmod or .zip");
               }

               return null;
            }
         }

         if (var3 == null) {
            l.e(this.a + "listDir baseList==null:" + var1 + " (non folder?)");
            return null;
         }

         ArrayList var12 = new ArrayList();
         if (var2) {
            for (String var10 : var3) {
               if (var10.toLowerCase(Locale.ENGLISH).endsWith(".tmx")) {
                  var12.add(var10);
               }
            }
         } else {
            for (String var17 : var3) {
               var12.add(var17);
            }
         }

         Collections.sort(var12);
         return var12.toArray(new String[0]);
      } catch (OutOfMemoryError var11) {
         com.corrodinggames.rts.gameFramework.e.a.b(var11.getMessage());
         return null;
      }
   }

   public File h(String var1) {
      if (var1.contains("\\")) {
         var1 = var1.replace('\\', '/');
      }

      File var2 = new File(var1);
      if (var2.exists()) {
         return var2;
      }

      File var3 = var2.getParentFile();
      if (var3 == null || !var3.isDirectory()) {
         var3 = this.h(var3.getAbsolutePath());
         if (var3 == null || !var3.isDirectory()) {
            l.e(this.a + "createFileCaseInsensitive: did not find parent for: " + var1);
            return null;
         }
      }

      File[] var4 = var3.listFiles();
      if (var4 == null) {
         l.e(this.a + "createFileCaseInsensitive: Failed to list files for: " + var1 + " in " + var3);
         return null;
      }

      for (File var8 : var4) {
         if (var8.getName().equalsIgnoreCase(var2.getName())) {
            return var8;
         }
      }

      return null;
   }

   public j i(String var1) {
      if (var1.startsWith("assets/") || var1.startsWith("assets\\")) {
         var1 = var1.substring("assets/".length());
      }

      String var2 = var1;
      String var3 = "assets/" + var1;
      Context var4 = com.corrodinggames.rts.appFramework.c.a();
      AssetManager var5 = var4.d();
      if (l.aY) {
      }

      InputStream var6;
      try {
         var6 = var5.a(var2);
      } catch (IOException var9) {
         l.e(this.a + "Could not find asset:" + var3);
         return null;
      }

      try {
         return new j(var6, var3, var2);
      } catch (FileNotFoundException var8) {
         return null;
      }
   }

   public j j(String var1) {
      String var3 = this.f(var1);
      af var4 = ae.a(var3);
      if (var4 != null && !var3.endsWith(".rwmod")) {
         return var4.b(var3, true);
      }

      j var2;
      if (var1.startsWith("/SD/") || var1.startsWith("\\SD\\")) {
         var1 = var1.substring("/SD/".length());
         String var14 = "rustedWarfare/";
         String var12 = var1;
         if (var12.startsWith(var14)) {
            var12 = var12.substring(var14.length());
         }

         var12 = this.b() + var12;
         if (this.b) {
            l.e(this.a + "openAssetSteam converted:" + var1 + " to: " + var12);
         }

         try {
            File var7 = this.h(var12);
            if (var7 == null) {
               return null;
            }

            FileInputStream var8 = new FileInputStream(var7);
            var2 = new j(var8, var7.getAbsolutePath());
         } catch (FileNotFoundException var10) {
            return null;
         }
      } else if (this.c(var1)) {
         try {
            File var5 = this.h(var1);
            if (var5 == null) {
               return null;
            }

            FileInputStream var6 = new FileInputStream(var5);
            var2 = new j(var6, var5.getAbsolutePath());
         } catch (FileNotFoundException var9) {
            return null;
         }
      } else {
         var2 = this.i(var1);
      }

      return var2;
   }

   public OutputStream c(String var1, boolean var2) {
      var1 = this.f(var1);
      af var3 = ae.a(var1);
      return var3 != null && !var1.endsWith(".rwmod") ? var3.c(var1, var2) : new FileOutputStream(var1, var2);
   }

   public boolean k(String var1) {
      String var2 = this.f(var1);
      af var3 = ae.a(var2);
      if (var3 != null && !var2.endsWith(".rwmod")) {
         boolean var5 = var3.e(var2);
         if (!var5) {
            l.e("Failed to create directory: " + var2 + " using reader:" + var3);
         }

         return var5;
      } else {
         boolean var4 = new File(var2).mkdirs();
         if (!var4) {
            l.e("Failed to create directory: " + var2);
         }

         return var4;
      }
   }

   public String b() {
      return l.aU ? "" : this.f() + "/rustedWarfare/";
   }

   public String c() {
      if (l.at()) {
         String var2 = com.corrodinggames.rts.appFramework.c.a().i().getAbsolutePath();
         if (!var2.endsWith("/")) {
            var2 = var2 + "/";
         }

         return var2;
      } else {
         String var1 = this.b();
         return var1.equals("") ? "cache/" : var1 + "/cache/";
      }
   }

   public long l(String var1) {
      var1 = this.f(var1);
      af var2 = ae.a(var1);
      if (var2 != null) {
         return var2.g(var1);
      }

      File var3 = new File(var1);
      if (!var3.exists()) {
      }

      return var3.lastModified();
   }

   public void a(File var1) {
      if (l.at()) {
      }
   }

   public File a(String var1, String var2, boolean var3) {
      String var4 = this.b();
      String var5 = var4 + var2 + var1;
      File var6 = new File(var5);
      if (var3) {
         File var7 = var6.getParentFile();
         if (!com.corrodinggames.rts.gameFramework.e.a.i(var7.getAbsolutePath())) {
            l.e("Making missing parent dir: " + var7.getAbsolutePath());
            if (!com.corrodinggames.rts.gameFramework.e.a.l(var7.getAbsolutePath())) {
               l.b("getRWFile: Could not create parent directory");
            }
         }

         if (l.at()) {
         }
      }

      return var6;
   }

   public String d() {
      return "external";
   }

   public String m(String var1) {
      return this.d();
   }

   public boolean e() {
      return true;
   }

   public String n(String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = "[INTERNAL-PATH]/";
      String var3 = "[EXTERNAL-PATH]/";
      int var4 = var1.indexOf("[INTERNAL-PATH]/");
      if (var4 != -1) {
         String var7 = var1.substring(0, var4) + var1.substring(var4 + "[INTERNAL-PATH]/".length());
         if (var7.contains("[INTERNAL-PATH]/") || var7.contains("[EXTERNAL-PATH]/")) {
            l.e("fixPath: double tag for: " + var1);
         }

         return var7;
      } else {
         int var5 = var1.indexOf("[EXTERNAL-PATH]/");
         if (var5 == -1) {
            return var1;
         }

         String var6 = var1.substring(0, var5) + var1.substring(var5 + "[EXTERNAL-PATH]/".length());
         if (var6.contains("[INTERNAL-PATH]/") || var6.contains("[EXTERNAL-PATH]/")) {
            l.e("fixPath: double tag for: " + var1);
         }

         return var6;
      }
   }

   public String o(String var1) {
      return var1;
   }

   public boolean b(File var1) {
      l.e("deleteFile: " + var1.getAbsolutePath());
      af var2 = ae.b(var1.getAbsolutePath());
      if (var2 != null) {
         l.e("Mapped delete");
         return var2.c(var1.getAbsolutePath());
      } else {
         l.e("Native delete");
         return var1.delete();
      }
   }

   public boolean a(File var1, File var2) {
      l.e("renameFile: " + var1.getAbsolutePath() + " to:" + var2.getAbsolutePath());
      af var3 = ae.b(var1.getAbsolutePath());
      if (var3 != null) {
         boolean var7;
         try {
            var7 = var3.a(var1.getAbsolutePath(), var2.getAbsolutePath());
         } catch (Exception var6) {
            var6.printStackTrace();
            return false;
         }

         ae.c(var2.getAbsolutePath());
         return var7;
      } else {
         boolean var4 = var1.renameTo(var2);
         ae.c(var2.getAbsolutePath());
         return var4;
      }
   }

   public boolean p(String var1) {
      var1 = this.f(var1);
      af var2 = ae.b(var1);
      return var2 != null && var2 instanceof com.corrodinggames.rts.gameFramework.utility.a.a;
   }
}

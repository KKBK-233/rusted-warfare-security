package com.corrodinggames.rts.gameFramework.utility.a;

import android.content.Context;
import android.net.Uri;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

class b {
   Uri a;
   Uri b;
   String c;
   boolean d;
   c e;
   boolean f = false;
   int g = 1;

   public b(Uri var1, boolean var2) {
      this.a = var1;
      this.b = com.corrodinggames.rts.gameFramework.utility.a.a.a.buildDocumentUriUsingTree(var1);
      this.c = com.corrodinggames.rts.gameFramework.utility.a.a.a.getReadablePath(this.c(), var1);
      this.d = var2;
      com.corrodinggames.rts.gameFramework.utility.a.a.h("== new SafLink write:" + var2 + " ==");
      com.corrodinggames.rts.gameFramework.utility.a.a.h("root:" + this.a);
      com.corrodinggames.rts.gameFramework.utility.a.a.h("rootDocument:" + this.b);
      com.corrodinggames.rts.gameFramework.utility.a.a.h("shownUrl:" + this.c);
      this.e = new c(this, "", this.b, true);
   }

   public void a() {
      this.f = true;
      this.g++;
   }

   public void b() {
      com.corrodinggames.rts.gameFramework.utility.a.a.h("== testRoot ==");
      com.corrodinggames.rts.gameFramework.utility.a.a.a.listWithDetails(this.c(), this.b);
   }

   public Context c() {
      return com.corrodinggames.rts.appFramework.c.a();
   }

   public boolean a(String var1) {
      boolean var2 = false;
      if ("mod-info.txt".equals(var1)) {
         var2 = true;
      }

      if (var2) {
         return com.corrodinggames.rts.gameFramework.utility.a.a.a.exists(this.c(), this.f(var1));
      }

      c var3 = this.k(var1);
      return var3 != null;
   }

   public j b(String var1) {
      boolean var3 = false;
      if ("mod-info.txt".equals(var1)) {
         var3 = true;
      }

      Uri var2;
      if (!var3) {
         c var4 = this.k(var1);
         if (var4 == null) {
            return null;
         }

         var2 = var4.b;
      } else {
         var2 = this.f(var1);
      }

      if (var2 == null) {
         return null;
      }

      InputStream var8;
      try {
         var8 = com.corrodinggames.rts.gameFramework.utility.a.a.a.read(this.c(), var2);
      } catch (FileNotFoundException var6) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("openAssetSteam: " + var6.getMessage() + " (file: " + var1 + ")");
         return null;
      } catch (IllegalArgumentException var7) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("openAssetSteam: " + var7.getMessage() + " (file: " + var1 + ")");
         return null;
      }

      return var8 == null ? null : new j(var8, this.a + "/" + var1);
   }

   public long c(String var1) {
      Uri var2 = this.f(var1);
      if (var2 == null) {
         com.corrodinggames.rts.gameFramework.utility.a.a.h("getLastModified file missing: " + var1);
         return 0L;
      } else {
         return com.corrodinggames.rts.gameFramework.utility.a.a.a.getLastModified(this.c(), var2);
      }
   }

   public long d(String var1) {
      Uri var2 = this.f(var1);
      if (var2 == null) {
         com.corrodinggames.rts.gameFramework.utility.a.a.h("getEntrySize file missing: " + var1);
         return -1L;
      } else {
         return com.corrodinggames.rts.gameFramework.utility.a.a.a.getFileSize(this.c(), var2);
      }
   }

   public OutputStream a(String var1, boolean var2) {
      com.corrodinggames.rts.gameFramework.utility.a.a.i("writableOutputSteam:" + var1);
      Uri var3 = this.f(var1);
      if (var3 == null) {
         File var4 = new File(var1);
         String var5 = var4.getName();
         Uri var6 = this.i(var1);
         com.corrodinggames.rts.gameFramework.utility.a.a.i("writableOutputSteam creating: " + var5 + " in " + var6);
         if (var6 == null) {
            com.corrodinggames.rts.gameFramework.utility.a.a.j("writableOutputSteam: Parent folder not found for: " + var1);
            return null;
         }

         try {
            var3 = com.corrodinggames.rts.gameFramework.utility.a.a.a.createFile(this.c(), var6, "", var5);
            com.corrodinggames.rts.gameFramework.utility.a.a.i("newFileUri: " + var3);
         } catch (FileNotFoundException var8) {
            var8.printStackTrace();
            return null;
         }
      }

      OutputStream var10;
      try {
         String var11 = "w";
         if (var2) {
            var11 = "wa";
         }

         var10 = com.corrodinggames.rts.gameFramework.utility.a.a.a.write(this.c(), var3, var11);
      } catch (FileNotFoundException var9) {
         var9.printStackTrace();
         return null;
      }

      this.a();
      return var10;
   }

   public boolean e(String var1) {
      if (!this.d) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("deleteFile: Not open as writable");
         return false;
      }

      Uri var2 = this.f(var1);
      if (var2 == null) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("deleteFile: fileUri==null for:" + var1);
         return false;
      }

      if (com.corrodinggames.rts.gameFramework.utility.a.a.a.isDirectory(this.c(), var2)) {
         throw new RuntimeException("Attempted to delete folder at: " + var1 + " url:" + var2);
      }

      boolean var3;
      try {
         var3 = com.corrodinggames.rts.gameFramework.utility.a.a.a.deleteFile(this.c(), var2);
      } catch (IOException var5) {
         var5.printStackTrace();
         return false;
      } catch (IllegalArgumentException var6) {
         var6.printStackTrace();
         return false;
      }

      this.a();
      return var3;
   }

   public boolean a(String var1, String var2) {
      if (!this.d) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("renameFile: Not open as writable");
         return false;
      }

      Uri var3 = this.f(var1);
      if (var3 == null) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("renameFile: fileUri==null for:" + var1);
         return false;
      }

      String var4 = com.corrodinggames.rts.gameFramework.f.k(var2);
      com.corrodinggames.rts.gameFramework.utility.a.a.i("Rename: " + var3 + " to " + var4);

      Uri var5;
      try {
         var5 = com.corrodinggames.rts.gameFramework.utility.a.a.a.renameFile(this.c(), var3, var4);
      } catch (IOException var7) {
         var7.printStackTrace();
         return false;
      }

      this.a();
      return var5 != null;
   }

   public Uri f(String var1) {
      c var2 = this.k(var1);
      return var2 == null ? null : var2.b;
   }

   public String[] g(String var1) {
      c var2 = this.k(var1);
      if (var2 == null) {
         return null;
      }

      if (!var2.c) {
         return null;
      }

      HashMap var3 = var2.a();
      ArrayList var4 = new ArrayList();

      for (String var6 : var3.keySet()) {
         var4.add(var6);
      }

      return var4.toArray(new String[0]);
   }

   public boolean h(String var1) {
      if (!var1.equals("/") && !var1.equals("")) {
         c var2 = this.k(var1);
         return var2 == null ? false : var2.c;
      } else {
         return true;
      }
   }

   public Uri i(String var1) {
      File var2 = new File(var1);
      String var3 = var2.getParent();
      if (var3 == null) {
         var3 = "";
      }

      Uri var4 = this.f(var3);
      if (var4 == null) {
         com.corrodinggames.rts.gameFramework.utility.a.a.j("createDirectory: Parent folder: " + var3 + " not found");
      }

      return var4;
   }

   public boolean j(String var1) {
      File var2 = new File(var1);
      String var3 = var2.getName();
      Uri var4 = this.i(var1);
      if (var4 == null) {
         return false;
      }

      Uri var5 = com.corrodinggames.rts.gameFramework.utility.a.a.a.createDirectory(this.c(), var4, var3);
      this.a();
      return var5 != null;
   }

   private c k(String var1) {
      return this.l(var1);
   }

   private c l(String var1) {
      String[] var2 = var1.split("\\\\|\\/");
      c var3 = this.e;

      for (String var7 : var2) {
         if (!var7.trim().equals("")) {
            HashMap var8;
            try {
               var8 = var3.a();
            } catch (IOException var11) {
               var11.printStackTrace();
               return null;
            }

            c var9 = (c)var8.get(var7);
            if (var9 != null) {
               var3 = var9;
            } else {
               String var10 = var7.toLowerCase(Locale.ROOT);
               var9 = (c)var3.e.get(var10);
               if (var9 == null) {
                  com.corrodinggames.rts.gameFramework.utility.a.a.i("child null for: " + var1);
                  com.corrodinggames.rts.gameFramework.utility.a.a.i("element: " + var7);
                  return null;
               }

               var3 = var9;
            }
         }
      }

      return var3;
   }
}

package com.corrodinggames.rts.a;

import com.corrodinggames.rts.gameFramework.l;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

final class a$1 implements Runnable {
   @Override
   public strictfp void run() {
      for (String var2 : a.e) {
         l.e("Running debug script:" + var2);

         try {
            FileReader var3 = new FileReader(var2);
            BufferedReader var4 = new BufferedReader(var3);

            while (true) {
               String var5 = var4.readLine();
               if (var5 == null) {
                  var4.close();
                  var3.close();
                  break;
               }

               var5 = var5.trim();
               if (!var5.equals("") && !var5.startsWith("#")) {
                  l.e("Running: " + var5);
                  String var6 = a.b("script " + var5);
                  l.e("got: " + var6.trim());
               }
            }
         } catch (IOException var7) {
            throw new RuntimeException(var7);
         }

         l.e("End of:" + var2);
      }
   }
}

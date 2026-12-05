package com.corrodinggames.rts.game.units.custom.f;

import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.utility.ab;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class a {
   static final Pattern a = Pattern.compile("\\$\\{([^\\}]*)\\}");
   static final Pattern b = Pattern.compile("[A-Za-z_][A-Za-z_.0-9]*");
   static b c = new b();

   public static void a(l var0, ab var1) {
      int var4 = 0;
      c.a();

      for (String var7 : var1.d("@global ")) {
         for (String var9 : var1.k(var7, "@global ")) {
            String var10 = var9.substring("@global ".length()).trim();

            try {
               e.a(var10);
            } catch (bo var23) {
               throw new bo("[" + var7 + "]" + var9 + ": " + var23.getMessage());
            }

            if (var1.f(var10)) {
               throw new bo("[" + var7 + "]" + var9 + ": A section already has that name");
            }

            String var11 = var1.e(var7, var9);
            if (var11.contains("${")) {
               throw new bo("[" + var7 + "]" + var9 + " has dynamic value: '" + var11 + "', this is not yet supported");
            }

            c.a.a(var10, var11);
         }
      }

      ArrayList var24 = new ArrayList();
      LinkedHashMap var25 = var1.d();

      for (String var28 : var25.keySet()) {
         if (var28 != null && !var28.startsWith("comment_") && !var28.startsWith("template_")) {
            b var30 = c.b();

            for (String var12 : var1.k(var28, "@define ")) {
               String var13 = var12.substring("@define ".length()).trim();

               try {
                  e.a(var13);
               } catch (bo var22) {
                  throw new bo("[" + var28 + "]" + var12 + ": " + var22.getMessage());
               }

               if (var1.f(var13)) {
                  throw new bo("[" + var28 + "]" + var12 + ": A section already has that name");
               }

               String var14 = var1.e(var28, var12);
               if (var14.contains("${")) {
                  throw new bo("[" + var28 + "]" + var12 + " has dynamic value: '" + var14 + "', this is not yet supported");
               }

               var30.b.a(var13, var14);
            }

            Map var32 = (Map)var25.get(var28);

            for (String var34 : var32.keySet()) {
               String var35 = (String)var32.get(var34);
               if (var35 != null && var35.contains("${")) {
                  int var15 = 0;
                  StringBuffer var16 = new StringBuffer();
                  Matcher var17 = a.matcher(var35);

                  while (var17.find()) {
                     if (++var15 > 100) {
                        throw new bo("[" + var28 + "]" + var34 + ": Too many loops while parsing");
                     }

                     String var18 = var17.group(1);
                     var4++;

                     String var19;
                     try {
                        var19 = var30.a(var0, var1, var28, var18);
                     } catch (bo var21) {
                        var21.printStackTrace();
                        throw new bo("[" + var28 + "]" + var34 + ": " + var21.getMessage());
                     }

                     if (!var18.equals(var19)) {
                        ;
                     }

                     var17.appendReplacement(var16, Matcher.quoteReplacement(var19));
                  }

                  var17.appendTail(var16);
                  var35 = var16.toString();
                  var24.add(new c(var28, var34, var35));
               }
            }
         }
      }

      for (c var29 : var24) {
         var1.e(var29.a, var29.b, var29.c);
      }

      var24.clear();
   }
}

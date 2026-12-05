package com.corrodinggames.rts.game.b;

import java.util.ArrayList;
import java.util.Properties;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class i {
   public int a;
   public String b;
   public ArrayList c;
   public int d;
   public int e;
   public Properties f;

   public strictfp a a(String var1) {
      if (this.c != null) {
         for (a var3 : this.c) {
            if (var1.equalsIgnoreCase(var3.b)) {
               return var3;
            }
         }
      }

      return null;
   }

   public strictfp i(Element var1, b var2) {
      this.b = var1.getAttribute("name");
      if (var1.hasAttribute("width")) {
         this.d = Integer.parseInt(var1.getAttribute("width"));
      }

      if (var1.hasAttribute("height")) {
         this.e = Integer.parseInt(var1.getAttribute("height"));
      }

      this.c = new ArrayList();
      Element var3 = (Element)var1.getElementsByTagName("properties").item(0);
      if (var3 != null) {
         NodeList var4 = var3.getElementsByTagName("property");
         if (var4 != null) {
            this.f = new Properties();

            for (int var5 = 0; var5 < var4.getLength(); var5++) {
               Element var6 = (Element)var4.item(var5);
               String var7 = var6.getAttribute("name");
               String var8 = var6.getAttribute("value");
               this.f.setProperty(var7, var8);
            }
         }
      }

      NodeList var9 = var1.getElementsByTagName("object");

      for (int var10 = 0; var10 < var9.getLength(); var10++) {
         Element var11 = (Element)var9.item(var10);
         a var12 = new a(var11, var2, this);
         var12.a = var10;
         this.c.add(var12);
      }
   }
}

package com.corrodinggames.rts.gameFramework.h;

import com.corrodinggames.rts.gameFramework.l;
import java.util.Collections;
import java.util.Enumeration;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Vector;

class b extends ResourceBundle {
   ResourceBundle a;
   ResourceBundle b;

   public strictfp b(ResourceBundle var1, ResourceBundle var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public strictfp Enumeration getKeys() {
      l.e("MultipleResourceBundle: Slow get keys");
      Vector var1 = new Vector();
      var1.addAll(Collections.list(this.a.getKeys()));
      if (this.b != null) {
         for (String var3 : Collections.list(this.b.getKeys())) {
            if (!var1.contains(var3)) {
               var1.add(var3);
            }
         }
      }

      return var1.elements();
   }

   @Override
   protected strictfp Object handleGetObject(String var1) {
      Object var2;
      try {
         var2 = this.a.getObject(var1);
      } catch (MissingResourceException var5) {
         var2 = null;
      }

      if (var2 == null && this.b != null) {
         try {
            var2 = this.b.getObject(var1);
         } catch (MissingResourceException var4) {
            var2 = null;
         }
      }

      return var2;
   }
}

package com.corrodinggames.rts.game.units;

final class h$5 extends com.corrodinggames.rts.game.units.a.x {
   h$5(String var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "Freeze full high level logic for all AI forever";
   }

   @Override
   public String b() {
      return "Freeze AI";
   }

   @Override
   public String d() {
      String var1 = "Freeze AI";
      h var2 = com.corrodinggames.rts.game.units.h.L();
      if (var2 != null) {
         boolean var3 = var2.c;
         if (var3) {
            var1 = "Unfreeze AIs";
         }
      }

      return var1;
   }

   @Override
   public boolean a(am var1, boolean var2) {
      return true;
   }
}

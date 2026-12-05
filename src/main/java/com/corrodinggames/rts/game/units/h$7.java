package com.corrodinggames.rts.game.units;

final class h$7 extends com.corrodinggames.rts.game.units.a.x {
   h$7(String var1) {
      super(var1);
   }

   @Override
   public String a() {
      return "Slow motion";
   }

   @Override
   public String b() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      return var1.bt != 0.1F ? "Slow motion: Off" : "Slow motion: On";
   }

   @Override
   public boolean c(am var1, boolean var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      if (var3.cb.j()) {
      }

      if (var3.bt == 1.0F) {
         var3.bt = 0.1F;
      } else {
         var3.bt = 1.0F;
      }

      return false;
   }
}

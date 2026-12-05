package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$GetAsMarker extends UnitReference$PlaceholderUnitReference {
   @Override
   public String getClassDebugName() {
      return "getAsMarker";
   }

   @Override
   public am getSingleRaw(y var1) {
      y var2 = var1.bX.t;
      var2.cg = var1.cg;
      var2.eo = var1.eo;
      var2.ep = var1.ep;
      var2.eq = var1.eq;
      return var2;
   }
}

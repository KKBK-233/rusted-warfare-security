package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$Memory1UnitReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      am var2 = var1.bu;
      return var2 != null && !var2.bV ? var2 : null;
   }

   @Override
   public String getClassDebugName() {
      return "customTarget1";
   }
}

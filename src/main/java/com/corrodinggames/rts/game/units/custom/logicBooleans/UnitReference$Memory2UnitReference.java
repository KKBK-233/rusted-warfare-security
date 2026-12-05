package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$Memory2UnitReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      am var2 = var1.bv;
      return var2 != null && !var2.bV ? var2 : null;
   }

   @Override
   public String getClassDebugName() {
      return "customTarget2";
   }
}

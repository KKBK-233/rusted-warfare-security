package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$SelfUnitReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      return var1;
   }

   @Override
   public String getClassDebugName() {
      return "self";
   }
}

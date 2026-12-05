package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$RotationBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "dir";
   }

   @Override
   public float getValue(y var1) {
      return var1.cg;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

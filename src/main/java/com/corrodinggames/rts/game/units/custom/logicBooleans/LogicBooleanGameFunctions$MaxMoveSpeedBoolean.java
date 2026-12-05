package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$MaxMoveSpeedBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "MaxMoveSpeed";
   }

   @Override
   public float getValue(y var1) {
      return var1.z();
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

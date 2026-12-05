package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$BuiltAmountBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "BuiltAmount";
   }

   @Override
   public float getValue(y var1) {
      return var1.cm;
   }

   @Override
   public float getMaxValue(y var1) {
      return 1.0F;
   }
}

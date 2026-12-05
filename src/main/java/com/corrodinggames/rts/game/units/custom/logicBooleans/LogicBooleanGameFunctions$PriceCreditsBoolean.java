package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$PriceCreditsBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "PriceCredits";
   }

   @Override
   public float getValue(y var1) {
      return var1.cL();
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

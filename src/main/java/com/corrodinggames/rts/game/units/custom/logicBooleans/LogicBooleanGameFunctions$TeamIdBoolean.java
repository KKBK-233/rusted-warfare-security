package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$TeamIdBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "teamId";
   }

   @Override
   public float getValue(y var1) {
      return var1.bX.k;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

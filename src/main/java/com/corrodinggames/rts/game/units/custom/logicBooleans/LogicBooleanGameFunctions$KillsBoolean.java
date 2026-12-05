package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$KillsBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "Kills";
   }

   @Override
   public float getValue(y var1) {
      return var1.cU;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$EnergyBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "Energy";
   }

   @Override
   public float getValue(y var1) {
      return var1.cB;
   }

   @Override
   public float getMaxValue(y var1) {
      return var1.bd();
   }
}

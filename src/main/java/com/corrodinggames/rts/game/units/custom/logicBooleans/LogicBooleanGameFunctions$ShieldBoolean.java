package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$ShieldBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "Shield";
   }

   @Override
   public float getValue(y var1) {
      return var1.cx;
   }

   @Override
   public float getMaxValue(y var1) {
      return var1.cA;
   }
}

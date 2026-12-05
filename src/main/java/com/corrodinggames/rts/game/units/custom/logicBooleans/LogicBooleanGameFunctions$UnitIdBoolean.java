package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$UnitIdBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "id";
   }

   @Override
   public float getValue(y var1) {
      return (float)var1.eh;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

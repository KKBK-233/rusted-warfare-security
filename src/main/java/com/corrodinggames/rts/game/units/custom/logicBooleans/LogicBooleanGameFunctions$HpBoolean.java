package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$HpBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "Hp";
   }

   @Override
   public float getValue(y var1) {
      return var1.cu;
   }

   @Override
   public float getMaxValue(y var1) {
      return var1.cv;
   }
}

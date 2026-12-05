package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.d.b;

public final class LogicBooleanGameFunctions$EnergyIncludingQueuedBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "EnergyIncludingQueued";
   }

   @Override
   public float getValue(y var1) {
      float var2 = var1.cB;
      b var3 = var1.by();
      return var2 + var3.c;
   }

   @Override
   public float getMaxValue(y var1) {
      return var1.bd();
   }
}

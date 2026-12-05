package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.d.b;

public final class LogicBooleanGameFunctions$AmmoIncludingQueuedBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "AmmoIncludingQueued";
   }

   @Override
   public float getValue(y var1) {
      int var2 = var1.cE;
      b var3 = var1.by();
      var2 += var3.f;
      return var2;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

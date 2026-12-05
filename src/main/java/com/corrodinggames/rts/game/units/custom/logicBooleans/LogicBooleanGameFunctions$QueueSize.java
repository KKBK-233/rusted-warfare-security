package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.g;

public final class LogicBooleanGameFunctions$QueueSize extends LogicBoolean$AbstractNumberBoolean {
   public g _withActionTag;

   @LogicBoolean$Parameter
   public void withActionTag(String var1) {
      this._withActionTag = g.c(var1);
   }

   @Override
   public String getName() {
      return "QueueSize";
   }

   @Override
   public float getValue(y var1) {
      return var1.a(this._withActionTag);
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

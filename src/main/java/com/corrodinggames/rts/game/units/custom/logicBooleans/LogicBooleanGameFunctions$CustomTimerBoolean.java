package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$CustomTimerBoolean extends LogicBoolean$TimeBoolean {
   @Override
   public String getName() {
      return "CustomTimer";
   }

   @Override
   public int getTime(y var1) {
      return var1.bA;
   }
}

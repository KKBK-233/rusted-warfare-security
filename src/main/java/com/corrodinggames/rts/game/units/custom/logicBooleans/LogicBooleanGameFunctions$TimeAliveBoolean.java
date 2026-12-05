package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$TimeAliveBoolean extends LogicBoolean$TimeBoolean {
   @Override
   public String getName() {
      return "TimeAlive";
   }

   @Override
   public int getTime(y var1) {
      return var1.bz;
   }
}

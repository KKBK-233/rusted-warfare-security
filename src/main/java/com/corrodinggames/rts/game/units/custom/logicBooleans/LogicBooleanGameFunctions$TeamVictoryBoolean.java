package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$TeamVictoryBoolean extends LogicBoolean$LogicBooleanCommon {
   @Override
   public String getName() {
      return "teamVictory";
   }

   @Override
   public boolean read(y var1) {
      return var1.bX.H;
   }
}

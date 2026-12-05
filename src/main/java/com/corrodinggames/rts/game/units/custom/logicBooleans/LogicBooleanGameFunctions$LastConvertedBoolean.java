package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$LastConvertedBoolean extends LogicBoolean$TimeBoolean {
   @Override
   public String getName() {
      return "LastConverted";
   }

   @Override
   public int getTime(y var1) {
      return var1.bB;
   }
}

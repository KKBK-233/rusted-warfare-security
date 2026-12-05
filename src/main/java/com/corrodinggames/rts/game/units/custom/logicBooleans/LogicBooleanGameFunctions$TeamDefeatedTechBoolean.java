package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$TeamDefeatedTechBoolean extends LogicBoolean$LogicBooleanCommon {
   @Override
   public String getName() {
      return "teamDefeatedTech";
   }

   @Override
   public boolean read(y var1) {
      return var1.bX.F;
   }
}

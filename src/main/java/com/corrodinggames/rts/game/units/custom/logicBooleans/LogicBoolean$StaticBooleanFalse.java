package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBoolean$StaticBooleanFalse extends LogicBoolean$StaticBoolean {
   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "false";
   }

   @Override
   public boolean read(y var1) {
      return false;
   }
}

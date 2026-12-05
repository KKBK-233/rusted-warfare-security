package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public abstract class LogicBoolean$LogicBooleanCommon extends LogicBoolean {
   public abstract String getName();

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return this.getName() + "=" + (this.read(var1) ? "true" : "false") + "";
   }
}

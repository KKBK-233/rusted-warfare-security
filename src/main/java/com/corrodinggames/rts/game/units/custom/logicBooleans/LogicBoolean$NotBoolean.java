package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBoolean$NotBoolean extends LogicBoolean {
   LogicBoolean child;

   public LogicBoolean$NotBoolean(LogicBoolean var1) {
      this.child = var1;
   }

   @Override
   public boolean read(y var1) {
      return !this.child.read(var1);
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "not(" + this.child.getMatchFailReasonForPlayer(var1) + ")";
   }
}

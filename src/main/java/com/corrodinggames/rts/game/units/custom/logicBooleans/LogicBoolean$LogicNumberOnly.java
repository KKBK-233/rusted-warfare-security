package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.f;

public abstract class LogicBoolean$LogicNumberOnly extends LogicBoolean {
   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.number;
   }

   @Override
   public boolean read(y var1) {
      return false;
   }

   public abstract String getName();

   @Override
   public abstract float readNumber(y var1);

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return this.getName() + "(" + getAllParametersDebug(this, var1) + ")=" + f.a(this.readNumber(var1), 3) + "";
   }
}

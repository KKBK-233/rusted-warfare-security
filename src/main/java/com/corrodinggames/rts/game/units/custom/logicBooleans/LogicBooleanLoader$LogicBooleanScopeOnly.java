package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public abstract class LogicBooleanLoader$LogicBooleanScopeOnly extends LogicBoolean implements LogicBooleanLoader$LogicBooleanContext {
   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      return this;
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      return var1;
   }

   @Override
   public boolean read(y var1) {
      return false;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.voidReturn;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "<scope>";
   }
}

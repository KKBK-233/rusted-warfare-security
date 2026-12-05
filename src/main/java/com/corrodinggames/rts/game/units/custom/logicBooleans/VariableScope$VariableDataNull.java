package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$VariableDataNull extends VariableScope$VariableData {
   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.voidReturn;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "null";
   }
}

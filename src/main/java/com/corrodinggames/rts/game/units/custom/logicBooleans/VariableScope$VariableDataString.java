package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$VariableDataString extends VariableScope$VariableData {
   String text;

   public VariableScope$VariableDataString(String var1) {
      this.text = var1;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.string;
   }

   @Override
   public String readString(y var1) {
      return this.text;
   }
}

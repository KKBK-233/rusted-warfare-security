package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$VariableDataNumber extends VariableScope$VariableData {
   double number;

   public VariableScope$VariableDataNumber(double var1) {
      this.number = var1;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.number;
   }

   @Override
   public float readNumber(y var1) {
      return (float)this.number;
   }
}

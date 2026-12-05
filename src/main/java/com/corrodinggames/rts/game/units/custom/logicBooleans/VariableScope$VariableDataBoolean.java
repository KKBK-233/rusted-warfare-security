package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$VariableDataBoolean extends VariableScope$VariableData {
   boolean bool;

   public VariableScope$VariableDataBoolean(boolean var1) {
      this.bool = var1;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.bool;
   }

   @Override
   public boolean read(y var1) {
      return this.bool;
   }
}

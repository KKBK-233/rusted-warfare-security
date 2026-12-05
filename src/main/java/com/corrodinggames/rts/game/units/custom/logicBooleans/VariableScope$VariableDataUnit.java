package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class VariableScope$VariableDataUnit extends VariableScope$VariableData {
   am unit;

   public VariableScope$VariableDataUnit(am var1) {
      this.unit = var1;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.unit;
   }

   @Override
   public am readUnit(y var1) {
      return this.unit;
   }
}

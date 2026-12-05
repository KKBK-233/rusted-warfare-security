package com.corrodinggames.rts.game.units.custom.logicBooleans;

public class VariableScope$EmptyVariableScope extends VariableScope {
   VariableScope$EmptyVariableScope() {
   }

   @Override
   public void setDataRaw(VariableScope$VariableName var1, VariableScope$VariableData var2) {
      throw new RuntimeException("Not allowed");
   }
}

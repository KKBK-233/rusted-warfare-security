package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$MemoryWriterFactory$MemoryWriterElement extends VariableScope$CachedWriter$WriterElement {
   public VariableScope$VariableName name;
   public LogicBoolean value;

   @Override
   public void writeToUnit(y var1) {
      if (var1.bw == null) {
         var1.bw = new VariableScope();
      }

      var1.bw.setFromLogicBoolean(this.name, var1, this.value, null);
   }

   public void writeToMemory(VariableScope var1, y var2) {
      var1.setFromLogicBoolean(this.name, var2, this.value, null);
   }
}

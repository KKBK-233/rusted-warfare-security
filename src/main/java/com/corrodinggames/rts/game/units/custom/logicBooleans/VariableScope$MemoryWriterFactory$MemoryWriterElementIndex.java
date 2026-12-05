package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$MemoryWriterFactory$MemoryWriterElementIndex extends VariableScope$MemoryWriterFactory$MemoryWriterElement {
   public LogicBoolean nameIndex;

   @Override
   public void writeToUnit(y var1) {
      if (var1.bw == null) {
         var1.bw = new VariableScope();
      }

      var1.bw.setFromLogicBoolean(this.name, var1, this.value, this.nameIndex);
   }

   @Override
   public void writeToMemory(VariableScope var1, y var2) {
      var1.setFromLogicBoolean(this.name, var2, this.value, this.nameIndex);
   }
}

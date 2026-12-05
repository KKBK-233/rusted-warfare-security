package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class VariableScope$MemoryWriter extends VariableScope$CachedWriter {
   public void writeToMemory(VariableScope var1, y var2) {
      for (VariableScope$CachedWriter$WriterElement var4 : this.writers) {
         VariableScope$MemoryWriterFactory$MemoryWriterElement var5 = (VariableScope$MemoryWriterFactory$MemoryWriterElement)var4;
         var5.writeToMemory(var1, var2);
      }
   }
}

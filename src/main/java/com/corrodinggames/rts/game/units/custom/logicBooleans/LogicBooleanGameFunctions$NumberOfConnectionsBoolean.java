package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.c.a;

public final class LogicBooleanGameFunctions$NumberOfConnectionsBoolean extends LogicBoolean$AbstractNumberBoolean {
   l meta;
   a connectionMetadata;

   @Override
   public void forMeta(l var1) {
      if (var1 == null) {
         throw new BooleanParseException("NumberOfConnectionsBoolean requires metadata");
      }

      this.meta = var1;
   }

   @LogicBoolean$Parameter
   public void name(String var1) {
      this.connectionMetadata = this.meta.l(var1);
      if (this.connectionMetadata == null) {
         throw new BooleanParseException("Could not find connection type with name: " + var1);
      }
   }

   @Override
   public void validate(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      super.validate(var1, var2, var3, var4, var5);
      if (var4 != null && var4 != LogicBooleanLoader.defaultContextReader) {
         throw new BooleanParseException("Function:" + var1 + " only supports use with 'self.'");
      }

      if (this.connectionMetadata == null) {
         throw new BooleanParseException("requires connection name");
      }
   }

   @Override
   public String getName() {
      return "NumberOfConnections";
   }

   @Override
   public float getValue(y var1) {
      return var1.dI.a(this.connectionMetadata);
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

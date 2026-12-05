package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.e.a;

public final class LogicBooleanGameFunctions$ResourceCountBoolean extends LogicBoolean$AbstractNumberBoolean {
   l meta;
   a type;

   @Override
   public void forMeta(l var1) {
      if (var1 == null) {
         throw new BooleanParseException("ResourceCountBoolean requires metadata");
      }

      this.meta = var1;
   }

   @LogicBoolean$Parameter(positional = 0)
   public void type(String var1) {
      this.type = this.meta.j(var1);
      if (this.type == null) {
         throw new BooleanParseException("Could not find resource type: '" + var1 + "'");
      }
   }

   @Override
   public void validate(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      super.validate(var1, var2, var3, var4, var5);
      if (this.type == null) {
      }
   }

   @Override
   public String getName() {
      return this.type + "";
   }

   @Override
   public float getValue(y var1) {
      return this.type == null ? 0.0F : (float)this.type.a(var1);
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }

   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      return new LogicBooleanGameFunctions$ResourceScope();
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      if (this.type == null) {
         return LogicBoolean$ReturnType.voidReturn;
      } else {
         return this.greaterThan == -1.0F && this.lessThan == -1.0F && !this.full && !this.empty
            ? LogicBoolean$ReturnType.number
            : LogicBoolean$ReturnType.bool;
      }
   }

   @Override
   public void throwVoidReturnError(String var1) {
      throw new RuntimeException("'" + var1 + "' requires type");
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      return var1;
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicNumberFunction$FunctionInt extends LogicNumberFunction$LogicNumberFunctionRawArgs {
   @Override
   public String getName() {
      return "Int";
   }

   @Override
   public float readNumber(y var1) {
      float var2 = this.value.readNumber(var1);
      return this.doFunction(var2);
   }

   @Override
   public float doFunction(float var1) {
      return (int)var1;
   }
}

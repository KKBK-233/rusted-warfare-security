package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicNumberFunction$FunctionLength extends LogicNumberFunction {
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.string, positional = 0, required = true)
   public LogicBoolean a;

   @Override
   public String getName() {
      return "Length";
   }

   @Override
   public float readNumber(y var1) {
      String var2 = this.a.readString(var1);
      return var2 == null ? 0.0F : var2.length();
   }
}

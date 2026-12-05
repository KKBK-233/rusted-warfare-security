package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.f;

public class LogicNumberFunction$FunctionSquareRoot extends LogicNumberFunction$LogicNumberFunctionRawArgs {
   @Override
   public String getName() {
      return "SquareRoot";
   }

   @Override
   public float readNumber(y var1) {
      float var2 = this.value.readNumber(var1);
      return this.doFunction(var2);
   }

   @Override
   public float doFunction(float var1) {
      return f.a(var1);
   }
}

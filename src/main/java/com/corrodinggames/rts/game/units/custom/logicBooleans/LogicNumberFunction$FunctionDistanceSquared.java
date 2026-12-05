package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicNumberFunction$FunctionDistanceSquared extends LogicNumberFunction {
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 0, required = true)
   public LogicBoolean x1;
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 1, required = true)
   public LogicBoolean y1;
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 2, required = true)
   public LogicBoolean x2;
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 3, required = true)
   public LogicBoolean y2;

   @Override
   public String getName() {
      return "DistanceSquared";
   }

   @Override
   public float readNumber(y var1) {
      float var2 = this.x1.readNumber(var1);
      float var3 = this.y1.readNumber(var1);
      float var4 = this.x2.readNumber(var1);
      float var5 = this.y2.readNumber(var1);
      return (var2 - var4) * (var2 - var4) + (var3 - var5) * (var3 - var5);
   }
}

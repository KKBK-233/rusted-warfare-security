package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$GetOffsetAbsolute extends UnitReference$PlaceholderUnitReference {
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 0)
   public LogicBoolean x = LogicBoolean$StaticValueBoolean.static_0;
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number, positional = 1)
   public LogicBoolean y = LogicBoolean$StaticValueBoolean.static_0;
   @LogicBoolean$Parameter(type = LogicBoolean$ReturnType.number)
   public LogicBoolean height = LogicBoolean$StaticValueBoolean.static_0;

   @Override
   public String getClassDebugName() {
      return "getOffsetAbsolute";
   }

   @Override
   public am getSingleRaw(y var1) {
      y var2 = var1.bX.t;
      y var3 = getParameterContext(var1);
      var2.cg = var1.cg;
      var2.eo = var1.eo + this.x.readNumber(var3);
      var2.ep = var1.ep + this.y.readNumber(var3);
      var2.eq = var1.eq + this.height.readNumber(var3);
      return var2;
   }
}

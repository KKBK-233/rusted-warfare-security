package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.f;

public class LogicBooleanGameFunctions$SpeedValueBoolean extends LogicBoolean$AbstractNumberBoolean {
   @Override
   public String getName() {
      return "Speed";
   }

   @Override
   public float getValue(y var1) {
      if (var1.bi()) {
         return f.b(0.0F, 0.0F, var1.cc, var1.cd);
      }

      float var2 = var1.cf;
      return var2 < 0.0F ? -var2 : var2;
   }

   @Override
   public float getMaxValue(y var1) {
      return 2.1474836E9F;
   }
}

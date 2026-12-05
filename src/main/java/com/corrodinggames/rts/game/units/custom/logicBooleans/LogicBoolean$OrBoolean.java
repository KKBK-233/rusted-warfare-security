package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBoolean$OrBoolean extends LogicBoolean$JoinerBoolean {
   @Override
   public String type() {
      return "or";
   }

   @Override
   public boolean read(y var1) {
      for (LogicBoolean var5 : this.children) {
         if (var5.read(var1)) {
            return true;
         }
      }

      return false;
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicBooleanGameFunctions$InMapBoolean extends LogicBoolean {
   @Override
   public boolean read(y var1) {
      boolean var2 = false;
      if (com.corrodinggames.rts.gameFramework.utility.y.a(var1.eo, var1.ep)) {
         var2 = true;
      }

      return var2;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "InMap";
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicBooleanGameFunctions$IsAttackingBoolean extends LogicBoolean {
   @Override
   public boolean read(y var1) {
      boolean var2 = false;
      if (var1.aa()) {
         var2 = true;
      }

      return var2;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "Attacking";
   }
}

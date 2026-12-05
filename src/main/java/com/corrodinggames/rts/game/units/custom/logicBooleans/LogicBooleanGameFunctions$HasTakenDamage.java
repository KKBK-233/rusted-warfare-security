package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicBooleanGameFunctions$HasTakenDamage extends LogicBoolean$TimeBoolean {
   @Override
   public int getTime(y var1) {
      return var1.bs;
   }

   @Override
   public String getName() {
      return "HasTakenDamage";
   }
}

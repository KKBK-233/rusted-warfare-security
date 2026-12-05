package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public final class LogicBooleanGameFunctions$isEnergyRechargingBoolean extends LogicBoolean$LogicBooleanCommon {
   @Override
   public String getName() {
      return "isEnergyRecharging";
   }

   @Override
   public boolean read(y var1) {
      return var1.bX();
   }
}

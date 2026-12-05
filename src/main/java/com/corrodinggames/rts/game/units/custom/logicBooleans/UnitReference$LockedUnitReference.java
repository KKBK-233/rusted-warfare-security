package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$LockedUnitReference extends UnitReference {
   am target;

   public UnitReference$LockedUnitReference(am var1) {
      this.target = var1;
   }

   @Override
   public am getSingleRaw(y var1) {
      return this.target;
   }

   @Override
   public String getClassDebugName() {
      return "unit";
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.au;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$ActiveWaypointTargetReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      au var2 = var1.ar();
      return var2 == null ? null : var2.l();
   }

   @Override
   public String getClassDebugName() {
      return "ActiveWaypointTarget";
   }
}

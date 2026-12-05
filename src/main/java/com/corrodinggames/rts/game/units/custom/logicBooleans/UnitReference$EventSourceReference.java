package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.k;

public class UnitReference$EventSourceReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      k var2 = LogicBoolean.activeEvent;
      return var2 == null ? null : var2.c;
   }

   @Override
   public String getClassDebugName() {
      return "EventSource";
   }
}

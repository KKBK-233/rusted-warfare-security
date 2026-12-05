package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$ParentUnitReference extends UnitReference {
   @Override
   public am getSingleRaw(y var1) {
      return var1.dr();
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "parent";
   }
}

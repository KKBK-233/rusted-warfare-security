package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;

public class LogicBooleanGameFunctions$CompareUnitsBroken extends LogicBoolean {
   l meta;
   UnitReference sameUnitAs;

   @Override
   public void forMeta(l var1) {
      if (var1 == null) {
         throw new BooleanParseException("SameUnitAs requires metadata");
      }

      this.meta = var1;
   }

   @LogicBoolean$Parameter
   public void sameUnitAs(String var1) {
      try {
         this.sameUnitAs = UnitReference.parseUnitReference(this.meta, var1, "", "", null, false);
      } catch (bo var3) {
         throw new BooleanParseException(var3.getMessage(), var3);
      }
   }

   @Override
   public void validate(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      super.validate(var1, var2, var3, var4, var5);
      if (this.sameUnitAs == null) {
         LogicBooleanLoader$ParameterMapping var6 = this.getParameters();
         throw new BooleanParseException("Missing required parameters (Possible parameters:" + var6.allParametersString + ")");
      }
   }

   @Override
   public boolean read(y var1) {
      return true;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "SameUnitAs";
   }
}

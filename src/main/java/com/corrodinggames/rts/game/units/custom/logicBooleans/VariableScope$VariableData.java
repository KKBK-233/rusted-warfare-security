package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public abstract class VariableScope$VariableData extends LogicBoolean {
   @Override
   public abstract LogicBoolean$ReturnType getReturnType();

   @Override
   public boolean read(y var1) {
      return false;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return "Data(" + this.valueToStringDebug(null) + ")";
   }

   @Override
   public float readNumber(y var1) {
      return 0.0F;
   }

   @Override
   public String readString(y var1) {
      return "";
   }
}

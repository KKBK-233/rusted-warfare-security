package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicBooleanLoader$ArrayContextReader$ArraySize extends LogicBooleanLoader$ArrayContextReader$ArrayFunction {
   LogicBoolean targetArray;

   @Override
   public void setArrayTarget(LogicBoolean var1) {
      this.targetArray = var1;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.number;
   }

   @Override
   public boolean read(y var1) {
      return false;
   }

   @Override
   public float readNumber(y var1) {
      int var2 = this.targetArray.getArraySize(var1);
      return var2;
   }

   public String getName() {
      return "size";
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      String var2 = "";
      if (this.targetArray != null) {
         var2 = var2 + this.targetArray.getMatchFailReasonForPlayer(var1);
      }

      return var2 + this.getName() + "(=" + this.readNumber(var1) + ")";
   }
}

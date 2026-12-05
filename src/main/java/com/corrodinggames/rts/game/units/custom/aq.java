package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;

public abstract class aq extends ak {
   LogicBoolean a;

   aq(LogicBoolean var1) {
      this.a = var1;
   }

   static aq a(LogicBoolean var0) {
      LogicBoolean$ReturnType var1 = var0.getReturnType();
      if (var1 == LogicBoolean$ReturnType.number) {
         return new an(var0);
      } else if (var1 == LogicBoolean$ReturnType.string) {
         return new ao(var0);
      } else if (var1 == LogicBoolean$ReturnType.unit) {
         return new ap(var0);
      } else {
         return LogicBoolean$ReturnType.isArrayType(var1) ? new al(var0) : new am(var0);
      }
   }
}

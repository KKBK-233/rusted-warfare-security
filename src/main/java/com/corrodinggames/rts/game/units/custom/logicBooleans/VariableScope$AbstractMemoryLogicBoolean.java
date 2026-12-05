package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.gameFramework.l;

public abstract class VariableScope$AbstractMemoryLogicBoolean extends LogicBoolean {
   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      LogicBoolean$ReturnType var1 = this.getReturnType();
      if (var1 == LogicBoolean$ReturnType.unit) {
         return UnitReference.unitContextChangingContext;
      }

      if (LogicBoolean$ReturnType.isArrayType(var1)) {
         if (var1 == LogicBoolean$ReturnType.numberArray) {
            return LogicBooleanLoader.numberArrayContextReader;
         }

         if (var1 == LogicBoolean$ReturnType.boolArray) {
            return LogicBooleanLoader.boolArrayContextReader;
         }

         if (var1 == LogicBoolean$ReturnType.unitArray) {
            return LogicBooleanLoader.unitArrayContextReader;
         }

         l.b("Unhandled array context type: " + var1);
         return LogicBooleanLoader.voidContextReader;
      } else {
         return super.createContext();
      }
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      LogicBoolean$ReturnType var2 = this.getReturnType();
      return LogicBoolean$ReturnType.isArrayType(var2) ? var1 : UnitReference$UnitContextChangingBooleanByLogic.create(this, var1);
   }
}

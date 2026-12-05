package com.corrodinggames.rts.game.units.custom.logicBooleans;

public class LogicBooleanLoader$ArrayContextReader$ArrayGetUnit extends LogicBooleanLoader$ArrayContextReader$ArrayGet {
   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      return UnitReference.unitContextChangingContext;
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      return UnitReference$UnitContextChangingBooleanByLogic.create(this, var1);
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.unit;
   }
}

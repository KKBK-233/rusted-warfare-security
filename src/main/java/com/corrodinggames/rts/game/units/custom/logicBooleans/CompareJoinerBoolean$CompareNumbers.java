package com.corrodinggames.rts.game.units.custom.logicBooleans;

public abstract class CompareJoinerBoolean$CompareNumbers extends CompareJoinerBoolean {
   @Override
   public LogicBoolean validateAndOptimize(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      boolean var6 = true;

      for (LogicBoolean var10 : this.children) {
         if (var10.getReturnType() != LogicBoolean$ReturnType.number) {
            throw new BooleanParseException("Non-number type while using " + this.type());
         }

         if (!(var10 instanceof LogicBoolean$StaticValueBoolean)) {
            var6 = false;
         }
      }

      if (var6) {
      }

      return super.validateAndOptimize(var1, var2, var3, var4, var5);
   }
}

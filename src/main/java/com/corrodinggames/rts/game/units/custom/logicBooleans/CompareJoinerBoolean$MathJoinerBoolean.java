package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public abstract class CompareJoinerBoolean$MathJoinerBoolean extends CompareJoinerBoolean {
   @Override
   public boolean read(y var1) {
      return false;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.number;
   }

   @Override
   public LogicBoolean validateAndOptimize(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      if (this instanceof CompareJoinerBoolean$MathAddJoinerBoolean) {
         boolean var6 = false;

         for (LogicBoolean var10 : this.children) {
            if (var10.getReturnType() == LogicBoolean$ReturnType.string) {
               var6 = true;
            }
         }

         if (var6) {
            CompareJoinerBoolean$StringJoinerBoolean var14 = new CompareJoinerBoolean$StringJoinerBoolean();
            var14.children = this.children;
            return var14.validateAndOptimize(var1, var2, var3, var4, var5);
         }
      }

      boolean var11 = true;

      for (LogicBoolean var17 : this.children) {
         if (!(var17 instanceof LogicBoolean$StaticValueBoolean)) {
            var11 = false;
         }

         if (var17.getReturnType() != LogicBoolean$ReturnType.number) {
            throw new BooleanParseException("Unexpected type while using " + this.type() + " got: " + var17.getReturnType().name());
         }
      }

      if (var11) {
         float var13 = this.readNumber(null);
         return new LogicBoolean$StaticValueBoolean(var13);
      } else if (var5) {
         throw new BooleanParseException("Cannot return number here, expected boolean");
      } else {
         return super.validateAndOptimize(var1, var2, var3, var4, var5);
      }
   }
}

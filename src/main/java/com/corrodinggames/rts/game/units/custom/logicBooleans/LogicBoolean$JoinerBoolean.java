package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.j;

public abstract class LogicBoolean$JoinerBoolean extends LogicBoolean {
   LogicBoolean[] children;

   public abstract String type();

   public static LogicBoolean$JoinerBoolean getNewJoiner(String var0) {
      LogicBoolean$JoinerBoolean var1;
      if (var0.equals("or")) {
         var1 = new LogicBoolean$OrBoolean();
      } else if (var0.equals("and")) {
         var1 = new LogicBoolean$AndBoolean();
      } else if (var0.equals("==")) {
         var1 = new CompareJoinerBoolean$CompareEqualBoolean();
      } else if (var0.equals("!=")) {
         var1 = new CompareJoinerBoolean$CompareNotEqualBoolean();
      } else if (var0.equals(">")) {
         var1 = new CompareJoinerBoolean$CompareGreaterThanNumbers();
      } else if (var0.equals(">=")) {
         var1 = new CompareJoinerBoolean$CompareGreaterThanOrEqualNumbers();
      } else if (var0.equals("<")) {
         var1 = new CompareJoinerBoolean$CompareLessThanNumbers();
      } else if (var0.equals("<=")) {
         var1 = new CompareJoinerBoolean$CompareLessThanOrEqualNumbers();
      } else if (var0.equals("%")) {
         var1 = new CompareJoinerBoolean$MathModulusJoinerBoolean();
      } else if (var0.equals("+")) {
         var1 = new CompareJoinerBoolean$MathAddJoinerBoolean();
      } else if (var0.equals("-")) {
         var1 = new CompareJoinerBoolean$MathSubtractJoinerBoolean();
      } else if (var0.equals("*")) {
         var1 = new CompareJoinerBoolean$MathMultiplyJoinerBoolean();
      } else {
         if (!var0.equals("/")) {
            throw new BooleanParseException("Unknown joiner:'" + var0 + "'");
         }

         var1 = new CompareJoinerBoolean$MathDivideJoinerBoolean();
      }

      return var1;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      String var2 = "(";
      boolean var3 = true;

      for (LogicBoolean var7 : this.children) {
         if (var3) {
            var3 = false;
         } else {
            var2 = var2 + " " + this.type() + " ";
         }

         var2 = var2 + var7.getMatchFailReasonForPlayer(var1);
      }

      return var2 + ")";
   }

   @Override
   public String getDebugDetails(j var1) {
      String var2 = "(";
      boolean var3 = true;

      for (LogicBoolean var7 : this.children) {
         if (var3) {
            var3 = false;
         } else {
            var2 = var2 + " " + this.type() + " ";
         }

         var2 = var2 + var7.getDebugDetails(var1);
      }

      return var2 + ")";
   }

   @Override
   public final void validate(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
   }

   @Override
   public LogicBoolean validateAndOptimize(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      return this;
   }

   public boolean requireBooleanChildren() {
      return true;
   }
}

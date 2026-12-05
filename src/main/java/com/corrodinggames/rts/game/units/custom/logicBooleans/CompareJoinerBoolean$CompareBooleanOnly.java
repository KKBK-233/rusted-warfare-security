package com.corrodinggames.rts.game.units.custom.logicBooleans;

public abstract class CompareJoinerBoolean$CompareBooleanOnly extends CompareJoinerBoolean {
   @Override
   public boolean requireBooleanChildren() {
      return false;
   }

   @Override
   public LogicBoolean validateAndOptimize(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      if (this.children.length < 2) {
         throw new BooleanParseException("Expected 2 or more elements while using " + this.type() + " have: " + this.children.length);
      }

      boolean var6 = false;
      LogicBoolean$ReturnType var7 = null;

      for (LogicBoolean var11 : this.children) {
         if (!LogicBoolean.isStaticNull(var11)) {
            var7 = var11.getReturnType();
            break;
         }

         var6 = true;
      }

      if (var7 == null) {
         var7 = LogicBoolean$ReturnType.unit;
      }

      if (var6 && var7 != LogicBoolean$ReturnType.string && var7 != LogicBoolean$ReturnType.unit) {
         throw new BooleanParseException(var7 + " cannot be compared to null using " + this.type());
      }

      for (LogicBoolean var25 : this.children) {
         LogicBoolean$ReturnType var12 = var25.getReturnType();
         if (var7 != var12 && !LogicBoolean.isStaticNull(var25)) {
            throw new BooleanParseException("Mixing types: " + var7 + " and " + var12 + " while using " + this.type());
         }
      }

      if (var7 == LogicBoolean$ReturnType.number) {
         if (this instanceof CompareJoinerBoolean$CompareEqualBoolean) {
            CompareJoinerBoolean$CompareEqualNumbers var20 = new CompareJoinerBoolean$CompareEqualNumbers();
            var20.children = this.children;
            return var20.validateAndOptimize(var1, var2, var3, var4, var5);
         } else if (this instanceof CompareJoinerBoolean$CompareNotEqualBoolean) {
            CompareJoinerBoolean$CompareNotEqualNumbers var19 = new CompareJoinerBoolean$CompareNotEqualNumbers();
            var19.children = this.children;
            return var19.validateAndOptimize(var1, var2, var3, var4, var5);
         } else {
            throw new BooleanParseException("Unhandled compare type: " + this.type() + " while using numbers");
         }
      } else if (var7 == LogicBoolean$ReturnType.bool) {
         LogicBoolean$StaticBoolean var18 = null;

         for (LogicBoolean var27 : this.children) {
            if (var27 instanceof LogicBoolean$StaticBoolean) {
               var18 = (LogicBoolean$StaticBoolean)var27;
            }
         }

         if (var18 != null && this instanceof CompareJoinerBoolean$CompareEqualBoolean) {
         }

         return super.validateAndOptimize(var1, var2, var3, var4, var5);
      } else if (var7 == LogicBoolean$ReturnType.string) {
         if (this instanceof CompareJoinerBoolean$CompareEqualBoolean) {
            CompareJoinerBoolean$CompareEqualStrings var17 = new CompareJoinerBoolean$CompareEqualStrings();
            var17.children = this.children;
            return var17.validateAndOptimize(var1, var2, var3, var4, var5);
         } else if (this instanceof CompareJoinerBoolean$CompareNotEqualBoolean) {
            CompareJoinerBoolean$CompareNotEqualStrings var16 = new CompareJoinerBoolean$CompareNotEqualStrings();
            var16.children = this.children;
            return var16.validateAndOptimize(var1, var2, var3, var4, var5);
         } else {
            throw new BooleanParseException("Unhandled compare type: " + this.type() + " while using numbers");
         }
      } else if (var7 != LogicBoolean$ReturnType.unit) {
         throw new BooleanParseException("Unhandled type: " + var7 + " while using " + this.type());
      } else if (this instanceof CompareJoinerBoolean$CompareEqualBoolean) {
         CompareJoinerBoolean$CompareEqualUnits var15 = new CompareJoinerBoolean$CompareEqualUnits();
         var15.children = this.children;
         return var15.validateAndOptimize(var1, var2, var3, var4, var5);
      } else if (this instanceof CompareJoinerBoolean$CompareNotEqualBoolean) {
         CompareJoinerBoolean$CompareNotEqualUnits var14 = new CompareJoinerBoolean$CompareNotEqualUnits();
         var14.children = this.children;
         return var14.validateAndOptimize(var1, var2, var3, var4, var5);
      } else {
         throw new BooleanParseException("Unhandled compare type: " + this.type() + " while using numbers");
      }
   }
}

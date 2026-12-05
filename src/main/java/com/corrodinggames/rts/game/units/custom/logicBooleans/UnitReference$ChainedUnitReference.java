package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;

public class UnitReference$ChainedUnitReference extends UnitReference {
   UnitReference[] chain;

   UnitReference$ChainedUnitReference(UnitReference[] var1) {
      this.chain = var1;
   }

   @Override
   public am getSingleRaw(y var1) {
      UnitReference[] var2 = this.chain;
      am var3 = var1;
      LogicBoolean.outerUnitParameterContext = var1;

      for (int var4 = 0; var4 < var2.length; var4++) {
         var3 = var2[var4].get(var3);
         if (var3 == null) {
            return null;
         }
      }

      LogicBoolean.outerUnitParameterContext = null;
      return var3;
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      UnitReference[] var2 = this.chain;
      am var3 = var1;
      String var4 = "";
      if (var3 instanceof y) {
         LogicBoolean.outerUnitParameterContext = (y)var3;
      }

      var4 = var4 + "[";

      for (int var5 = 0; var5 < var2.length; var5++) {
         var4 = var4 + var2[var5].getMatchFailReasonForPlayer(var1);
         if (var5 != var2.length - 1) {
            var4 = var4 + ",";
         }

         var3 = var2[var5].get(var3);
         if (var3 == null) {
            var4 = var4 + "<null>";
            break;
         }
      }

      LogicBoolean.outerUnitParameterContext = null;
      return var4 + "]";
   }
}

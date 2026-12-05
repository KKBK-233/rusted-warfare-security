package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.l;
import java.util.ArrayList;

public class UnitReference$UnitContextChangingBooleanByLogic extends LogicBoolean {
   LogicBoolean targetBoolean;
   LogicBoolean dynamicContext;
   LogicBoolean[] dynamicContextChain;

   public static UnitReference$UnitContextChangingBooleanByLogic create(LogicBoolean var0, LogicBoolean var1) {
      ArrayList var2 = null;
      if (var1 instanceof UnitReference$UnitContextChangingBooleanByLogic) {
         UnitReference$UnitContextChangingBooleanByLogic var3 = (UnitReference$UnitContextChangingBooleanByLogic)var1;
         var2 = new ArrayList();
         var2.add(var0);
         if (var3.dynamicContextChain != null) {
            LogicBoolean[] var4 = var3.dynamicContextChain;

            for (LogicBoolean var8 : var4) {
               var2.add(var8);
            }
         } else {
            var2.add(var3.dynamicContext);
         }

         var1 = var3.targetBoolean;
      }

      UnitReference$UnitContextChangingBooleanByLogic var9 = new UnitReference$UnitContextChangingBooleanByLogic();
      if (var2 != null) {
         var9.dynamicContextChain = var2.toArray(new LogicBoolean[0]);
      } else {
         var9.dynamicContext = var0;
      }

      var9.targetBoolean = var1;
      if (var0 == null) {
         throw new RuntimeException("dynamicContext==null");
      } else if (var0.getReturnType() != LogicBoolean$ReturnType.unit) {
         throw new RuntimeException("dynamicContext type!=unit. Got:" + var0.getReturnType());
      } else {
         return var9;
      }
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      return super.setChild(var1);
   }

   public y getUnitContext(y var1) {
      if (this.dynamicContextChain != null) {
         y var8 = var1;

         for (LogicBoolean var6 : this.dynamicContextChain) {
            am var7 = var6.readUnit(var8);
            if (!(var7 instanceof y)) {
               return null;
            }

            var8 = (y)var7;
         }

         return var8;
      } else {
         am var2 = this.dynamicContext.readUnit(var1);
         return !(var2 instanceof y) ? null : (y)var2;
      }
   }

   @Override
   public boolean read(y var1) {
      LogicBoolean.setOuterUnitParameterContext(var1);

      try {
         y var2 = this.getUnitContext(var1);
         return var2 == null ? false : this.targetBoolean.read(var2);
      } finally {
         LogicBoolean.clearOuterUnitParameterContext();
      }
   }

   @Override
   public float readNumber(y var1) {
      LogicBoolean.setOuterUnitParameterContext(var1);

      try {
         y var2 = this.getUnitContext(var1);
         return var2 == null ? 0.0F : this.targetBoolean.readNumber(var2);
      } finally {
         LogicBoolean.clearOuterUnitParameterContext();
      }
   }

   @Override
   public String readString(y var1) {
      LogicBoolean.setOuterUnitParameterContext(var1);

      try {
         y var2 = this.getUnitContext(var1);
         return var2 == null ? "<unit not found>" : this.targetBoolean.readString(var2);
      } finally {
         LogicBoolean.clearOuterUnitParameterContext();
      }
   }

   @Override
   public am readUnit(y var1) {
      LogicBoolean.setOuterUnitParameterContext(var1);

      try {
         y var2 = this.getUnitContext(var1);
         return var2 == null ? null : this.targetBoolean.readUnit(var2);
      } finally {
         LogicBoolean.clearOuterUnitParameterContext();
      }
   }

   @Override
   public void forMeta(l var1) {
   }

   public UnitReference$UnitContextChangingBooleanByLogic with(l var1, String var2, String var3) {
      return this;
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return this.targetBoolean.getReturnType();
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      if (this.dynamicContextChain != null) {
         String var18 = "";
         y var21 = var1;
         LogicBoolean.setOuterUnitParameterContext(var1);

         try {
            for (LogicBoolean var7 : this.dynamicContextChain) {
               var18 = var18 + var7.getMatchFailReasonForPlayer(var21);
               am var8 = var7.readUnit(var21);
               if (!(var8 instanceof y)) {
                  return var18 + "<unit not found>";
               }

               var18 = var18 + ".";
               var21 = (y)var8;
            }

            var18 = var18 + this.targetBoolean.getMatchFailReasonForPlayer(var21);
         } finally {
            LogicBoolean.clearOuterUnitParameterContext();
         }

         return var18;
      } else {
         LogicBoolean.setOuterUnitParameterContext(var1);

         try {
            am var2 = this.dynamicContext.readUnit(var1);
            String var3;
            if (!(var2 instanceof y)) {
               var3 = "=<unit not found> (type:" + this.dynamicContext.getReturnType() + ")";
            } else {
               var3 = "." + this.targetBoolean.getMatchFailReasonForPlayer((y)var2);
            }

            return this.dynamicContext.getMatchFailReasonForPlayer(var1) + var3;
         } finally {
            LogicBoolean.clearOuterUnitParameterContext();
         }
      }
   }
}

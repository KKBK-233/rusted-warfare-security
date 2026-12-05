package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;

public class LogicBooleanLoader$ArrayContextReader$ArrayContains extends LogicBooleanLoader$ArrayContextReader$ArrayFunction {
   public LogicBoolean value;
   LogicBoolean targetArray;
   public LogicBoolean$ReturnType elementType;

   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      return LogicBooleanLoader.voidNumberContextReader;
   }

   @Override
   public void setArrayTarget(LogicBoolean var1) {
      this.targetArray = var1;
      LogicBoolean$ReturnType var2 = var1.getReturnType();
      this.elementType = LogicBoolean$ReturnType.getArrayBaseType(var2);
      if (this.value.getReturnType() != this.elementType) {
         throw new BooleanParseException("Expected value of type: " + this.elementType + " (got:" + this.value.getReturnType() + ")");
      }
   }

   @Override
   public void setArgumentsRaw(String var1, l var2, String var3) {
      if (var1 != null && !"".equals(var1)) {
         ArrayList var4 = al.a(var1, ",", false);
         this.validateNumberOfArguments(var4.size());
         this.value = LogicBooleanLoader.parseBooleanBlock(var2, (String)var4.get(0), false);
         if (this.value == null) {
            throw new BooleanParseException("Expected non-null argument");
         }
      } else {
         this.validateNumberOfArguments(0);
      }
   }

   public void validateNumberOfArguments(int var1) {
      if (var1 != 1) {
         throw new BooleanParseException("Expected 1 argument");
      }
   }

   @Override
   public void validate(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      super.validate(var1, var2, var3, var4, var5);
      if (this.value == null) {
         throw new BooleanParseException("No value");
      }
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.bool;
   }

   @Override
   public boolean read(y var1) {
      int var2 = indexOf(var1, this.targetArray, this.value);
      return var2 != -1;
   }

   public static final int indexOf(y var0, LogicBoolean var1, LogicBoolean var2) {
      int var3 = var1.getArraySize(var0);
      LogicBoolean$ReturnType var4 = var2.getReturnType();
      if (var4 == LogicBoolean$ReturnType.bool) {
         boolean var5 = var2.read(var0);

         for (int var6 = 0; var6 < var3; var6++) {
            LogicBoolean var7 = var1.readArrayElement(var0, var6);
            if (var7.read(var0) == var5) {
               return var6;
            }
         }
      } else if (var4 == LogicBoolean$ReturnType.number) {
         float var12 = var2.readNumber(var0);

         for (int var15 = 0; var15 < var3; var15++) {
            LogicBoolean var18 = var1.readArrayElement(var0, var15);
            float var8 = var18.readNumber(var0);
            if (f.j(var12, var8)) {
               return var15;
            }
         }
      } else if (var4 == LogicBoolean$ReturnType.unit) {
         am var13 = var2.readUnit(var0);
         if (VariableScope.isMarker(var13)) {
            if (var13 == null) {
               return -1;
            }

            float var16 = var13.eo;
            float var19 = var13.ep;
            int var21 = var13.bX.k;
            Object var14 = null;

            for (int var9 = 0; var9 < var3; var9++) {
               LogicBoolean var10 = var1.readArrayElement(var0, var9);
               am var11 = var10.readUnit(var0);
               if (var11 != null && f.j(var16, var11.eo) && f.j(var19, var11.ep) && var21 == var11.bX.k) {
                  return var9;
               }
            }
         } else {
            for (int var17 = 0; var17 < var3; var17++) {
               LogicBoolean var20 = var1.readArrayElement(var0, var17);
               am var22 = var20.readUnit(var0);
               if (var13 == var22) {
                  return var17;
               }
            }
         }
      }

      return -1;
   }

   public String getName() {
      return "contains";
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      String var2 = "";
      if (this.targetArray != null) {
         var2 = var2 + this.targetArray.getMatchFailReasonForPlayer(var1);
      }

      String var3 = null;
      if (var3 != null) {
         var3 = this.value.getMatchFailReasonForPlayer(var1);
      }

      var2 = var2 + "." + this.getName() + "(" + var3 + ")";
      return var2 + "=" + this.valueToStringDebug(var1);
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;

class LogicString$StringCast extends LogicString {
   LogicBoolean child;
   LogicBoolean$ReturnType sourceType;

   @Override
   public void setArgumentsRaw(String var1, l var2, String var3) {
      if (var1 != null && !"".equals(var1)) {
         ArrayList var4 = al.a(var1, ",", false);
         this.validateNumberOfArguments(var4.size());
         this.child = LogicBooleanLoader.parseBooleanBlock(var2, (String)var4.get(0), false);
         if (this.child == null) {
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

   public LogicString$StringCast() {
   }

   public static LogicBoolean createStringCast(LogicBoolean var0) {
      LogicString$StringCast var1 = new LogicString$StringCast();
      var1.child = var0;
      return var1.validateAndOptimize("cast", "", "", null, false);
   }

   @Override
   public LogicBoolean validateAndOptimize(String var1, String var2, String var3, LogicBooleanLoader$LogicBooleanContext var4, boolean var5) {
      this.sourceType = this.child.getReturnType();
      if (this.child instanceof LogicString$StaticString) {
         return this.child;
      } else if (this.child instanceof LogicBoolean$StaticBoolean) {
         return new LogicString$StaticString(this.readString(null));
      } else {
         return this.child instanceof LogicBoolean$StaticValueBoolean
            ? new LogicString$StaticString(this.readString(null))
            : super.validateAndOptimize(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public String readString(y var1) {
      return castToString(this.sourceType, this.child, var1);
   }

   public static String castToString(LogicBoolean$ReturnType var0, LogicBoolean var1, y var2) {
      if (var0 == LogicBoolean$ReturnType.number) {
         float var4 = var1.readNumber(var2);
         return f.a(var4, 2);
      }

      if (var0 == LogicBoolean$ReturnType.unit) {
         return am.A(var1.readUnit(var2));
      }

      if (var0 == LogicBoolean$ReturnType.string) {
         return var1.readString(var2);
      }

      if (var0 == LogicBoolean$ReturnType.numberArray) {
         return arrayToString(var2, var1);
      }

      if (var0 == LogicBoolean$ReturnType.boolArray) {
         return arrayToString(var2, var1);
      }

      boolean var3 = var1.read(var2);
      return var3 ? "true" : "false";
   }
}

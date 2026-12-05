package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.e.a;

public class LogicBooleanGameFunctions$ResourceScope extends LogicBooleanLoader$LogicBooleanScopeOnly {
   @Override
   public LogicBoolean parseNextElementInChain(String var1, l var2, String var3, boolean var4, String var5, String var6, LogicBoolean var7) {
      String var8 = var3;
      a var9 = var2.j(var8);
      if (var9 == null) {
         throw new BooleanParseException("'" + var5 + "': Could not find resource: '" + var8 + "'");
      }

      LogicBooleanGameFunctions$ResourceCountBoolean var10 = new LogicBooleanGameFunctions$ResourceCountBoolean();
      var10.meta = var2;
      var10.type = var9;
      return var10;
   }
}

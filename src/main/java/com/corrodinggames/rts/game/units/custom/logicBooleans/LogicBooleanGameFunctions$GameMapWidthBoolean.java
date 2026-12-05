package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.gameFramework.l;

public class LogicBooleanGameFunctions$GameMapWidthBoolean extends LogicNumberFunction {
   @Override
   public String getName() {
      return "game.mapWidth";
   }

   @Override
   public float readNumber(y var1) {
      l var2 = l.B();
      return var2.bL.i();
   }
}

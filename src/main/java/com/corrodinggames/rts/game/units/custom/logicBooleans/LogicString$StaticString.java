package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicString$StaticString extends LogicString {
   String text;

   public LogicString$StaticString(String var1) {
      this.text = var1;
   }

   @Override
   public String readString(y var1) {
      return this.text;
   }
}

package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.y;

public class LogicString$Debug extends LogicString$WrappingLogicString {
   @Override
   public String readString(y var1) {
      return this.children[0].getMatchFailReasonForPlayer(var1);
   }
}

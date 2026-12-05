package com.corrodinggames.rts.game.units.custom.logicBooleans;

public abstract class CompareJoinerBoolean extends LogicBoolean$JoinerBoolean {
   @Override
   public boolean requireBooleanChildren() {
      return false;
   }
}

package com.corrodinggames.rts.game.units.custom;

public class bj extends com.corrodinggames.rts.game.units.f.i {
   com.corrodinggames.rts.game.f a;
   bk b;
   com.corrodinggames.rts.game.units.am c;
   com.corrodinggames.rts.game.f d;
   com.corrodinggames.rts.game.units.am e;

   @Override
   public void setup(com.corrodinggames.rts.game.units.y var1, float var2) {
   }

   @Override
   public int excludeTeam(com.corrodinggames.rts.game.units.y var1) {
      return -2;
   }

   @Override
   public com.corrodinggames.rts.game.n onlyEnemiesOfTeam(com.corrodinggames.rts.game.units.y var1) {
      return null;
   }

   @Override
   public com.corrodinggames.rts.game.n onlyTeam(com.corrodinggames.rts.game.units.y var1) {
      return null;
   }

   @Override
   public void callback(com.corrodinggames.rts.game.units.y var1, float var2, com.corrodinggames.rts.game.units.am var3) {
   }
}

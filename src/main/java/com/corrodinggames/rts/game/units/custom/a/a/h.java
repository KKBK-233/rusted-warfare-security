package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.a.s;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$CachedWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryNames;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$MemoryWriter;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableData;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableDataArray;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableDefinition;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope$VariableName;
import com.corrodinggames.rts.gameFramework.utility.ab;

public class h extends com.corrodinggames.rts.game.units.custom.a.a {
   VariableScope$CachedWriter a;
   boolean b;
   LogicBoolean c;
   LogicBoolean d;
   VariableScope$MemoryNames e;

   public static void a(
      com.corrodinggames.rts.game.units.custom.l var0,
      ab var1,
      String var2,
      String var3,
      com.corrodinggames.rts.game.units.custom.a.d var4,
      String var5,
      boolean var6
   ) {
      boolean var7 = var1.a(var2, var3 + "swapCustomTarget1And2", false);
      LogicBoolean var8 = var1.b(var0, var2, var3 + "setCustomTarget1", null);
      LogicBoolean var9 = var1.b(var0, var2, var3 + "setCustomTarget2", null);
      VariableScope$MemoryWriter var10 = null;
      String var11 = var1.b(var2, var3 + "setUnitMemory", (String)null);
      if (var11 != null) {
         var10 = VariableScope.createMemoryWriter(var11, var0, var2, var3 + "setUnitMemory");
      }

      String var12 = var1.b(var2, var3 + "shrinkArrays", (String)null);
      VariableScope$MemoryNames var13 = null;
      if (var12 != null) {
         var13 = VariableScope.createMemoryNameList(var12, var0, null, var2, var3 + "shrinkArrays");

         for (VariableScope$VariableName var15 : var13.names) {
            VariableScope$VariableDefinition var16 = var0.r.get(var15);
            if (var16 == null) {
               throw new bo("Failed to find defined memory: " + var15, var2, var3 + "shrinkArrays");
            }

            if (!LogicBoolean$ReturnType.isArrayType(var16.type)) {
               throw new bo("Memory: " + var15 + " is type: " + var16.type + " expected an array type", var2, var3 + "shrinkArrays");
            }

            if (var16.type != LogicBoolean$ReturnType.numberArray && var16.type != LogicBoolean$ReturnType.unitArray) {
               throw new bo(
                  "Memory: " + var15 + " is type: " + var16.type + " only number and unit arrays are supported by shrinkArrays", var2, var3 + "shrinkArrays"
               );
            }
         }
      }

      if (var7 || var8 != null || var9 != null || var10 != null || var13 != null) {
         h var17 = new h();
         var17.a = var10;
         var17.b = var7;
         var17.c = var8;
         var17.d = var9;
         var17.e = var13;
         var4.ac.add(var17);
      }
   }

   @Override
   public boolean a(com.corrodinggames.rts.game.units.custom.j var1, s var2, PointF var3, am var4, int var5) {
      if (this.a != null) {
         this.a.writeToUnit(var1);
      }

      if (this.b) {
         am var6 = var1.bu;
         var1.bu = var1.bv;
         var1.bv = var6;
      }

      if (this.c != null) {
         am var7 = this.c.readUnit(var1);
         var7 = VariableScope.getSafeUnitReferenceForStorage(var7);
         var1.bu = var7;
      }

      if (this.d != null) {
         am var9 = this.d.readUnit(var1);
         var9 = VariableScope.getSafeUnitReferenceForStorage(var9);
         var1.bv = var9;
      }

      if (this.e != null) {
         a(var1, this.e);
      }

      return true;
   }

   public static void a(com.corrodinggames.rts.game.units.custom.j var0, VariableScope$MemoryNames var1) {
      if (var0.bw != null) {
         for (VariableScope$VariableName var3 : var1.names) {
            VariableScope$VariableData var4 = var0.bw.getDataObjectRaw(var3);
            if (var4 != null && var4 instanceof VariableScope$VariableDataArray) {
               VariableScope$VariableDataArray var5 = (VariableScope$VariableDataArray)var4;
               var5.shrink();
            }
         }
      }
   }
}

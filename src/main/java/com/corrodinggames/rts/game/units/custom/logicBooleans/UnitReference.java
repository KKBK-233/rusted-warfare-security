package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.am;
import com.corrodinggames.rts.game.units.t;
import com.corrodinggames.rts.game.units.y;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.game.units.custom.v;
import com.corrodinggames.rts.gameFramework.utility.ab;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public abstract class UnitReference extends LogicBoolean implements Cloneable {
   public static final UnitReference$SelfUnitReference selfUnitReference = new UnitReference$SelfUnitReference();
   static HashMap referenceTypes = new HashMap();
   static final LogicBooleanLoader$LogicBooleanContext unitContextChangingContext = new UnitReference$UnitContextChangingContext();
   static final LogicBooleanLoader$LogicBooleanContext placeholderUnitContext = new UnitReference$UnitContextChangingContext();

   public final am get(am var1) {
      return !(var1 instanceof y) ? null : this.getSingleRaw((y)var1);
   }

   public final am get(y var1) {
      return this.getSingleRaw(var1);
   }

   public final am getRealUnitOnly(y var1) {
      am var2 = this.getSingleRaw(var1);
      return var2 instanceof t ? null : var2;
   }

   public abstract am getSingleRaw(y var1);

   @Override
   public void forMeta(l var1) {
   }

   static void addUnitReferenceType(UnitReference var0, String... var1) {
      for (String var5 : var1) {
         var5 = var5.toLowerCase(Locale.ROOT);
         referenceTypes.put(var5, var0);
         String var6 = var5.replace("self.", "subject.");
         if (!var6.equals(var5)) {
         }
      }
   }

   public static UnitReference$UnitReferenceOrUnitType parseUnitTypeOrReferenceFromConf(
      l var0, ab var1, String var2, String var3, UnitReference$UnitReferenceOrUnitType var4
   ) {
      String var5 = var1.b(var2, var3, (String)null);
      return parseUnitTypeOrReference(var0, var5, var2, var3, var4);
   }

   public static UnitReference$UnitReferenceOrUnitType parseUnitTypeOrReference(
      l var0, String var1, String var2, String var3, UnitReference$UnitReferenceOrUnitType var4
   ) {
      if (var1 == null) {
         return var4;
      }

      var1 = var1.trim();
      if (!"".equals(var1) && !"NONE".equalsIgnoreCase(var1)) {
         if (var1.toLowerCase(Locale.ROOT).startsWith("unitref ")) {
            UnitReference var7 = parseUnitReference(var0, var1, var2, var3, null, true);
            return new UnitReference$UnitReferenceOrUnitType(var7);
         }

         v var5 = var0.a(var1, var3, var2);
         if (var5 != null) {
            var5.f = true;
         }

         return new UnitReference$UnitReferenceOrUnitType(var5);
      } else {
         return var4;
      }
   }

   public static UnitReference parseUnitReferenceFromConf(l var0, ab var1, String var2, String var3, UnitReference var4) {
      String var5 = var1.b(var2, var3, (String)null);
      return parseUnitReference(var0, var5, var2, var3, var4, false);
   }

   public static UnitReference parseUnitReference(l var0, String var1, String var2, String var3, UnitReference var4, boolean var5) {
      if (var1 == null) {
         return var4;
      }

      var1 = var1.trim();
      if (!"".equals(var1) && !"NONE".equalsIgnoreCase(var1)) {
         var1 = var1.toLowerCase(Locale.ROOT);
         if (var1.startsWith("unitref ")) {
            var1 = var1.substring("unitref ".length());
            var1 = var1.trim();
         }

         if (var1.equals("self")) {
            return selfUnitReference;
         }

         int var6 = var1.indexOf("(");
         if (var6 == -1) {
            var6 = var1.length();
         } else if (var1.indexOf(")") != var1.length() - 1) {
            throw new bo("[" + var2 + "]" + var3 + " UnitReference: Unexpected format for: '" + var1 + "'");
         }

         try {
            UnitReference var7 = parseSingleUnitReferenceBlock(var0, var1);
            if (var7 == null) {
               throw new RuntimeException("Unknown function:'" + var1 + "'");
            } else {
               return var7;
            }
         } catch (RuntimeException var8) {
            throw new RuntimeException("[" + var2 + "]" + var3 + " UnitReference error: " + var8.getMessage() + ", [parsing: '" + var1 + "']", var8);
         }
      } else {
         return var4;
      }
   }

   public static UnitReference parseSingleUnitReferenceElement(l var0, String var1) {
      String var2 = var1.split("\\(")[0];
      var2 = var2.trim().toLowerCase(Locale.ROOT);
      UnitReference var3 = (UnitReference)referenceTypes.get(var2);
      if (var3 == null) {
         return null;
      }

      String var4 = var1.substring(var2.length());
      var4 = var4.trim();
      if (var4.equals("")) {
         var4 = "()";
      }

      if (var4.startsWith("(") && var4.endsWith(")")) {
         var4 = var4.substring(1, var4.length() - 1);
         var4 = var4.trim();
         UnitReference var5 = var3.with(var0, var4, var2);
         if (var5 instanceof UnitReference$NullUnitReference) {
         }

         return var5;
      } else {
         throw new RuntimeException("Failed to parse unit reference arguments for:'" + var1 + "'");
      }
   }

   public static UnitReference parseSingleUnitReferenceBlock(l var0, String var1) {
      int var2 = al.b(var1);
      if (var2 != 0) {
         if (var2 > 0) {
            throw new RuntimeException("Brackets unbalanced for: '" + var1 + "'. A '(' was not closed.");
         }

         if (var2 < 0) {
            throw new RuntimeException("Brackets unbalanced for: '" + var1 + "'. Too many ')'.");
         }
      }

      var1 = var1.trim();
      var1 = LogicBooleanLoader.breakOuterLayerBrackets(var1);
      String[] var3 = al.b(var1, ".", false);
      ArrayList var4 = new ArrayList();
      boolean var5 = false;

      for (int var6 = 0; var6 < var3.length; var6++) {
         String var7 = var3[var6];
         if (var7.equalsIgnoreCase("self")) {
            var5 = true;
         } else {
            UnitReference var8 = parseSingleUnitReferenceElement(var0, var7);
            if (var8 == null) {
               throw new RuntimeException("Unknown unit reference:'" + var7 + "'");
            }

            var4.add(var8);
         }
      }

      if (var4.size() == 0) {
         if (var5) {
            return selfUnitReference;
         } else {
            throw new RuntimeException("Unexpected unit reference:'" + var1 + "'");
         }
      } else {
         if (var4.size() == 1) {
            return (UnitReference)var4.get(0);
         }

         UnitReference[] var11 = var4.toArray(new UnitReference[0]);
         return new UnitReference$ChainedUnitReference(var11);
      }
   }

   public UnitReference with(String var1) {
      return this.with(null, var1, null);
   }

   public UnitReference with(l var1, String var2, String var3) {
      UnitReference var4;
      try {
         var4 = (UnitReference)this.clone();
      } catch (CloneNotSupportedException var6) {
         throw new RuntimeException(var6);
      }

      var4.forMeta(var1);
      var4.setArgumentsRaw(var2, var1, var3);
      return var4;
   }

   @Override
   public boolean read(y var1) {
      return false;
   }

   @Override
   public am readUnit(y var1) {
      return this.getSingleRaw(var1);
   }

   @Override
   public LogicBoolean$ReturnType getReturnType() {
      return LogicBoolean$ReturnType.unit;
   }

   public String getClassDebugName() {
      return "<unit reference>";
   }

   @Override
   public String getMatchFailReasonForPlayer(y var1) {
      return this.getClassDebugName() + "(" + am.A(this.getSingleRaw(var1)) + ")";
   }

   @Override
   public LogicBooleanLoader$LogicBooleanContext createContext() {
      return unitContextChangingContext;
   }

   @Override
   public LogicBoolean setChild(LogicBoolean var1) {
      return UnitReference$UnitContextChangingBooleanByLogic.create(this, var1);
   }

   static {
      addUnitReferenceType(new UnitReference$AttachmentUnitReference(), "attachment");
      addUnitReferenceType(new UnitReference$ParentUnitReference(), "parent");
      addUnitReferenceType(new UnitReference$TransportingUnitReference(), "transporting");
      addUnitReferenceType(new UnitReference$ActiveWaypointTargetReference(), "activeWaypointTarget");
      addUnitReferenceType(new UnitReference$AttackingReference(), "attacking");
      addUnitReferenceType(new UnitReference$Memory1UnitReference(), "customTarget1");
      addUnitReferenceType(new UnitReference$Memory2UnitReference(), "customTarget2");
      addUnitReferenceType(new UnitReference$LastDamagedByUnitReference(), "lastDamagedBy");
      addUnitReferenceType(new UnitReference$NearestUnitReference(), "nearestUnit");
      addUnitReferenceType(new UnitReference$FirstUnitReference(), "globalSearchForFirstUnit");
      addUnitReferenceType(new UnitReference$NullUnitReference(), "nullUnit");
      addUnitReferenceType(new UnitReference$NullUnitReference(), "null");
      addUnitReferenceType(new UnitReference$GetOffsetAbsolute(), "getOffsetAbsolute");
      addUnitReferenceType(new UnitReference$GetOffsetRelative(), "getOffsetRelative");
      addUnitReferenceType(new UnitReference$GetAsMarker(), "getAsMarker");
      addUnitReferenceType(new UnitReference$ThisActionTargetReference(), "thisActionTarget");
      addUnitReferenceType(new UnitReference$EventSourceReference(), "eventSource");
   }
}

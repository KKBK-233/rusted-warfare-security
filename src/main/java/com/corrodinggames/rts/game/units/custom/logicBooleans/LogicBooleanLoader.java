package com.corrodinggames.rts.game.units.custom.logicBooleans;

import com.corrodinggames.rts.game.units.custom.l;
import com.corrodinggames.rts.gameFramework.f;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogicBooleanLoader {
   public static final boolean TRACE = false;
   static Pattern patternSingleQuote = Pattern.compile("'(.*)'");
   static Pattern patternDoubleQuote = Pattern.compile("\"(.*)\"");
   static Pattern patternInteger = Pattern.compile("(-?\\d*)");
   static Pattern patternFloat = Pattern.compile("(-?\\d*\\.\\d*)");
   static final LogicBooleanLoader$LogicBooleanContext defaultContextReader = new LogicBooleanLoader$DefaultContextReader();
   static final LogicBooleanLoader$LogicBooleanContext voidContextReader = new LogicBooleanLoader$VoidContextReader(null);
   static final LogicBooleanLoader$LogicBooleanContext voidNumberContextReader = new LogicBooleanLoader$VoidContextReader("Number");
   static final LogicBooleanLoader$LogicBooleanContext voidBoolContextReader = new LogicBooleanLoader$VoidContextReader("Bool");
   static final LogicBooleanLoader$LogicBooleanContext voidArrayContextReader = new LogicBooleanLoader$VoidContextReader("Array element");
   static final LogicBooleanLoader$LogicBooleanContext numberArrayContextReader = new LogicBooleanLoader$ArrayContextReader(LogicBoolean$ReturnType.numberArray);
   static final LogicBooleanLoader$LogicBooleanContext boolArrayContextReader = new LogicBooleanLoader$ArrayContextReader(LogicBoolean$ReturnType.boolArray);
   static final LogicBooleanLoader$LogicBooleanContext unitArrayContextReader = new LogicBooleanLoader$ArrayContextReader(LogicBoolean$ReturnType.unitArray);

   public static boolean isEmptyIgnoringPlusMinus(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if (var2 != '-' && var2 != '+' && var2 != ' ') {
            return false;
         }
      }

      return true;
   }

   public static LogicBoolean parseNumberBlock(l var0, String var1) {
      LogicBoolean var2 = parseBooleanBlock(var0, var1, false);
      if (var2 != null && var2.getReturnType() != LogicBoolean$ReturnType.number) {
         throw new RuntimeException("Expected number for: '" + var1 + "' got a " + var2.getReturnType() + " type");
      } else {
         return var2;
      }
   }

   public static LogicBoolean parseBooleanBlock(l var0, String var1, boolean var2) {
      int var3 = al.a(var1);
      if (var3 != 0) {
         if (var3 > 0) {
            throw new RuntimeException("Brackets unbalanced for: '" + var1 + "'. A '(' was not closed.");
         }

         if (var3 < 0) {
            throw new RuntimeException("Brackets unbalanced for: '" + var1 + "'. Too many ')'.");
         }
      }

      var1 = var1.trim();
      var1 = breakOuterLayerBrackets(var1);
      if (var1.length() > 1 && var1.charAt(0) == '-') {
         boolean var4 = false;

         for (int var5 = 1; var5 < var1.length(); var5++) {
            char var6 = var1.charAt(var5);
            if (var6 != ' ') {
               var4 = !Character.isDigit(var6);
            }
         }

         if (var4) {
            var1 = "0" + var1;
         }
      }

      String var27 = var1.toLowerCase(Locale.ROOT);
      String[] var28 = new String[]{"==", "!=", "<=", ">=", "<", ">"};
      String[] var29 = new String[]{"or", "and", "==", "!=", "<=", ">=", "<", ">", "%", "-", "+", "*", "/", "="};

      for (String var10 : var29) {
         if (f.c(var27, var10)) {
            boolean var11 = false;
            boolean var12 = false;
            if (var10.equals("and") || var10.equals("or")) {
               var11 = true;
               var12 = true;
            }

            ArrayList var13;
            if (var10.equals("<>")) {
               int var14 = al.a(var1, 0, var28);
               var13 = new ArrayList();
               var13.add(var1.substring(0, var14));
               int var15 = var14 + 2;
               if (var15 > var1.length() - 1) {
                  var15 = var1.length() - 1;
               }

               String var16 = var1.substring(var14, var15);
               if (!var16.endsWith("=")) {
                  var16 = var16.substring(0, 1);
               }

               var13.add(var1.substring(var14 + var16.length()));
               var10 = var16;
            } else if (var12) {
               var13 = al.a(var1, var10, var11, true);
            } else {
               var13 = al.a(var1, var10, var11, false);
            }

            if (var13.size() != 1) {
               if (var10.equals("=")) {
                  throw new RuntimeException("Unexpected assignment operator: '=', use '==' for comparison");
               }

               if (!((String)var13.get(0)).equals("") || var13.size() != 2 || !var10.equals("+") && !var10.equals("-")) {
                  ArrayList var43 = new ArrayList();
                  LogicBoolean$JoinerBoolean var45 = LogicBoolean$JoinerBoolean.getNewJoiner(var10);
                  boolean var48 = var45.requireBooleanChildren();
                  if (var48 && (var45 instanceof CompareJoinerBoolean$CompareNotEqualBoolean || var45 instanceof CompareJoinerBoolean$CompareEqualBoolean)) {
                     com.corrodinggames.rts.gameFramework.l.e(
                        var45.type() + " was set to require boolean. Workaround triggered. requireBooleanChildren:" + var45.requireBooleanChildren()
                     );
                     var48 = false;
                  }

                  boolean var17 = false;
                  int var18 = -1;
                  if (var10.equals("+") || var10.equals("-")) {
                     boolean var19 = false;

                     for (String var21 : var13) {
                        boolean var22 = isEmptyIgnoringPlusMinus(var21);
                        if (var22) {
                           var19 = true;
                           break;
                        }
                     }

                     if (var19) {
                        ArrayList var63 = new ArrayList();
                        String var67 = "";

                        for (String var23 : var13) {
                           if (isEmptyIgnoringPlusMinus(var23)) {
                              var67 = var67 + var23 + var10;
                           } else {
                              if (!var67.equals("")) {
                                 var23 = var67 + var23;
                                 var67 = "";
                              }

                              var63.add(var23);
                           }
                        }

                        if (!var67.equals("")) {
                           throw new RuntimeException("Unexpected empty last element using: " + var10);
                        }

                        var13 = var63;
                     }
                  }

                  if (var13.size() != 1) {
                     for (String var64 : var13) {
                        var18++;
                        if (var64.equals("")) {
                           if (var18 == 0) {
                              throw new RuntimeException("Unexpected empty element before: " + var10);
                           }

                           throw new RuntimeException("Unexpected empty element after: " + var10);
                        }

                        LogicBoolean var68;
                        try {
                           var68 = parseBooleanBlock(var0, var64, var48);
                        } catch (BooleanParseException var24) {
                           throw var24;
                        }

                        if (var68 == null) {
                           throw new RuntimeException("null on:'" + var1 + "'");
                        }

                        var43.add(var68);
                     }

                     var45.children = var43.toArray(new LogicBoolean[0]);
                     return var45.validateAndOptimize(var10, "", var1, null, var2);
                  }
               }
            }
         }
      }

      if (var27.startsWith("not ")) {
         String var33 = var1.substring("not ".length());
         LogicBoolean var36 = parseBooleanBlock(var0, var33, true);
         LogicBoolean$NotBoolean var38 = new LogicBoolean$NotBoolean(var36);
         return var38.validateAndOptimize("not", "", var33, null, var2);
      }

      if (var1.length() > 0) {
         String var30 = var1;
         if (var30.startsWith("+")) {
            var30 = var30.substring(1).trim();
         }

         var30 = al.c(var30);
         if (f.r(var30)) {
            if (var2) {
               throw new RuntimeException("Expected a boolean type here, not number: " + var30);
            }

            return LogicBoolean$StaticValueBoolean.getStaticNumber(var30);
         }

         String var34 = f.p(var1);
         if (var34 != null) {
            if (var2) {
               throw new RuntimeException("Expected a boolean type here, not string: " + var1);
            }

            return new LogicString$StaticString(var34);
         }
      }

      boolean var32 = false;
      boolean var35 = false;
      if (var1.startsWith("self.")) {
         var1 = var1.substring("self.".length());
         var32 = true;
      }

      String[] var37 = al.b(var1, ".", false);
      m var39 = new m();
      LogicBoolean var40 = null;
      String var41 = null;
      LogicBooleanLoader$LogicBooleanContext var42 = defaultContextReader;
      String var44 = null;

      for (int var46 = 0; var46 < var37.length; var46++) {
         String var49;
         if (var44 != null) {
            var49 = var44;
            var44 = null;
         } else {
            var49 = var37[var46];
         }

         if (f.b(var49, '[')) {
            int var53 = al.b(var49, "[", 0);
            if (var53 != -1) {
               if (var53 == 0) {
                  int var56 = al.b(var49, "]", 0);
                  if (var56 == -1 || var53 >= var56) {
                     throw new RuntimeException("Unexpected use of square brankets:'" + var49 + "'");
                  }

                  if (var56 < var49.length() - 1 && var56 > 0) {
                     String var60 = var49.substring(var53, var56 + 1);
                     String var65 = var49.substring(var56 + 1);
                     var44 = var65;
                     var46--;
                     var49 = var60;
                  }

                  if (var53 != 0 || var56 != var49.length() - 1 || var49.length() < 2) {
                     throw new RuntimeException("Error reading square brankets:'" + var49 + "'");
                  }

                  var49 = var49.substring(1, var49.length() - 1);
                  var49 = "get(" + var49 + ")";
               } else {
                  String var57 = var49.substring(0, var53);
                  String var61 = var49.substring(var53);
                  var44 = var61;
                  var46--;
                  var49 = var57;
               }
            }
         }

         if (var49.equalsIgnoreCase("self")) {
            if (var35) {
               throw new RuntimeException("No field:'" + var49 + "' globals");
            }

            if (var37.length == 1) {
               return UnitReference.selfUnitReference;
            }

            var32 = true;
         } else if (var46 == 0 && var49.equalsIgnoreCase("game")) {
            var35 = true;
         } else {
            boolean var54 = var46 == var37.length - 1;
            String var58 = null;
            if (var32) {
               var58 = "self.";
            }

            if (var35) {
               var58 = "game.";
            }

            boolean var62 = var2;
            if (!var54) {
               var62 = false;
            }

            if (var40 != null) {
               var42 = var40.createContext();
            }

            LogicBoolean var66 = var42.parseNextElementInChain(var58, var0, var49, var62, var1, var41, var40);
            if (var66 == null) {
               throw new RuntimeException("Null function or field:'" + var49 + "'");
            }

            var40 = var66;
            var41 = var49;
            var32 = true;
            var39.add(var66);
         }
      }

      if (var39.size() == 0) {
         throw new RuntimeException("Unknown function:'" + var1 + "'");
      }

      LogicBoolean var47 = null;

      for (int var51 = var39.a - 1; var51 >= 0; var51--) {
         LogicBoolean var55 = (LogicBoolean)var39.get(var51);
         if (var47 != null) {
            var55 = var55.setChild(var47);
         }

         var47 = var55;
      }

      LogicBoolean$ReturnType var52 = var47.getReturnType();
      if (var52 == LogicBoolean$ReturnType.voidReturn) {
         var47.throwVoidReturnError(var1);
         throw new RuntimeException("throwVoidReturnError");
      } else if (var2 && var52 != LogicBoolean$ReturnType.bool) {
         throw new BooleanParseException("Function:'" + var1 + "' is expected to return a boolean type but it returns type: " + var52);
      } else {
         return var47;
      }
   }

   public static String fixArguments(String var0) {
      String var1 = var0;
      var1 = var1.trim();
      if (var1.equals("")) {
         return "";
      } else if (var1.startsWith("(") && var1.endsWith(")")) {
         var1 = var1.substring(1, var1.length() - 1);
         return var1.trim();
      } else {
         throw new RuntimeException("Failed to parse function arguments:'" + var1 + "'");
      }
   }

   public static Matcher match(Pattern var0, String var1) {
      Matcher var2 = var0.matcher(var1);
      return var2.matches() ? var2 : null;
   }

   public static void setArgumentsWithMapping(LogicBooleanLoader$ParameterMapping var0, Object var1, String var2, l var3, String var4) {
      if (var4 == null) {
         var4 = var1.getClass().getSimpleName();
      }

      ArrayList var5 = new ArrayList();
      if (var2 != null && !"".equals(var2)) {
         ArrayList var6 = al.a(var2, ",", false);
         int var7 = 0;
         boolean var8 = false;

         for (String var10 : var6) {
            int var13 = al.a(var10, "=");
            String var11;
            String var12;
            if (var13 > 0) {
               var11 = var10.substring(0, var13);
               var12 = var10.substring(var13 + 1);
               var8 = true;
            } else {
               if (var8) {
                  throw new BooleanParseException(var4 + "(): SyntaxError: Cannot use non-keyword arg after keyword arg");
               }

               if (var0.numberOfPositionalParameters == 0) {
                  throw new BooleanParseException(var4 + "(): Function doesn't accept any non-keyword arguments.");
               }

               if (var0.numberOfPositionalParameters <= var7) {
                  throw new BooleanParseException(var4 + "(): Too many non-keyword arguments. Only " + var0.numberOfPositionalParameters + " accepted.");
               }

               var11 = null;

               for (String var15 : var0.parameters.keySet()) {
                  LogicBooleanLoader$ParameterMapping$FieldOrMethod var16 = (LogicBooleanLoader$ParameterMapping$FieldOrMethod)var0.parameters.get(var15);
                  if (var16.positionalOffset == var7) {
                     var11 = var15;
                     break;
                  }
               }

               if (var11 == null) {
                  throw new BooleanParseException("Error failed to find non-keyword argument index: " + var7);
               }

               var12 = var10;
            }

            String var23 = var11;
            var11 = var11.trim();
            var11 = var11.toLowerCase(Locale.ROOT);
            if (var5.contains(var11)) {
               throw new BooleanParseException("SyntaxError: Argument '" + var23 + "' has been listed more than once");
            }

            var5.add(var11);

            try {
               setArgumentWithMapping(var0, var1, var11, var12, var3);
            } catch (BooleanParseException var17) {
               throw var17;
            }

            var7++;
         }
      }

      for (String var19 : var0.parameters.keySet()) {
         LogicBooleanLoader$ParameterMapping$FieldOrMethod var20 = (LogicBooleanLoader$ParameterMapping$FieldOrMethod)var0.parameters.get(var19);
         if (var20.required && !var5.contains(var19)) {
            throw new BooleanParseException(var4 + "(): SyntaxError: Missing required argument: '" + var19 + "'");
         }
      }
   }

   public static Object getArgumentTextWithMapping(LogicBooleanLoader$ParameterMapping$FieldOrMethod var0, Object var1) {
      if (var0 != null && var0.field != null) {
         Object var2;
         try {
            var2 = var0.field.get(var1);
         } catch (IllegalArgumentException var4) {
            var4.printStackTrace();
            return "<error>";
         } catch (IllegalAccessException var5) {
            var5.printStackTrace();
            return "<error>";
         }

         return var2 == null ? null : var2;
      } else if (var0 != null && var0.method != null) {
         com.corrodinggames.rts.gameFramework.l.e("getArgumentTextWithMapping: method not supported");
         return "<method>";
      } else {
         com.corrodinggames.rts.gameFramework.l.e("getArgumentTextWithMapping: No method or field");
         return "<error>";
      }
   }

   public static void setArgumentWithMapping(LogicBooleanLoader$ParameterMapping var0, Object var1, String var2, String var3, l var4) {
      LogicBooleanLoader$ParameterMapping$FieldOrMethod var5 = (LogicBooleanLoader$ParameterMapping$FieldOrMethod)var0.parameters.get(var2);
      if (var5 != null && var5.field != null) {
         Class var16 = var5.type;
         Object var17 = convertParameterData(var3, var16, var4, var5.returnType, var2);
         if (var17 == null && var5.required) {
            throw new BooleanParseException("SyntaxError: Cannot set required argument: '" + var2 + "' to null");
         }

         try {
            var5.field.set(var1, var17);
         } catch (IllegalArgumentException var14) {
            var14.printStackTrace();
            String var21 = var14.getMessage();
            if (var21 == null) {
               throw new BooleanParseException("Error parameter:'" + var2 + "' on " + var1.getClass().getSimpleName(), var14);
            }

            var21 = var21.replace("com.corrodinggames.rts.game.units.custom.logicBooleans.", "");
            var21 = var21.replace("java.lang.", "");
            throw new BooleanParseException("Error parameter:'" + var2 + "': " + var21);
         } catch (IllegalAccessException var15) {
            throw new BooleanParseException("Error setting parameter:'" + var2 + "' on " + var1.getClass().getSimpleName(), var15);
         }
      } else if (var5 != null && var5.method != null) {
         Class var6 = var5.type;
         Object var7 = convertParameterData(var3, var6, var4, var5.returnType, var2);

         try {
            var5.method.invoke(var1, var7);
         } catch (IllegalArgumentException var11) {
            var11.printStackTrace();
            String var18 = var11.getMessage();
            if (var18 == null) {
               throw new BooleanParseException("Error parameter:'" + var2 + "' on " + var1.getClass().getSimpleName(), var11);
            }

            var18 = var18.replace("com.corrodinggames.rts.game.units.custom.logicBooleans.", "");
            var18 = var18.replace("java.lang.", "");
            throw new BooleanParseException("Error setting parameter:'" + var2 + "': " + var18);
         } catch (IllegalAccessException var12) {
            throw new BooleanParseException("Error setting parameter:'" + var2 + "' on " + var1.getClass().getSimpleName(), var12);
         } catch (InvocationTargetException var13) {
            Throwable var9 = var13.getCause();
            String var10 = "";
            if (var9 != null) {
               var10 = " - " + var9.getMessage();
            }

            throw new BooleanParseException("Error setting parameter:'" + var2 + "' on " + var1.getClass().getSimpleName() + var10, var13);
         }
      } else {
         throw new BooleanParseException(
            "No parameter:'" + var2 + "' on " + var1.getClass().getSimpleName() + " (Possible parameters:" + var0.allParametersString + ")"
         );
      }
   }

   public static List getAllFieldsInherited(List var0, Class var1) {
      var0.addAll(Arrays.asList(var1.getFields()));
      return var0;
   }

   public static Object convertParameterData(String var0, Class var1, l var2, LogicBoolean$ReturnType var3, String var4) {
      if (var0 == null) {
         return null;
      }

      var0 = var0.trim();
      if (var0.length() == 0) {
         return null;
      }

      if (var0.equals("null")) {
         return null;
      }

      if (var1 == LogicBoolean.class) {
         LogicBoolean var13 = parseBooleanBlock(var2, var0, false);
         if (var13 != null && var3 != null) {
            LogicBoolean$ReturnType var14 = var13.getReturnType();
            if (var3 != var14) {
               throw new BooleanParseException(
                  "Wrong type. Expected type: '" + var3 + "' for dynamic parameter '" + var4 + "' instead got type:'" + var14 + "' (parsing: " + var0 + ")"
               );
            }
         }

         return var13;
      } else if (f.s(var0)) {
         if (!f.c(var0, ".")) {
            return var1 == String.class ? var0 : Integer.parseInt(var0);
         } else {
            return var1 == String.class ? var0 : Float.parseFloat(var0);
         }
      } else {
         String var6 = var0.toLowerCase(Locale.ENGLISH);
         if ("false".equals(var6)) {
            return Boolean.FALSE;
         }

         if ("true".equals(var6)) {
            return Boolean.TRUE;
         }

         Matcher var5 = match(patternSingleQuote, var0);
         if (var5 != null) {
            return f.q(var5.group(1));
         }

         var5 = match(patternDoubleQuote, var0);
         if (var5 != null) {
            return f.q(var5.group(1));
         }

         var5 = match(patternInteger, var0);
         if (var5 != null) {
            return var1 == String.class ? var5.group(1) : Integer.parseInt(var5.group(1));
         }

         var5 = match(patternFloat, var0);
         if (var5 != null) {
            return var1 == String.class ? var5.group(1) : Float.parseFloat(var5.group(1));
         }

         String var7 = "null";
         if (var1 != null) {
            var7 = "data of " + var1.getSimpleName();
            if (var1 == String.class) {
               var7 = "string";
            }

            if (var1 == float.class) {
               var7 = "number";
            }

            if (var1 == int.class) {
               var7 = "integer";
            }

            if (var1 == boolean.class) {
               var7 = "boolean";
            }
         }

         String var8 = "Failed to read parameter '" + var4 + "' expected non-dynamic " + var7 + " got: " + var0 + "";
         if (var1 == String.class) {
            var8 = var8 + " (A quoted string was expected)";
         }

         throw new BooleanParseException(var8);
      }
   }

   public static String breakOuterLayerBrackets(String var0) {
      if (var0.startsWith("(") && var0.endsWith(")")) {
         int var1 = al.a(var0, 0);
         if (var1 == -1) {
            throw new RuntimeException("Brackets unbalanced. Starting '(' in '" + var0 + "' was not closed.");
         }

         if (var1 == var0.length() - 1) {
            var0 = var0.substring(1, var0.length() - 1);
            var0 = var0.trim();
            var0 = breakOuterLayerBrackets(var0);
         }
      }

      return var0;
   }
}

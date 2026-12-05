package com.corrodinggames.rts.gameFramework.utility;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.custom.bb;
import com.corrodinggames.rts.game.units.custom.bc;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.BooleanParseException;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$ReturnType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean$StaticValueBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBooleanLoader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ab {
   private static final Pattern g = Pattern.compile("\\p{C}");
   private static final Pattern h = Pattern.compile("\\s*\\[([^]]*)\\]\\s*");
   private static final Pattern i = Pattern.compile("\\s*([^=:]*)(?:=|:)(.*)");
   private LinkedHashMap j = new LinkedHashMap();
   String a = "ini";
   boolean b = true;
   LinkedHashSet c = new LinkedHashSet();
   public ArrayList d = new ArrayList();
   public ArrayList e = new ArrayList();
   private boolean k;
   public String f;

   public void a() {
      this.k = true;
      this.b = false;
   }

   public void a(String var1, String var2) {
      this.a(var1, var2, "Unknown");
   }

   public void a(String var1, String var2, String var3) {
      if (this.b) {
         this.c.add(var1 + ":" + var2);
      }
   }

   public void b() {
      if (!this.b) {
         throw new RuntimeException("Not tracking reads");
      }

      for (String var2 : this.j.keySet()) {
         if (var2 == null || !var2.startsWith("template_")) {
            boolean var3 = false;
            String var4 = null;
            Map var5 = (Map)this.j.get(var2);

            for (String var7 : var5.keySet()) {
               if (var7 == null || !var7.startsWith("@define ") && !var7.startsWith("@global ")) {
                  String var8 = var2 + ":" + var7;
                  if (!this.c.contains(var8)) {
                     String var9 = (String)var5.get(var7);
                     if (!"IGNORE".equals(var9) && var4 == null) {
                        if (var7 != null && var7.trim().equals("")) {
                           var4 = this.a + " Found line in [" + var2 + "] with no key name.";
                        } else {
                           var4 = this.a + ": The key '[" + var2 + "]" + var7 + "' was not used. (hint: make sure it's valid and in the right section)";
                        }
                     }
                  } else {
                     var3 = true;
                  }
               }
            }

            if (var4 != null) {
               if (!var3 && this.j.size() != 1) {
                  throw new RuntimeException(this.a + ": No keys in section: [" + var2 + "] were used (is this section named correctly?)");
               }

               throw new RuntimeException(var4);
            }
         }
      }
   }

   public int c() {
      try {
         MessageDigest var1 = MessageDigest.getInstance("MD5");

         for (String var3 : this.j.keySet()) {
            Map var4 = (Map)this.j.get(var3);

            for (String var6 : var4.keySet()) {
               String var7 = var3 + ":" + var6 + ":" + (String)var4.get(var6);
               byte[] var8 = var7.getBytes("UTF-8");
               var1.update(var8);
            }
         }

         byte[] var11 = var1.digest();
         BigInteger var12 = new BigInteger(1, var11);
         return var12.intValue();
      } catch (UnsupportedEncodingException var9) {
         throw new RuntimeException(var9);
      } catch (NoSuchAlgorithmException var10) {
         throw new RuntimeException(var10);
      }
   }

   public ab(String var1) {
      this.a = var1;
      this.f = var1;
      this.a(var1);
   }

   public ab(InputStream var1, String var2) {
      this.a = var2;
      this.a(var1);
   }

   public void a(String var1) {
      BufferedReader var2 = new BufferedReader(new FileReader(var1));
      this.a(var2);
   }

   public void a(InputStream var1) {
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, "UTF-8"));
      this.a(var2);
   }

   public void a(BufferedReader var1) {
      try {
         int var2 = 0;
         String var4 = null;
         boolean var5 = false;
         String var6 = "\"\"\"";
         String var7 = "";
         boolean var8 = false;

         String var3;
         label168:
         while ((var3 = var1.readLine()) != null) {
            var2++;
            if (var3.startsWith("\ufeff")) {
               var3 = var3.substring(1);
            }

            String var9 = var3.trim();
            boolean var10 = false;
            if (var5 || !var9.startsWith("#")) {
               if (com.corrodinggames.rts.gameFramework.f.c(var3, "\"\"\"")) {
                  int var11 = 0;
                  if (!var5 && var3.trim().startsWith("\"\"\"")) {
                     var8 = true;
                  }

                  while (true) {
                     int var12 = var3.indexOf("\"\"\"", var11);
                     if (var12 == -1) {
                        var7 = var7 + var3.substring(var11, var3.length());
                        if (var5) {
                           continue label168;
                        }

                        if (var8) {
                           var7 = "";
                           var8 = false;
                           continue label168;
                        }

                        var3 = var7;
                        var7 = "";
                        var8 = false;
                        var10 = true;
                        break;
                     }

                     var7 = var7 + var3.substring(var11, var12);
                     var11 = var12 + 3;
                     var5 = !var5;
                  }
               } else if (var5) {
                  var7 = var7 + var3;
                  continue;
               }

               if (var9.length() != 0) {
                  if (com.corrodinggames.rts.gameFramework.f.c(var3, "[")) {
                     Matcher var19 = h.matcher(var3);
                     if (var19.matches()) {
                        var4 = var19.group(1).trim();
                        continue;
                     }
                  }

                  if (var4 == null || !var4.startsWith("comment_")) {
                     Matcher var20 = i.matcher(var3);
                     if (var20.matches()) {
                        if (var4 == null) {
                           com.corrodinggames.rts.gameFramework.l.b("IniFile: " + this.a + "  line " + var2 + " is not in a [section]:'" + var3 + "'");
                           this.e.add("Line " + var2 + " is not in a [section]: '" + var3 + "'");
                        } else {
                           String var22 = var20.group(1).trim();
                           String var13 = var20.group(2);
                           if (!var10) {
                              var13 = var13.trim();
                           }

                           if (var22.equals("")) {
                              String var25 = this.a + ": Unexpected format on line " + var2 + ": Key cannot be empty for line '" + var3 + "'";
                              throw new IOException(var25);
                           }

                           LinkedHashMap var14 = (LinkedHashMap)this.j.get(var4);
                           if (var14 == null) {
                              this.j.put(var4, var14 = new LinkedHashMap());
                           }

                           if (var14.get(var22) != null) {
                              this.d.add(new ac(var4, var22));
                           }

                           var14.put(var22, var13);
                        }
                     } else {
                        var20 = g.matcher(var3);
                        if (var20.find()) {
                           if (var3.length() != 1) {
                              String var23 = var3.replaceAll("\\p{C}", "?");
                              String var24 = this.a
                                 + ": Unexpected format on line:"
                                 + var2
                                 + ": '"
                                 + var23
                                 + "' in ini file (hint: This line might have hidden unicode)";
                              throw new IOException(var24);
                           }
                        } else {
                           com.corrodinggames.rts.gameFramework.l.b(this.a + ": Unexpected format on line:" + var2 + ": '" + var3 + "' in ini file");
                           this.e.add(var3);
                        }
                     }
                  }
               }
            }
         }

         if (var5) {
            String var18 = this.a + ": End of file while in multi-line string (hint: You are likely missing a closing \"\"\")";
            throw new IOException(var18);
         }
      } finally {
         var1.close();
      }
   }

   private String a(String var1, String var2, boolean var3, String var4) {
      String var5 = this.a(var1, var2, var3);
      if (var5 != null) {
         this.a(var1, var2, var4);
      }

      return var5;
   }

   public String b(String var1, String var2) {
      Map var3 = (Map)this.j.get(var1);
      return var3 == null ? null : (String)var3.get(var2);
   }

   private String a(String var1, String var2, boolean var3) {
      Map var4 = (Map)this.j.get(var1);
      if (var4 == null) {
         if (!var3) {
            throw new RuntimeException("Could not find section: [" + var1 + "] in configuration file");
         } else {
            return null;
         }
      } else {
         String var5 = (String)var4.get(var2);
         if (var5 == null) {
            if (!var3) {
               throw new RuntimeException("Could not find: " + var2 + " in configuration file under [" + var1 + "]");
            } else {
               return null;
            }
         } else if (var5.equals("IGNORE")) {
            if (!var3) {
               throw new RuntimeException("Key: " + var2 + " under [" + var1 + "], is set to IGNORE but is required and has no default");
            } else {
               return null;
            }
         } else {
            return var5;
         }
      }
   }

   public String a(String var1, String var2, String var3, String var4) {
      String var5 = this.b(var1, var2, (String)null);
      String var6 = this.b(var1, var3, (String)null);
      if (var5 != null && var6 != null) {
         throw new RuntimeException("[" + var1 + "]Cannot set " + var2 + " and " + var3 + " at the same time");
      } else if (var5 != null) {
         return var5;
      } else {
         return var6 != null ? var6 : var4;
      }
   }

   public Boolean a(String var1, String var2, String var3, Boolean var4) {
      String var5 = this.a(var1, var2, var3, (String)null);
      if (var5 == null) {
         return var4;
      } else if (var5.equalsIgnoreCase("true")) {
         return true;
      } else if (var5.equalsIgnoreCase("false")) {
         return false;
      } else if (var5.equalsIgnoreCase("1")) {
         return true;
      } else if (var5.equalsIgnoreCase("0")) {
         return false;
      } else {
         throw new RuntimeException(var2 + ": unexpected boolean value:'" + var5 + "' in section:" + var1);
      }
   }

   public Boolean a(String var1, String var2, Boolean var3) {
      String var4 = this.b(var1, var2, (String)null);
      if (var4 == null) {
         return var3;
      } else if (var4.equalsIgnoreCase("true")) {
         return true;
      } else if (var4.equalsIgnoreCase("false")) {
         return false;
      } else if (var4.equalsIgnoreCase("1")) {
         return true;
      } else if (var4.equalsIgnoreCase("0")) {
         return false;
      } else {
         throw new RuntimeException(var2 + ": unexpected boolean value:'" + var4 + "' in section:" + var1);
      }
   }

   public void c(String var1, String var2) {
      throw new RuntimeException("Could not find " + var2 + " in configuration file in section:" + var1);
   }

   public boolean d(String var1, String var2) {
      Boolean var3 = this.a(var1, var2, (Boolean)null);
      if (var3 == null) {
         this.c(var1, var2);
      }

      return var3;
   }

   public String e(String var1, String var2) {
      String var3 = this.b(var1, var2, (String)null);
      if (var3 == null) {
         this.c(var1, var2);
      }

      return var3;
   }

   public String b(String var1, String var2, String var3) {
      String var4 = this.a(var1, var2, true, "string");
      if (var4 == null) {
         return var3;
      } else if (var4.contains("%{") && var4.contains("}")) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Doesn't support dynamic %{} sections");
      } else {
         return var4;
      }
   }

   public String c(String var1, String var2, String var3) {
      String var4 = this.a(var1, var2, true, "string");
      return var4 == null ? var3 : var4;
   }

   public String f(String var1, String var2) {
      String var3 = this.c(var1, var2, (String)null);
      if (var3 == null) {
         this.c(var1, var2);
      }

      return var3;
   }

   public static String b(String var0) {
      return var0 == null ? null : com.corrodinggames.rts.gameFramework.f.a(var0, "\\n", "\n");
   }

   public com.corrodinggames.rts.game.units.custom.aj a(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, String var4) {
      bb var5 = this.a(var2, var3, var4, true);
      if (var5 == null) {
         return null;
      }

      try {
         return new com.corrodinggames.rts.game.units.custom.aj(var1, var5);
      } catch (RuntimeException var7) {
         var7.printStackTrace();
         throw new bo("[" + var2 + "]" + var3 + ": " + var7.getMessage());
      }
   }

   public bb a(String var1, String var2, String var3, boolean var4) {
      String var5;
      if (var4) {
         var5 = this.c(var1, var2, (String)null);
      } else {
         var5 = this.b(var1, var2, (String)null);
      }

      if (var5 == null) {
         if (var3 == null) {
            return null;
         }

         var5 = var3;
      }

      var5 = b(var5);
      bb var6 = new bb();
      if (var5 != null && var5.startsWith("i:")) {
         var6.e = var5.substring("i:".length());
         var6.e = var6.e.trim();
         com.corrodinggames.rts.gameFramework.h.a.a(var6.e);
         return var6;
      }

      ArrayList var7 = new ArrayList();
      bc var8 = new bc();
      var8.a = null;
      var8.b = var5;
      var7.add(var8);
      String var9 = var2 + "_";

      for (String var12 : this.k(var1, var9)) {
         String var13 = var12.substring(var9.length());
         var13 = var13.toLowerCase(Locale.ROOT);
         String var14;
         if (var4) {
            var14 = this.f(var1, var12);
         } else {
            var14 = this.e(var1, var12);
         }

         var14 = b(var14);
         bc var15 = new bc();
         var15.a = var13;
         var15.b = var14;
         var7.add(var15);
      }

      var6.b = var7.toArray(new bc[0]);
      var6.b();
      return var6;
   }

   public LogicBoolean a(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3) {
      String var4 = this.e(var2, var3);

      try {
         return LogicBoolean.create(var1, var4, null);
      } catch (RuntimeException var6) {
         throw new RuntimeException("[" + var2 + "]" + var3 + ": " + var6.getMessage(), var6);
      }
   }

   public LogicBoolean a(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4) {
      String var5 = this.b(var2, var3, (String)null);

      try {
         return LogicBoolean.create(var1, var5, var4);
      } catch (RuntimeException var7) {
         throw new RuntimeException("[" + var2 + "]" + var3 + ": " + var7.getMessage(), var7);
      }
   }

   public LogicBoolean b(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4) {
      return this.a(var1, var2, var3, var4, LogicBoolean$ReturnType.unit);
   }

   public LogicBoolean c(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4) {
      return this.a(var1, var2, var3, var4, LogicBoolean$ReturnType.number);
   }

   public LogicBoolean a(com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4, LogicBoolean$ReturnType var5) {
      String var6 = this.b(var2, var3, (String)null);
      return a(var6, var1, var2, var3, var4, var5);
   }

   public static LogicBoolean a(String var0, com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4) {
      return a(var0, var1, var2, var3, var4, LogicBoolean$ReturnType.unit);
   }

   public static LogicBoolean a(
      String var0, com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, LogicBoolean var4, LogicBoolean$ReturnType var5
   ) {
      try {
         if (var0 == null) {
            return var4;
         }

         if (var5 == LogicBoolean$ReturnType.number && com.corrodinggames.rts.gameFramework.f.r(var0)) {
            return LogicBoolean$StaticValueBoolean.getStaticNumber(var0);
         }

         if (var0.toLowerCase(Locale.ROOT).startsWith("unitref ")) {
            var0 = var0.substring("unitref ".length()).trim();
         }

         LogicBoolean var6 = LogicBooleanLoader.parseBooleanBlock(var1, var0, false);
         if (var6 == null) {
            return null;
         } else {
            LogicBoolean$ReturnType var7 = var6.getReturnType();
            if (var7 != var5) {
               throw new RuntimeException("[" + var2 + "]" + var3 + ": Type mismatch. Expected type:" + var5 + " got:" + var7);
            } else {
               return var6;
            }
         }
      } catch (RuntimeException var8) {
         throw new RuntimeException("[" + var2 + "]" + var3 + ": " + var8.getMessage(), var8);
      }
   }

   public com.corrodinggames.rts.game.units.custom.g a(String var1, String var2, com.corrodinggames.rts.game.units.custom.g var3) {
      String var4 = this.b(var1, var2, (String)null);
      if (var4 == null) {
         return var3;
      } else if (var4.trim().equals("")) {
         return var3;
      } else if (var4.contains(",")) {
         throw new bo("[" + var1 + "]" + var2 + ": Expected single tag, got:" + var4);
      } else {
         return com.corrodinggames.rts.game.units.custom.g.c(var4);
      }
   }

   public com.corrodinggames.rts.game.units.custom.h a(
      com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, com.corrodinggames.rts.game.units.custom.h var4
   ) {
      String var5 = this.b(var2, var3, (String)null);
      return com.corrodinggames.rts.game.units.custom.g.a(var5, var4);
   }

   public com.corrodinggames.rts.game.units.custom.u a(
      com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, com.corrodinggames.rts.game.units.custom.u var4
   ) {
      String var5 = this.b(var2, var3, (String)null);
      return var5 == null ? var4 : var1.c(var5, var3, var2);
   }

   public com.corrodinggames.rts.game.units.custom.e.a a(
      com.corrodinggames.rts.game.units.custom.l var1, String var2, String var3, com.corrodinggames.rts.game.units.custom.e.a var4, boolean var5
   ) {
      String var6 = this.b(var2, var3, (String)null);
      if (var6 == null) {
         return var4;
      }

      if (var5) {
         com.corrodinggames.rts.game.units.custom.e.a var7 = com.corrodinggames.rts.game.units.custom.e.a.a(var6);
         if (var7 != null) {
            return var7;
         }
      }

      com.corrodinggames.rts.game.units.custom.e.a var8 = var1.k(var6);
      if (var8 == null) {
         throw new BooleanParseException("[" + var2 + "]" + var3 + ": Could not find custom resource type of:" + var6);
      } else {
         return var8;
      }
   }

   public Integer a(String var1, String var2, Integer var3) {
      String var4 = this.b(var1, var2, (String)null);
      if (var4 == null) {
         return var3;
      }

      if (var4.equals("")) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Unknown color: ''");
      }

      try {
         return Color.a(var4);
      } catch (IllegalArgumentException var6) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Unknown color:" + var4);
      }
   }

   public int g(String var1, String var2) {
      String var3 = this.a(var1, var2, false, "int");

      try {
         return Integer.parseInt(var3);
      } catch (NumberFormatException var5) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Not a static integer: " + var3);
      }
   }

   public Short a(String var1, String var2, Short var3) {
      String var4 = this.a(var1, var2, true, "short");
      if (var4 == null) {
         return var3;
      }

      try {
         return Short.parseShort(var4);
      } catch (NumberFormatException var6) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Not a static integer: " + var4);
      }
   }

   public Integer b(String var1, String var2, Integer var3) {
      String var4 = this.a(var1, var2, true, "int");
      if (var4 == null) {
         return var3;
      }

      try {
         return Integer.parseInt(var4);
      } catch (NumberFormatException var6) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Not a static integer: " + var4);
      }
   }

   public Float a(String var1, String var2, Float var3) {
      String var4 = this.a(var1, var2, true, "float");
      if (var4 == null) {
         return var3;
      }

      try {
         return Float.parseFloat(var4);
      } catch (NumberFormatException var6) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Not a static float: " + var4);
      }
   }

   public PointF a(String var1, String var2, PointF var3) {
      String var4 = this.a(var1, var2, true, "point");
      if (var4 == null) {
         return var3;
      }

      if (var4.equalsIgnoreCase("NONE")) {
         return null;
      }

      try {
         String[] var5 = var4.split(",");
         if (var5.length != 2) {
            throw new NumberFormatException("Got:" + var5.length + " elements expected 2");
         }

         PointF var6 = new PointF();
         var6.a = Float.parseFloat(var5[0]);
         var6.b = Float.parseFloat(var5[1]);
         return var6;
      } catch (NumberFormatException var7) {
         throw new RuntimeException("Failed to read point:" + var4 + " in key:" + var2 + " section:" + var1 + " expected format: x,y");
      }
   }

   public ai a(String var1, String var2, ai var3) {
      String var4 = this.a(var1, var2, true, "point3d");
      if (var4 == null) {
         return var3;
      }

      if (var4.equalsIgnoreCase("NONE")) {
         return null;
      }

      try {
         String[] var5 = var4.split(",");
         if (var5.length != 2 && var5.length != 3) {
            throw new NumberFormatException("Got:" + var5.length + " elements expected 2 or 3");
         }

         ai var6 = new ai();
         var6.a = Float.parseFloat(var5[0]);
         var6.b = Float.parseFloat(var5[1]);
         if (var5.length > 2) {
            var6.c = Float.parseFloat(var5[2]);
         }

         return var6;
      } catch (NumberFormatException var7) {
         throw new RuntimeException("Failed to read point:" + var4 + " in key:" + var2 + " section:" + var1 + " expected format: x,y,[height]");
      }
   }

   public Float h(String var1, String var2) {
      Float var3 = this.b(var1, var2, (Float)null);
      if (var3 == null) {
         throw new RuntimeException("Could not find key:" + var2 + " in section:" + var1);
      } else {
         return var3;
      }
   }

   public Float b(String var1, String var2, Float var3) {
      return this.a(var1, var2, var3, false);
   }

   public Float c(String var1, String var2, Float var3) {
      Float var4 = this.a(var1, var2, (Float)null, false);
      return var4 == null ? var3 : var4 * 16.666666F;
   }

   public Float a(String var1, String var2, Float var3, boolean var4) {
      String var5 = this.a(var1, var2, true, "time");
      if (var5 == null) {
         return var3;
      }

      try {
         return a(var5, var4, var1, var2);
      } catch (NumberFormatException var7) {
         throw new RuntimeException(
            "Failed to read time:" + var5 + " in key:" + var2 + " section:" + var1 + " expected a float with optional 's' or 'ms' postfix"
         );
      }
   }

   public Float d(String var1, String var2, Float var3) {
      return this.a(var1, var2, var3, true);
   }

   public static float a(String var0, boolean var1, String var2, String var3) {
      float var4 = 1.0F;
      boolean var5 = false;
      if (var0.endsWith("s")) {
         var0 = var0.substring(0, var0.length() - 1);
         var4 = 60.0F;
         var5 = true;
      } else {
         var4 = 1.0F;
      }

      float var6;
      try {
         var6 = Float.parseFloat(var0) * var4;
      } catch (NumberFormatException var8) {
         throw new RuntimeException("[" + var2 + "]" + var3 + ": Failed to read time:" + var0 + " expected a float with optional 's' postfix");
      }

      if (var1) {
         return var5 ? 1.0F / var6 : var6;
      } else {
         return var6;
      }
   }

   public float i(String var1, String var2) {
      String var3 = this.a(var1, var2, false, "float");

      try {
         return Float.parseFloat(var3);
      } catch (NumberFormatException var5) {
         throw new RuntimeException("Failed to read float:" + var3 + " in key:" + var2 + " section:" + var1);
      }
   }

   public double j(String var1, String var2) {
      String var3 = this.a(var1, var2, false, "double");

      try {
         return Double.parseDouble(var3);
      } catch (NumberFormatException var5) {
         throw new RuntimeException("Failed to read float:" + var3 + " in key:" + var2 + " section:" + var1);
      }
   }

   public double a(String var1, String var2, double var3) {
      String var5 = this.a(var1, var2, true, "double");
      if (var5 == null) {
         return var3;
      }

      try {
         return Double.parseDouble(var5);
      } catch (NumberFormatException var7) {
         throw new RuntimeException("Failed to read float:" + var5 + " in key:" + var2 + " section:" + var1);
      }
   }

   public long a(String var1, String var2, long var3) {
      String var5 = this.a(var1, var2, true, "long");
      if (var5 == null) {
         return var3;
      }

      try {
         return Long.parseLong(var5);
      } catch (NumberFormatException var7) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": Failed to read long:" + var5 + " in key:" + var2 + " section:" + var1);
      }
   }

   public void d(String var1, String var2, String var3) {
      if (this.k) {
         throw new RuntimeException("locked changes");
      }

      LinkedHashMap var4 = (LinkedHashMap)this.j.get(var1);
      if (var4 == null) {
         var4 = new LinkedHashMap();
         this.j.put(var1, var4);
      }

      if (var4.get(var2) == null) {
         var4.put(var2, var3);
      }
   }

   public void e(String var1, String var2, String var3) {
      if (this.k) {
         throw new RuntimeException("locked changes");
      }

      LinkedHashMap var4 = (LinkedHashMap)this.j.get(var1);
      if (var4 == null) {
         var4 = new LinkedHashMap();
         this.j.put(var1, var4);
      }

      var4.put(var2, var3);
   }

   public void a(ab var1) {
      if (this.k) {
         throw new RuntimeException("locked changes");
      }

      for (String var3 : var1.j.keySet()) {
         LinkedHashMap var4 = (LinkedHashMap)var1.j.get(var3);
         if (!this.a(var3, "@copyFrom_skipThisSection", Boolean.valueOf(false))) {
            LinkedHashMap var5 = (LinkedHashMap)this.j.get(var3);
            if (var5 == null) {
               var5 = new LinkedHashMap();
               this.j.put(var3, var5);
            }

            for (String var7 : var4.keySet()) {
               if (var5.get(var7) == null) {
                  var5.put(var7, var4.get(var7));
               }
            }
         }
      }
   }

   public Rect a(String var1, String var2, Rect var3) {
      String var4 = this.b(var1, var2, (String)null);
      if (var4 == null) {
         return var3;
      }

      String[] var5 = var4.split(",");
      if (var5.length != 4) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": getRect: expected 4 ints, not:" + var5.length);
      }

      try {
         return new Rect(Integer.valueOf(var5[0].trim()), Integer.valueOf(var5[1].trim()), Integer.valueOf(var5[2].trim()), Integer.valueOf(var5[3].trim()));
      } catch (NumberFormatException var7) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": getRect expected ints got: " + var4);
      }
   }

   public Enum a(String var1, String var2, Enum var3, Class var4) {
      String var5 = this.b(var1, var2, (String)null);

      try {
         return a(var5, var3, var4);
      } catch (bo var7) {
         throw new RuntimeException("[" + var1 + "]" + var2 + ": " + var7.getMessage(), var7);
      }
   }

   public static Enum a(String var0, Enum var1, Class var2) {
      if (var0 == null) {
         return var1;
      }

      var0 = var0.trim();

      for (Object var6 : var2.getEnumConstants()) {
         Enum var7 = (Enum)var6;
         if (var7.name().equalsIgnoreCase(var0)) {
            return var7;
         }
      }

      throw a(var0, var2);
   }

   private static RuntimeException a(String var0, Class var1) {
      String var2 = "";

      for (Object var6 : var1.getEnumConstants()) {
         Enum var7 = (Enum)var6;
         if (!var2.equals("")) {
            var2 = var2 + ",";
         }

         var2 = var2 + var7.name();
      }

      throw new bo("Unknown value: " + var0 + " (Expected: " + com.corrodinggames.rts.gameFramework.f.b(var2, 100) + ")");
   }

   public m c(String var1) {
      m var2 = new m();

      for (String var4 : this.j.keySet()) {
         Map var5 = (Map)this.j.get(var4);
         if (var5.get(var1) != null) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public m d(String var1) {
      m var2 = new m();

      for (String var4 : this.j.keySet()) {
         Map var5 = (Map)this.j.get(var4);

         for (String var7 : var5.keySet()) {
            if (var7.startsWith(var1) && !"IGNORE".equals(var5.get(var7))) {
               var2.add(var4);
               break;
            }
         }
      }

      return var2;
   }

   public LinkedHashMap d() {
      return this.j;
   }

   public m k(String var1, String var2) {
      m var3 = new m();
      Map var4 = (Map)this.j.get(var1);
      if (var4 != null) {
         for (String var6 : var4.keySet()) {
            if (var6.startsWith(var2) && !"IGNORE".equals(var4.get(var6))) {
               var3.add(var6);
            }
         }
      }

      return var3;
   }

   public m f(String var1, String var2, String var3) {
      m var4 = new m();
      Map var5 = (Map)this.j.get(var1);
      if (var5 != null) {
         for (String var7 : var5.keySet()) {
            if (var7.startsWith(var2) || var7.startsWith(var3)) {
               var4.add(var7);
            }
         }
      }

      return var4;
   }

   public boolean l(String var1, String var2) {
      Map var3 = (Map)this.j.get(var1);
      if (var3 != null) {
         for (String var5 : var3.keySet()) {
            if (var5.startsWith(var2)) {
               return true;
            }
         }
      }

      return false;
   }

   public m e(String var1) {
      m var2 = new m();

      for (String var5 : this.j.keySet()) {
         if (var5.startsWith(var1) && this.g(var5)) {
            var2.add(var5);
         }
      }

      return var2;
   }

   public m m(String var1, String var2) {
      m var3 = new m();

      for (String var6 : this.j.keySet()) {
         if ((var6.startsWith(var1) || var6.startsWith(var2)) && this.g(var6)) {
            var3.add(var6);
         }
      }

      return var3;
   }

   public boolean f(String var1) {
      return this.j.get(var1) != null;
   }

   public boolean g(String var1) {
      Map var2 = (Map)this.j.get(var1);
      if (var2 == null) {
         return false;
      }

      for (String var4 : var2.keySet()) {
         if (var4 != null && !var4.startsWith("@")) {
            return true;
         }
      }

      return false;
   }

   public boolean n(String var1, String var2) {
      String var3 = this.a(var1, var2, true);
      return var3 != null;
   }

   public static boolean g(String var0, String var1, String var2) {
      if (var2.equalsIgnoreCase("true")) {
         return true;
      } else if (var2.equalsIgnoreCase("false")) {
         return false;
      } else {
         throw new RuntimeException("[" + var0 + "]" + var1 + ": Unexpected boolean value:'" + var2 + "'");
      }
   }

   public static float h(String var0, String var1, String var2) {
      try {
         return Float.parseFloat(var2);
      } catch (NumberFormatException var4) {
         throw new RuntimeException("[" + var0 + "]" + var1 + ": Failed to read float:" + var2);
      }
   }

   public static int i(String var0, String var1, String var2) {
      try {
         return Integer.parseInt(var2);
      } catch (NumberFormatException var4) {
         throw new RuntimeException("[" + var0 + "]" + var1 + ": Failed to read int:" + var2);
      }
   }

   public static com.corrodinggames.rts.game.units.custom.g j(String var0, String var1, String var2) {
      var2 = var2.trim();
      if (var2.contains(",")) {
         throw new bo("[" + var0 + "]" + var1 + ": Unexpected single tag, got:'" + var2 + "'");
      } else if (var2.contains("\"")) {
         throw new bo("[" + var0 + "]" + var1 + ": tag cannot contain quote, got:'" + var2 + "'");
      } else if (var2.contains("'")) {
         throw new bo("[" + var0 + "]" + var1 + ": tag cannot contain quote, got:'" + var2 + "'");
      } else if (var2.contains(" ")) {
         throw new bo("[" + var0 + "]" + var1 + ": tag cannot contain space, got:'" + var2 + "'");
      } else {
         return com.corrodinggames.rts.game.units.custom.g.c(var2);
      }
   }
}

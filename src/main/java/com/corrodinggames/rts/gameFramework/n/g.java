package com.corrodinggames.rts.gameFramework.n;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.ar;
import com.corrodinggames.rts.game.units.as;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class g {
   public ArrayList a;
   public boolean b;
   public boolean c;
   public float d;
   public int e;
   public String f;
   public boolean g;
   public boolean h;

   public g(f var1) {
      this.i = var1;
      this.a = new ArrayList();
   }

   public boolean a(String var1) {
      var1 = var1.trim();
      com.corrodinggames.rts.gameFramework.l.e("Got:" + var1);
      if (var1.length() == 0) {
         return false;
      }

      com.corrodinggames.rts.gameFramework.l.e("..");
      String var2 = null;
      String var3 = null;
      String var4 = null;
      String var5 = null;
      if (var1.startsWith("+")) {
         Pattern var6 = Pattern.compile("\\+([^ ]*)([^\\[-]*)(\\[(.*?)\\])? *(-.*)?");
         Matcher var7 = var6.matcher(var1);
         if (!var7.matches()) {
            throw new com.corrodinggames.rts.game.b.f("Unknown wave line in map: " + var1);
         }

         var2 = var7.group(1);
         var3 = var7.group(2);
         var4 = var7.group(4);
         var5 = var7.group(5);
         com.corrodinggames.rts.gameFramework.l.e("Got o:" + var4 + " d:" + var2 + " dn:" + var3 + " units:" + var5);
      } else {
         if (!var1.startsWith("!")) {
            throw new com.corrodinggames.rts.game.b.f("Unknown wave format: " + var1);
         }

         Pattern var24 = Pattern.compile("\\!(.*)");
         Matcher var28 = var24.matcher(var1);
         if (!var28.matches()) {
            throw new com.corrodinggames.rts.game.b.f("Unknown wave line in map: " + var1);
         }

         var4 = var28.group(1);
      }

      if (var2 != null) {
         var2 = var2.trim();
         String[] var25 = var2.split(":");
         String var29 = "0";
         String var8 = "0";
         if (var25.length == 1) {
            var29 = var25[0];
         } else {
            if (var25.length != 2) {
               throw new com.corrodinggames.rts.game.b.f("Unknown time format in wave: " + var1);
            }

            var8 = var25[0];
            var29 = var25[1];
         }

         try {
            this.d = Integer.parseInt(var29) + Integer.parseInt(var8) * 60;
         } catch (NumberFormatException var18) {
            throw new com.corrodinggames.rts.game.b.f("Failed to parse time on: " + var1, var18);
         }
      }

      if (var3 != null) {
         var3 = var3.trim();
         this.f = var3;
         this.h = true;
      }

      if (var4 != null) {
         String[] var26 = var4.split(",");

         for (String var10 : var26) {
            String[] var11 = var10.split(":");
            String var12 = var11[0].trim();
            Object var13 = null;
            if (var11.length > 1) {
               var13 = var11[1].trim();
            }

            if ("lockSpawn".equalsIgnoreCase(var12)) {
               this.b = true;
            } else if ("unlockSpawn".equalsIgnoreCase(var12)) {
               this.c = true;
            } else if ("noTimer".equalsIgnoreCase(var12)) {
               this.g = true;
            } else if (!"paused".equalsIgnoreCase(var12) && !"win".equalsIgnoreCase(var12) && !"".equalsIgnoreCase(var12)) {
               throw new com.corrodinggames.rts.game.b.f("Unknown wave option '" + var12 + "' in: " + var1);
            }
         }
      }

      if (var5 != null) {
         var5 = var5.trim();
         if (var5.startsWith("-")) {
            var5 = var5.substring(1);
         }

         String[] var27 = var5.split(",");

         for (String var36 : var27) {
            var36 = var36.trim();
            if (!var36.contains(" ")) {
               throw new com.corrodinggames.rts.game.b.f("Unknown wave format '" + var36 + "' in: " + var1);
            }

            int var38 = var36.indexOf(" ");
            String var39 = var36.substring(0, var38).trim();
            String var41 = var36.substring(var38 + 1).trim();

            int var15;
            try {
               var15 = Integer.parseInt(var39);
            } catch (NumberFormatException var17) {
               throw new com.corrodinggames.rts.game.b.f("Expected starting number in wave format '" + var36 + "' in: " + var1);
            }

            as var14 = ar.a(var41);
            if (var14 == null) {
               throw new com.corrodinggames.rts.game.b.f("Could not find unit '" + var41 + "' in: " + var1);
            }

            i var16 = new i(this.i);
            var16.b(var14, var15);
            this.a.add(var16);
         }
      }

      return true;
   }

   public void a() {
      com.corrodinggames.rts.gameFramework.l.e("Activating wave");
      if (!this.i.R) {
         this.i.e();
      }

      PointF var1 = this.i.P;

      for (i var3 : this.a) {
         var3.a(var1.a, var1.b);
      }

      if (!this.i.Q) {
         this.i.e();
      }

      if (this.b) {
         this.i.Q = true;
      }

      if (this.c) {
         this.i.Q = false;
      }
   }
}

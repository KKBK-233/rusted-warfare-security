package com.corrodinggames.rts.a.a;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.ao;
import com.corrodinggames.rts.game.units.aq;
import com.corrodinggames.rts.gameFramework.br;
import java.util.Random;

public class f extends l {
   int a = 1;
   int b;
   final Rect c = new Rect();
   final PointF d = new PointF();
   static final Point e = new Point();

   public void a() {
      com.corrodinggames.rts.gameFramework.l.e("Misc Performance test");
      int var1 = 5;
      int var2 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== applyDigitGroupingStyle tests (runs:" + var1 + ")");
      Long var3 = br.a();

      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < 100; var5++) {
            if (!com.corrodinggames.rts.game.units.custom.e.a.a(var5 + "9870000001.67", com.corrodinggames.rts.game.units.custom.e.b.c).equals("")) {
               var2++;
            }
         }
      }

      Long var33 = br.a();
      double var52 = br.a(var3, var33);
      this.a += var2;
      com.corrodinggames.rts.gameFramework.l.e("Took: " + var52);
      var1 = (byte)5;
      var2 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== applyDigitGroupingStyle_systemLibraryVersion tests (runs:" + var1 + ")");
      var3 = br.a();

      for (int var34 = 0; var34 < var1; var34++) {
         for (int var53 = 0; var53 < 100; var53++) {
            if (!com.corrodinggames.rts.game.units.custom.e.a.a(var53 + 9870000001L, com.corrodinggames.rts.game.units.custom.e.b.c).equals("")) {
               var2++;
            }
         }
      }

      var33 = br.a();
      var52 = br.a(var3, var33);
      this.a += var2;
      com.corrodinggames.rts.gameFramework.l.e("Took: " + var52);
      var1 = (byte)3;
      var2 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== isLineClear tests (runs:" + var1 + ")");
      var3 = br.a();

      for (int var36 = 0; var36 < var1; var36++) {
         for (int var55 = 0; var55 < 100; var55++) {
            int var6 = 1000 - var55;
            byte var7 = 50;
            byte var8 = 50;
            byte var9 = 1;
            short var10 = 1000;
            byte var11 = 1;
            if (aq.b(ao.b, var55, var6, var7, var8, var10, var11, var9)) {
               var2++;
            }
         }
      }

      var33 = br.a();
      var52 = br.a(var3, var33);
      this.a += var2;
      com.corrodinggames.rts.gameFramework.l.e("Took: " + var52);
      var1 = (byte)3;
      byte var24 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== maths tests == (runs:" + var1 + ")");
      var3 = br.a();
      byte var38 = 0;

      for (int var57 = 0; var57 < var1; var57++) {
         for (int var72 = 0; var72 < 1000; var72++) {
            Point var88 = e;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            var88.a += var72;
            this.b++;
            var24 += var38;
         }
      }

      Long var58 = br.a();
      double var73 = br.a(var3, var58);
      this.a += var24;
      com.corrodinggames.rts.gameFramework.l.e("Took: " + var73);
      var1 = (byte)14;
      var24 = 5;
      byte var30 = 0;
      com.corrodinggames.rts.gameFramework.utility.m var39 = new com.corrodinggames.rts.gameFramework.utility.m();
      int var59 = 0;

      for (int var74 = 0; var74 < 20000; var74++) {
         com.corrodinggames.rts.game.units.custom.i var89 = new com.corrodinggames.rts.game.units.custom.i();
         if (var74 % 10 != 0) {
            var89.a(com.corrodinggames.rts.game.units.custom.g.c("test"));
            var89.a(com.corrodinggames.rts.game.units.custom.g.c("test1"));
         }

         if (var74 % 2 == 0) {
            var89.a(com.corrodinggames.rts.game.units.custom.g.c("test2"));
            var59++;
         }

         if (var74 % 3 == 0) {
            var89.a(com.corrodinggames.rts.game.units.custom.g.c("test3"));
         }

         if (var74 % 4 == 0) {
            var89.a(com.corrodinggames.rts.game.units.custom.g.c("test4"));
         }

         if (var74 % 5 == 0) {
            var39.add(null);
         }

         var39.add(var89.a());
      }

      com.corrodinggames.rts.game.units.custom.h var75 = com.corrodinggames.rts.game.units.custom.g.a("test2");
      com.corrodinggames.rts.gameFramework.l.e("=== CustomTagList tests == (runs:" + var24 + ")");

      for (int var90 = 0; var90 < var1; var90++) {
         Long var103 = br.a();

         for (int var116 = 0; var116 < var24; var116++) {
            int var130 = 0;

            for (com.corrodinggames.rts.game.units.custom.h var12 : var39) {
               if (com.corrodinggames.rts.game.units.custom.g.a(var75, var12)) {
                  var130++;
               }
            }

            n.a(var59, var130);
         }

         com.corrodinggames.rts.gameFramework.l.e("test2Expected:" + var59);
         Long var117 = br.a();
         double var131 = br.a(var103, var117);
         this.a += var30;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var131);
      }

      var1 = 5000000;
      float var26 = 0.5F;

      for (int var31 = 0; var31 < 2; var31++) {
         byte var40 = 5;
         byte var60 = 5;
         byte var76 = 0;
         com.corrodinggames.rts.gameFramework.l.e("=== [Write]/comparison tests == (runs:" + var60 + ")");

         for (int var91 = 0; var91 < var40; var91++) {
            Random var104 = new Random();
            h[] var118 = new h[var1];

            for (int var132 = 0; var132 < var118.length; var132++) {
               var118[var132] = new h();
               var118[var132].d = var104.nextFloat() < var26;
            }

            Long var133 = br.a();

            for (int var147 = 0; var147 < var60; var147++) {
               for (int var169 = 0; var169 < var118.length; var169++) {
                  h var13 = var118[var169];
                  var13.d = false;
               }
            }

            Long var148 = br.a();
            double var170 = br.a(var133, var148);
            this.a += var76;
            com.corrodinggames.rts.gameFramework.l.e("Took: " + var170);
         }

         byte var41 = 5;
         byte var61 = 5;
         byte var77 = 0;
         com.corrodinggames.rts.gameFramework.l.e("=== Write/[comparison] tests == (runs:" + var61 + ")");

         for (int var92 = 0; var92 < var41; var92++) {
            Random var105 = new Random();
            h[] var119 = new h[var1];

            for (int var134 = 0; var134 < var119.length; var134++) {
               var119[var134] = new h();
               var119[var134].d = var105.nextFloat() < var26;
            }

            Long var135 = br.a();

            for (int var149 = 0; var149 < var61; var149++) {
               for (int var171 = 0; var171 < var119.length; var171++) {
                  h var195 = var119[var171];
                  if (var195.d) {
                     var195.d = false;
                  }
               }
            }

            Long var150 = br.a();
            double var172 = br.a(var135, var150);
            this.a += var77;
            com.corrodinggames.rts.gameFramework.l.e("Took: " + var172);
         }
      }

      float var32 = 0.3F;
      byte var42 = 7;
      byte var62 = 5;
      int var78 = 0;
      short var93 = 1000;
      com.corrodinggames.rts.gameFramework.l.e("=== [Virtual method]/if tests == (runs:" + var62 + ")");

      for (int var106 = 0; var106 < var42; var106++) {
         Random var120 = new Random();
         i[] var136 = new i[var93];

         for (int var151 = 0; var151 < var136.length; var151++) {
            boolean var173 = var120.nextFloat() < var32;
            if (var173) {
               j var196 = new j(this);
               var196.c = var120.nextInt(1000);
               var136[var151] = var196;
            } else {
               var136[var151] = new i(this);
               var136[var151].a = var120.nextInt(1000);
            }
         }

         Long var152 = br.a();

         for (int var174 = 0; var174 < var62; var174++) {
            for (int var197 = 0; var197 < var136.length; var197++) {
               if (var136[var197].a() == 0) {
                  var78++;
               }
            }
         }

         Long var175 = br.a();
         double var198 = br.a(var152, var175);
         this.a += var78;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var198);
      }

      byte var43 = 7;
      byte var63 = 5;
      int var79 = 0;
      var93 = 1000;
      com.corrodinggames.rts.gameFramework.l.e("=== Virtual method/[if tests] == (runs:" + var63 + ")");

      for (int var107 = 0; var107 < var43; var107++) {
         Random var121 = new Random();
         g[] var137 = new g[var93];

         for (int var153 = 0; var153 < var137.length; var153++) {
            boolean var176 = var121.nextFloat() < var32;
            g var199 = new g(this);
            var199.b = var121.nextInt(1000);
            var199.a = var121.nextInt(1000);
            var199.c = var176;
            var137[var153] = var199;
         }

         Long var154 = br.a();

         for (int var177 = 0; var177 < var63; var177++) {
            for (int var200 = 0; var200 < var137.length; var200++) {
               if (var137[var200].a() == 0) {
                  var79++;
               }
            }
         }

         Long var178 = br.a();
         double var201 = br.a(var154, var178);
         this.a += var79;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var201);
      }

      byte var44 = 14;
      byte var64 = 10;
      int var80 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== comparison tests 1 == (runs:" + var64 + ")");

      for (int var95 = 0; var95 < var44; var95++) {
         Random var108 = new Random();
         short var122 = 600;
         short var138 = 600;
         float[] var155 = new float[var122 * var122];

         for (int var179 = 0; var179 < var122; var179++) {
            for (int var202 = 0; var202 < var138; var202++) {
               var155[var179 * var138 + var202] = var108.nextFloat();
            }
         }

         Long var180 = br.a();

         for (int var203 = 0; var203 < var64; var203++) {
            for (int var14 = 0; var14 < var122; var14++) {
               for (int var15 = 0; var15 < var138; var15++) {
                  int var16 = var14 * var138 + var15;
                  var80 = (int)(var80 + var155[var16]);
               }
            }
         }

         Long var204 = br.a();
         double var220 = br.a(var180, var204);
         this.a += var80;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var220);
      }

      byte var45 = 14;
      byte var65 = 10;
      int var81 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== comparison tests 2 == (runs:" + var65 + ")");

      for (int var96 = 0; var96 < var45; var96++) {
         Random var109 = new Random();
         short var123 = 600;
         short var139 = 600;
         float[][] var156 = new float[var123][var123];

         for (int var181 = 0; var181 < var123; var181++) {
            for (int var205 = 0; var205 < var139; var205++) {
               var156[var181][var205] = var109.nextFloat();
            }
         }

         Long var182 = br.a();

         for (int var206 = 0; var206 < var65; var206++) {
            for (int var221 = 0; var221 < var123; var221++) {
               for (int var223 = 0; var223 < var139; var223++) {
                  var81 = (int)(var81 + var156[var221][var223]);
               }
            }
         }

         Long var207 = br.a();
         double var222 = br.a(var182, var207);
         this.a += var81;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var222);
      }

      byte var46 = 5;
      byte var66 = 5;
      int var82 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== [divide]/multiply float tests == (runs:" + var66 + ")");

      for (int var97 = 0; var97 < var46; var97++) {
         Random var110 = new Random();
         float[] var124 = new float[var1];
         float[] var140 = new float[var1];

         for (int var157 = 0; var157 < var124.length; var157++) {
            var124[var157] = var110.nextFloat();
            var140[var157] = var110.nextFloat();
         }

         Long var158 = br.a();

         for (int var183 = 0; var183 < var66; var183++) {
            for (int var208 = 0; var208 < var124.length; var208++) {
               if (var124[var208] / var140[var208] == 0.0F) {
                  var82++;
               }
            }
         }

         Long var184 = br.a();
         double var209 = br.a(var158, var184);
         this.a += var82;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var209);
      }

      byte var47 = 5;
      byte var67 = 5;
      int var83 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== divide/[multiply] float tests == (runs:" + var67 + ")");

      for (int var98 = 0; var98 < var47; var98++) {
         Random var111 = new Random();
         float[] var125 = new float[var1];
         float[] var141 = new float[var1];

         for (int var159 = 0; var159 < var125.length; var159++) {
            var125[var159] = var111.nextFloat();
            var141[var159] = var111.nextFloat();
         }

         Long var160 = br.a();

         for (int var185 = 0; var185 < var67; var185++) {
            for (int var210 = 0; var210 < var125.length; var210++) {
               if (var125[var210] * var141[var210] == 0.0F) {
                  var83++;
               }
            }
         }

         Long var186 = br.a();
         double var211 = br.a(var160, var186);
         this.a += var83;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var211);
      }

      byte var48 = 5;
      byte var68 = 5;
      int var84 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== [divide]/multiply int tests == (runs:" + var68 + ")");

      for (int var99 = 0; var99 < var48; var99++) {
         Random var112 = new Random();
         int[] var126 = new int[var1];
         int[] var142 = new int[var1];

         for (int var161 = 0; var161 < var126.length; var161++) {
            var126[var161] = var112.nextInt();
            var142[var161] = var112.nextInt();
         }

         Long var162 = br.a();

         for (int var187 = 0; var187 < var68; var187++) {
            for (int var212 = 0; var212 < var126.length; var212++) {
               if (var126[var212] / var142[var212] == 0) {
                  var84++;
               }
            }
         }

         Long var188 = br.a();
         double var213 = br.a(var162, var188);
         this.a += var84;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var213);
      }

      byte var49 = 5;
      byte var69 = 5;
      int var85 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== [float cast and divide]/multiply int tests == (runs:" + var69 + ")");

      for (int var100 = 0; var100 < var49; var100++) {
         Random var113 = new Random();
         int[] var127 = new int[var1];
         int[] var143 = new int[var1];

         for (int var163 = 0; var163 < var127.length; var163++) {
            var127[var163] = var113.nextInt();
            var143[var163] = var113.nextInt();
         }

         Long var164 = br.a();

         for (int var189 = 0; var189 < var69; var189++) {
            for (int var214 = 0; var214 < var127.length; var214++) {
               if ((float)var127[var214] / var143[var214] == 0.0F) {
                  var85++;
               }
            }
         }

         Long var190 = br.a();
         double var215 = br.a(var164, var190);
         this.a += var85;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var215);
      }

      byte var50 = 5;
      byte var70 = 5;
      int var86 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== [mixed float and divide]/multiply int tests == (runs:" + var70 + ")");

      for (int var101 = 0; var101 < var50; var101++) {
         Random var114 = new Random();
         int[] var128 = new int[var1];
         float[] var144 = new float[var1];

         for (int var165 = 0; var165 < var128.length; var165++) {
            var128[var165] = var114.nextInt();
            var144[var165] = var114.nextFloat();
         }

         Long var166 = br.a();

         for (int var191 = 0; var191 < var70; var191++) {
            for (int var216 = 0; var216 < var128.length; var216++) {
               if (var128[var216] / var144[var216] == 0.0F) {
                  var86++;
               }
            }
         }

         Long var192 = br.a();
         double var217 = br.a(var166, var192);
         this.a += var86;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var217);
      }

      byte var51 = 5;
      byte var71 = 5;
      int var87 = 0;
      com.corrodinggames.rts.gameFramework.l.e("=== divide/[multiply] int tests == (runs:" + var71 + ")");

      for (int var102 = 0; var102 < var51; var102++) {
         Random var115 = new Random();
         int[] var129 = new int[var1];
         int[] var145 = new int[var1];

         for (int var167 = 0; var167 < var129.length; var167++) {
            var129[var167] = var115.nextInt();
            var145[var167] = var115.nextInt();
         }

         Long var168 = br.a();

         for (int var193 = 0; var193 < var71; var193++) {
            for (int var218 = 0; var218 < var129.length; var218++) {
               if (var129[var218] * var145[var218] == 0) {
                  var87++;
               }
            }
         }

         Long var194 = br.a();
         double var219 = br.a(var168, var194);
         this.a += var87;
         com.corrodinggames.rts.gameFramework.l.e("Took: " + var219);
      }
   }
}

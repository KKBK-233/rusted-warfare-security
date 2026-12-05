package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Align;
import android.graphics.Paint$Cap;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.corrodinggames.rts.R$drawable;
import com.corrodinggames.rts.gameFramework.bh;
import com.corrodinggames.rts.gameFramework.bi;
import com.corrodinggames.rts.gameFramework.bj;
import com.corrodinggames.rts.gameFramework.bm;
import com.corrodinggames.rts.gameFramework.bn;
import com.corrodinggames.rts.gameFramework.bo;
import java.util.ArrayList;
import java.util.Iterator;

public class y {
   private ArrayList e;
   private ac f = ac.a;
   private z g = z.a;
   private ArrayList h = new ArrayList();
   private ab[] i = new ab[bj.values().length];
   private ArrayList j = new ArrayList();
   private ab[] k = new ab[bj.values().length];
   private ArrayList l;
   private ab[] m;
   aa a;
   private long n;
   private com.corrodinggames.rts.gameFramework.m.e o;
   private com.corrodinggames.rts.gameFramework.m.e[] p;
   private Rect q;
   private Rect r;
   private ArrayList s = new ArrayList();
   private ArrayList t = new ArrayList();
   private int u = -1;
   private int v = -1;
   private int w = -1;
   Rect b = new Rect();
   Paint c;
   Paint d;

   public static y a() {
      com.corrodinggames.rts.gameFramework.l var0 = com.corrodinggames.rts.gameFramework.l.B();
      ArrayList var1 = var0.bY.d();
      ArrayList var2 = com.corrodinggames.rts.gameFramework.f.e.a();
      return new y(var1, var2);
   }

   private y(ArrayList var1, ArrayList var2) {
      this.e = var2;

      for (bo var4 : var1) {
         com.corrodinggames.rts.game.n var5 = com.corrodinggames.rts.game.n.k(var4.l.b());
         this.h.add(new aa(var4.l, var5.v, var5.K()));
      }

      for (Integer var13 : com.corrodinggames.rts.game.n.f()) {
         ArrayList var6 = new ArrayList();

         for (bo var8 : var1) {
            com.corrodinggames.rts.game.n var9 = com.corrodinggames.rts.game.n.k(var8.l.b());
            if (var9.r == var13) {
               var6.add(var8);
            }
         }

         if (!var6.isEmpty()) {
            bm var16 = new bm(var6);
            this.j.add(new aa(var16.l, "Team " + com.corrodinggames.rts.game.n.a(var13), com.corrodinggames.rts.game.n.i(var13)));
         }
      }

      for (bj var17 : bj.values()) {
         this.i[var17.ordinal()] = new ab(var17, this.h);
         this.k[var17.ordinal()] = new ab(var17, this.j);
      }

      this.l = this.h;
      this.m = this.i;
      this.b();
   }

   public void b() {
      this.f = ac.a;
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.c = new Paint();
      this.c.a(true);
      this.c.a(Paint$Align.a);
      this.c.a(255, 0, 255, 0);
      var1.b(this.c, 16.0F);
      this.d = new Paint();
      this.d.a(true);
      this.d.a(Paint$Align.c);
      this.d.a(255, 0, 255, 0);
      var1.b(this.d, 16.0F);
      this.c();
   }

   private void c() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.p = new com.corrodinggames.rts.gameFramework.m.e[ac.values().length + 2];
      this.p[0] = var1.bO.a(R$drawable.stats_button_info);
      this.p[1] = var1.bO.a(R$drawable.stats_button_income);
      this.p[2] = var1.bO.a(R$drawable.stats_button_armyvalue);
      this.p[3] = var1.bO.a(R$drawable.stats_button_buildingvalue);
      this.p[4] = var1.bO.a(R$drawable.stats_button_totalvalue);
      this.p[5] = var1.bO.a(R$drawable.stats_toggle_relative);
      this.p[6] = var1.bO.a(R$drawable.stats_toggle_teams);
      this.r = new Rect(0, 0, this.p[0].m(), this.p[0].l());
   }

   public void a(Rect var1, Rect var2, float var3, boolean var4, boolean var5) {
      com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
      g var7 = var6.bS;
      boolean var8 = true;
      if (var5) {
         int var9 = ac.values().length;
         int var10 = var6.a(30);
         int var11 = var10 * 2;
         int var12 = var6.a(20);
         int var13 = var2.d - var10 - var12;
         byte var14 = 2;
         int var15 = var9;
         if (var7.c) {
            var15 += var14;
         } else {
            var15--;
         }

         int var16 = var11 * var15 + var12 * (var15 - 1);
         int var17 = (int)(var6.cF / 2.0F - var16 / 2);
         Paint var18 = new Paint();
         Paint var19 = new Paint();
         var19.a(100, 255, 255, 255);

         for (int var20 = 0; var20 < var9; var20++) {
            ac var21 = ac.values()[var20];
            if (var7.c || var21 != ac.a) {
               if (var7.a(var17, var13, var11, var10, com.corrodinggames.rts.gameFramework.f.i.a, false)) {
                  if (this.f != var21) {
                     this.f = var21;
                     this.n = System.currentTimeMillis();
                     this.u = -1;
                     this.v = -1;
                     this.w = -1;
                  }

                  if (this.f != ac.a) {
                     var7.c = true;
                  }
               }

               this.b.a(var17, var13, var17 + var11, var13 + var10);
               var6.bO.a(var6.bS.bn, this.r, this.b, var18);
               Paint var22 = var19;
               if (!var7.c || this.f == var21) {
                  var22 = var18;
               }

               var6.bO.a(this.p[var20], this.r, this.b, var22);
               var17 += var12 + var11;
            }
         }

         var17 += var12;
         if (var7.c) {
            boolean var27 = this.g != z.a;
            if (var7.a(var17, var13, var11, var10, com.corrodinggames.rts.gameFramework.f.i.a, false)) {
               this.g = !var27 ? z.b : z.a;
               this.n = System.currentTimeMillis();
            }

            this.b.a(var17, var13, var17 + var11, var13 + var10);
            Paint var29 = var18;
            if (this.f == ac.a) {
               var29 = var19;
            }

            var6.bO.a(var6.bS.bn, this.r, this.b, var29);
            Paint var31 = var18;
            if (!var27 || this.f == ac.a) {
               var31 = var19;
            }

            var6.bO.a(this.p[5], this.r, this.b, var31);
            var17 += var12 + var11;
            var27 = this.l == this.j;
            if (var7.a(var17, var13, var11, var10, com.corrodinggames.rts.gameFramework.f.i.a, false)) {
               if (!var27) {
                  this.l = this.j;
                  this.m = this.k;
               } else {
                  this.l = this.h;
                  this.m = this.i;
               }

               this.n = System.currentTimeMillis();
            }

            this.b.a(var17, var13, var17 + var11, var13 + var10);
            var29 = var18;
            if (this.f == ac.a) {
               var29 = var19;
            }

            var6.bO.a(var6.bS.bn, this.r, this.b, var29);
            var31 = var18;
            if (!var27 || this.f == ac.a) {
               var31 = var19;
            }

            var6.bO.a(this.p[6], this.r, this.b, var31);
            var17 += var12 + var11;
         }

         if (this.f == ac.a) {
            var8 = true;
         } else {
            var8 = false;
            var1.d = var13 - var6.a(10);
            if (var4) {
               this.a(this.f.a(), this.g, var1);
            }
         }
      }

      if (var8) {
         this.a(var1, var3);
      }
   }

   private void a(Rect var1, float var2) {
      com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
      float var4 = 1.5F;
      int var5 = var1.b + var3.a(25);
      int var6 = var1.d();
      String var7 = "123|";
      this.c.a(var7, 0, var7.length(), this.b);
      float var8 = this.b.c() + 6;

      for (e var10 : this.e) {
         if (var10.d != 1.0F && var4 > 0.0F) {
            var10.d = com.corrodinggames.rts.gameFramework.f.a(var10.d, 1.0F, 0.01F * var4 * var2);
            var4 -= 1.0F - var10.d;
         }

         float var11 = var10.d;
         var11 = com.corrodinggames.rts.gameFramework.f.b(var11, 0.0F, 1.0F);
         String var12 = "";
         if (var10.b != null) {
            var12 = var10.b;
         } else {
            var12 = "" + (int)(var10.c * var11);
            if (var11 <= 0.0F) {
               var12 = " ";
            }
         }

         String var13 = var10.a;
         float var14 = var10.d * 2.2F;
         var14 = com.corrodinggames.rts.gameFramework.f.b(var14, 0.0F, 1.0F);
         int var15 = 0;
         if (var14 > 0.0F) {
            var15 = (int)(var13.length() * var14);
         }

         var15 = com.corrodinggames.rts.gameFramework.f.b(var15, 0, var13.length());
         String var16 = "";
         if (var15 > 0 && var15 < var13.length() - 1) {
            var16 = "_";
         }

         var13 = var13.substring(0, var15) + var16 + com.corrodinggames.rts.gameFramework.f.d(" ", var13.length() + var16.length() - var15);
         var3.bO.a(var13, var6 - 8.0F * this.c.k(), var5, this.c);
         var3.bO.a(var12, var6 + 8.0F * this.c.k(), var5, this.d);
         var5 = (int)(var5 + var8);
      }
   }

   private void a(bj var1, z var2, Rect var3) {
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      this.a(var4.bO, var1, var2, var3);
   }

   private void a(com.corrodinggames.rts.gameFramework.m.y var1, bj var2, z var3, Rect var4) {
      com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
      g var6 = var5.bS;
      ab var7 = this.m[var2.ordinal()];
      float var8 = (float)(System.currentTimeMillis() - this.n) / 250.0F;
      Paint var9 = new Paint();
      var9.a(255, 0, 255, 0);
      var9.a(true);
      var9.c(true);
      var9.a(Typeface.a(Typeface.c, 0));
      var5.b(var9, 14.0F);
      Paint var10 = new Paint(var9);
      var10.a(Paint$Align.b);
      var5.b(var10, 14.0F);
      Paint var11 = new Paint();
      var11.a(2.0F);
      if (com.corrodinggames.rts.gameFramework.l.aZ) {
         var11.a(3.0F);
      }

      var11.a(Paint$Cap.b);
      Rect var12 = new Rect();
      Paint var14 = var6.aD;
      String var15 = com.corrodinggames.rts.gameFramework.h.a.a("gui.leaderboard.type." + var2.name());
      var14.a(var15, 0, var15.length(), this.b);
      var1.a(var15, var4.d(), var4.b + this.b.c(), var14);
      var12.b = var4.b + this.b.c() + 3;
      var12.d = var4.d - this.b.c() - 3;
      int var37 = Math.max(1, ab.a(var7) - ab.b(var7));
      float var38 = (float)var12.c() / var37;
      String var16 = com.corrodinggames.rts.gameFramework.f.a(0L);
      int var13 = var1.b(var16, var10);
      var1.a(var16, var4.a + var13 / 2, var4.d, var10);
      var12.a = var4.a + var13 / 2;
      String var17 = "123|";
      var9.a(var17, 0, var17.length(), this.b);
      int var18 = this.b.c();
      if (var3 == z.a) {
         String var19 = com.corrodinggames.rts.gameFramework.g.a.a(ab.c(var7).a(), ab.a(var7));
         String var20 = com.corrodinggames.rts.gameFramework.g.a.a(ab.c(var7).a(), ab.b(var7));
         var13 = Math.max(var1.b(var19, var9), var1.b(var20, var9));
         var12.c = var4.c - var13 - 2;
         int var21 = var18 / 2;
         var1.b(var12, var6.aM);
         var11.b(-13619152);

         for (int var22 = 0; var22 <= 4; var22++) {
            float var23 = ab.b(var7) + (float)var37 * var22 / 4.0F;
            float var24 = var12.d - (var23 - ab.b(var7)) * var38;
            String var25 = com.corrodinggames.rts.gameFramework.g.a.a(ab.c(var7).a(), (int)var23);
            var1.a(var25, var12.c + 2, var24 + var21, var9);
            if (var22 > 0 && var22 < 4) {
               var1.a(var12.a, var24, var12.c, var24, var11);
            }
         }
      } else {
         var12.c = var4.c - var5.a(10);
      }

      String var39 = com.corrodinggames.rts.gameFramework.f.a((long)(ab.d(var7) / 1000));
      var13 = var1.b(var39, var10);
      var1.a(var39, var12.c, var4.d, var10);
      float var40 = (float)var12.b() / ab.d(var7);
      if (var3 == z.a) {
         label170:
         for (int var41 = 0; var41 <= 2; var41++) {
            Iterator var44 = this.l.iterator();

            while (true) {
               boolean var26;
               aa var47;
               bi var50;
               short var54;
               while (true) {
                  if (!var44.hasNext()) {
                     continue label170;
                  }

                  var47 = (aa)var44.next();
                  var50 = var47.a.a(var2);
                  var26 = var41 == 0;
                  if (!var26) {
                     var54 = 220;
                     if (this.a != null) {
                        if (var47 == this.a) {
                           var54 = 255;
                        } else {
                           var54 = 50;
                        }
                     }
                     break;
                  }

                  if (var47.c == -16777216) {
                     var54 = 255;
                     if (this.a != null) {
                        if (var47 == this.a) {
                           var54 = 255;
                        } else {
                           var54 = 50;
                        }
                     }
                     break;
                  }
               }

               if (var41 == 2 ? var47 == this.a : var41 != 1 || var47 != this.a) {
                  bh var27 = (bh)var50.get(0);
                  float var28 = var12.a;
                  float var29 = var12.d - var38 * (var27.b - ab.b(var7));

                  for (int var30 = 1; var30 < var50.size(); var30++) {
                     var27 = (bh)var50.get(var30);
                     float var31 = var12.a + var40 * var27.a;
                     float var32 = var12.d - var38 * (var27.b - ab.b(var7));
                     int var33 = (int)(var54 * Math.min(1.0F, Math.max(0.0F, var8 - (float)var27.a / ab.d(var7))));
                     com.corrodinggames.rts.gameFramework.m.ag var34 = var47.a(var33, var26);
                     var1.a(var28, var29, var31, var29, var34);
                     var1.a(var31, var29, var31, var32, var34);
                     var28 = var31;
                     var29 = var32;
                  }
               }
            }
         }
      } else {
         ArrayList var42 = ab.e(var7);
         ad var45 = (ad)var42.get(0);

         for (int var48 = 1; var48 < var42.size(); var48++) {
            ad var51 = (ad)var42.get(var48);
            float var55 = var12.a + var40 * ad.a(var45);
            float var60 = var12.a + var40 * ad.a(var51);
            float var66 = var12.d;

            for (int var70 = 0; var70 < this.l.size(); var70++) {
               float var73 = var45.a(var70);
               float var76 = var66 - var12.c() * var73;
               if (var73 > 0.0F) {
                  aa var79 = (aa)this.l.get(var70);
                  float var82 = Math.min(1.0F, Math.max(0.0F, var8 - (float)ad.a(var45) / ab.d(var7)));
                  com.corrodinggames.rts.gameFramework.m.ag var83 = var79.a((int)(var82 * 255.0F), false);
                  this.b.a((int)var55, (int)(var76 + 0.5F), (int)var60, (int)(var66 + 0.5F));
                  if (this.o != null) {
                     var1.a(this.o, this.q, this.b, var83);
                  } else {
                     var1.b(this.b, var83);
                  }
               }

               var66 = var76;
            }

            var45 = var51;
         }
      }

      if (var12.b((int)var6.x, (int)var6.y)) {
         var6.a(var12.a, var12.b, var12.b(), var12.c());
         var11.b(-1);
         var1.a(var6.x, var12.b, var6.x, var12.d, var11);
         int var43 = (int)var6.x;
         int var46 = (int)var6.y;
         int var49 = (int)((var6.x - var12.a) / var40);
         if (this.v != var43 || this.w != var46) {
            this.v = var43;
            this.w = var46;
            this.u = var49;
            this.s.clear();
            this.t.clear();
            this.s.add(com.corrodinggames.rts.gameFramework.f.a((long)(this.u / 1000)));
            this.t.add(-1);
            aa var52 = null;
            if (var3 == z.a) {
               float var56 = 30.0F;

               for (aa var67 : this.l) {
                  bn var71 = var67.a;
                  int var74 = var71.a(var2, this.u);
                  float var77 = var12.d - var38 * (var74 - ab.b(var7));
                  float var80 = com.corrodinggames.rts.gameFramework.f.c(var77 - var6.y);
                  if (var80 < var56) {
                     var56 = var80;
                     var52 = var67;
                  }
               }
            }

            this.a = var52;

            for (aa var62 : this.l) {
               bn var68 = var62.a;
               int var72 = var68.a(var2, this.u);
               String var75 = com.corrodinggames.rts.gameFramework.g.a.a(ab.c(var7).a(), var72) + " " + var62.b;
               this.s.add(var75);
               int var78 = var62.c;
               if (this.a != null && this.a != var62) {
                  byte var81 = 60;
                  var78 = Color.a(var81, Color.b(var78), Color.c(var78), Color.d(var78));
               }

               this.t.add(var78);
            }
         }

         this.b.a = var12.a + var5.a(5);
         this.b.b = var12.b + var5.a(5);
         this.b.d = this.b.b + var5.a(5) + var18 * this.s.size();
         String var53 = "";

         for (String var63 : this.s) {
            if (var53.length() < var63.length()) {
               var53 = var63;
            }
         }

         int var59 = var1.b(var53, var9);
         this.b.c = this.b.a + var5.a(10) + var59;
         var1.b(this.b, var6.aL);
         int var64 = this.b.b + var18 + 3;

         for (int var69 = 0; var69 < this.s.size(); var69++) {
            var9.b((Integer)this.t.get(var69));
            var1.a((String)this.s.get(var69), this.b.a + 3, var64, var9);
            var64 += var18;
         }
      } else {
         this.a = null;
      }
   }
}

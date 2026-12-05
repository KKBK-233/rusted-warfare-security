package com.corrodinggames.rts.game.units.custom.b;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.ba;
import com.corrodinggames.rts.gameFramework.utility.y;

public class h extends a {
   public static final a a = new h();
   static final Rect b = new Rect();
   static final RectF c = new RectF();
   static final Paint d = new Paint();

   @Override
   public strictfp void b(com.corrodinggames.rts.game.units.custom.j var1, float var2) {
      com.corrodinggames.rts.game.units.custom.l var3 = var1.x;
      i[] var4 = var1.dT;
      if (var4 != null) {
         if (var2 == 0.0F || !(var1.f > 0.3)) {
            n var5 = var1.dn();
            if (var5 == null || !var5.t) {
               if (var1.cN != null && var5 == null) {
                  for (int var27 = 0; var27 < var4.length; var27++) {
                     i var28 = var4[var27];
                     var28.m = true;
                  }
               } else {
                  com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
                  float var7 = var1.cg;
                  if (var3.dE) {
                     var7 = var1.cL[var3.dG].a;
                  }

                  float var8 = var1.eo - var1.dP;
                  float var9 = var1.ep - var1.dQ;
                  float var10 = var1.eq - var1.dR;
                  float var11 = var7 - var1.dS;
                  boolean var12 = var8 != 0.0F || var9 != 0.0F || var11 != 0.0F;
                  var1.dP = var1.eo;
                  var1.dQ = var1.ep;
                  var1.dR = var1.eq;
                  var1.dS = var7;
                  PointF var15 = var1.n(15.0F);
                  float var13 = var15.a;
                  float var14 = var15.b;
                  if (var13 != 0.0F || var14 != 0.0F) {
                     float var16 = com.corrodinggames.rts.gameFramework.f.a(0.0F, 0.0F, var13, var14);
                     float var17 = com.corrodinggames.rts.gameFramework.f.d(0.0F, 0.0F, var13, var14);
                     var16 *= 240.0F;
                     if (var16 > 15.0F) {
                        var16 = 15.0F;
                     }

                     var13 = com.corrodinggames.rts.gameFramework.f.k(var17) * var16;
                     var14 = com.corrodinggames.rts.gameFramework.f.j(var17) * var16;
                  }

                  int var29 = 0;
                  float var31 = 0.0F;
                  int var32 = 0;

                  for (int var18 = 0; var18 < var4.length; var18++) {
                     i var19 = var4[var18];
                     ba var20 = var3.ax[var18];
                     boolean var21 = false;
                     boolean var22 = false;
                     if (var19.m) {
                        var21 = true;
                        var19.m = false;
                        var19.o = true;
                        if (var19.n) {
                           var22 = true;
                        }

                        var19.n = false;
                     }

                     if (!var20.h) {
                        var19.d -= var10;
                     }

                     if (!var20.l) {
                        if (var12) {
                           var19.b -= var8;
                           var19.c -= var9;
                           var19.o = true;
                        }
                     } else if (var12 && var11 != 0.0F) {
                        com.corrodinggames.rts.gameFramework.f.c.a(var19.b, var19.c);
                        com.corrodinggames.rts.gameFramework.f.a(0.0F, 0.0F, var11, com.corrodinggames.rts.gameFramework.f.c);
                        var19.b = com.corrodinggames.rts.gameFramework.f.c.a;
                        var19.c = com.corrodinggames.rts.gameFramework.f.c.b;
                        var19.i += var11;
                        var19.o = true;
                     }

                     if (!var20.p) {
                        if (var20.T != 0.0F) {
                           var19.r = var19.r + var20.T * var2;
                           var19.r %= 360.0F;
                        }

                        if (var19.o) {
                           float var23 = com.corrodinggames.rts.gameFramework.f.k(var7);
                           float var24 = com.corrodinggames.rts.gameFramework.f.j(var7);
                           float var25 = var20.d + var19.p;
                           float var26 = var20.e + var19.q;
                           var19.f = var23 * var26 - var24 * var25;
                           var19.g = var24 * var26 + var23 * var25;
                           if (var21) {
                              var19.b = var19.f;
                              var19.c = var19.g;
                              var19.i = var7 + var20.i;
                              var19.o = true;
                              if (var22) {
                                 var19.b *= 0.6F;
                                 var19.c *= 0.6F;
                                 var19.d = -3.0F;
                              }
                           }

                           if (!var20.l) {
                              var19.f = var19.f + var13 * var20.m;
                              var19.g = var19.g + var14 * var20.m;
                           }

                           var19.h = com.corrodinggames.rts.gameFramework.f.a(var19.b, var19.c, var19.f, var19.g);
                           if (var19.h > var31) {
                              var32 = var18;
                              var31 = var19.h;
                           }

                           if (var19.k && !var20.l) {
                              var29++;
                           }
                        }
                     }
                  }

                  for (int var33 = 0; var33 < var4.length; var33++) {
                     i var34 = var4[var33];
                     ba var35 = var3.ax[var33];
                     if (!var35.p) {
                        float var36 = var35.g;
                        if (!var35.h) {
                           var36 -= var1.eq;
                        }

                        float var37 = var36 + var35.f;
                        if (var34.h > 90000.0F) {
                           var34.b = var35.d;
                           var34.c = var35.e;
                        } else if (var34.h > var35.O * var35.O) {
                           float var38 = com.corrodinggames.rts.gameFramework.f.d(var34.f, var34.g, var34.b, var34.c);
                           var34.b = var34.f + com.corrodinggames.rts.gameFramework.f.k(var38) * var35.O;
                           var34.c = var34.g + com.corrodinggames.rts.gameFramework.f.j(var38) * var35.O;
                           var34.k = true;
                        }

                        if (!var34.k && var34.d <= var36 + 0.1F && var29 < var35.L && (var33 == var32 || !var35.M)) {
                           boolean var39 = false;
                           if (var35.n) {
                              for (int var42 = 0; var42 < var35.S.length; var42++) {
                                 if (var4[var35.S[var42]].k) {
                                    var39 = true;
                                 }
                              }
                           }

                           float var43 = var35.K;
                           if (var39) {
                              var43 = var35.N;
                           }

                           if (var34.h > var43 * var43) {
                              var34.k = true;
                              var29++;
                           }
                        }

                        if (var35.l) {
                           var34.k = true;
                        }

                        if (var34.k) {
                           if (var34.d > var37 || var35.l) {
                              float var41 = var2 * var35.s;
                              if (var34.h <= var41 * var41) {
                                 var34.b = var34.f;
                                 var34.c = var34.g;
                                 var34.o = true;
                                 var34.k = false;
                              } else {
                                 float var45 = com.corrodinggames.rts.gameFramework.f.d(var34.b, var34.c, var34.f, var34.g);
                                 var34.b = var34.b + com.corrodinggames.rts.gameFramework.f.k(var45) * var41;
                                 var34.c = var34.c + com.corrodinggames.rts.gameFramework.f.j(var45) * var41;
                                 var34.o = true;
                              }

                              if (var35.l && var34.d > var36) {
                                 var34.d = var34.d - var2 * var35.v;
                                 if (var34.d <= var36) {
                                    var34.d = var36;
                                 }
                              }

                              float var46 = com.corrodinggames.rts.gameFramework.f.c(var34.i, var7 + var35.i, var35.u * var2);
                              var34.i += var46;
                              var34.j = false;
                           } else if (var34.e < var35.t) {
                              var34.e += var2;
                           } else {
                              var34.d = var34.d + var2 * var35.v;
                           }
                        } else {
                           var34.e = 0.0F;
                           if (var34.d > var36) {
                              var34.d = var34.d - var2 * var35.v;
                              if (var34.d <= var36) {
                                 var34.d = var36;
                                 float var40 = var1.eo + var34.b;
                                 float var44 = var1.ep + var34.c;
                                 var34.l = y.c(var40, var44);
                                 if (var35.I && !var34.j) {
                                    var34.j = true;
                                    if (var34.l) {
                                       if (var6.dd && var1.el) {
                                          var6.bR.a(var40, var44, var34.d, 0, 0.0F, 0.0F);
                                       }
                                    } else if (var6.dc && var1.el) {
                                       com.corrodinggames.rts.gameFramework.d.e var47 = var6.bR.c(var40, var44, var34.d, var34.i, 0);
                                       if (var47 != null) {
                                          var47.P = 0.0F;
                                          var47.Q = 0.0F;
                                          var47.G = 1.6F;
                                          var47.F = 2.8F;
                                       }
                                    }
                                 }
                              }
                           } else if (var34.l && var34.d > -3.0F + var36) {
                              var34.d -= var2 * 0.3F;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static strictfp void a(com.corrodinggames.rts.game.units.custom.j var0, float var1, boolean var2, boolean var3) {
      i[] var4 = var0.dT;
      if (var4 != null) {
         com.corrodinggames.rts.game.units.custom.l var5 = var0.x;
         float var6 = var0.cg;
         if (var5.dE) {
            var6 = var0.cL[var5.dG].a;
         }

         com.corrodinggames.rts.gameFramework.l var7 = com.corrodinggames.rts.gameFramework.l.B();
         if (var0.cq || var0.cp) {
            for (int var8 = 0; var8 < var5.ax.length; var8++) {
               var4[var8].m = true;
            }

            var0.dv();
         }

         float var30 = var0.cD();
         Paint var9 = null;
         boolean var10 = var7.dg || var0.cp;

         for (int var11 = 0; var11 < var4.length; var11++) {
            ba var12 = var5.ax[var11];
            if ((var12.P == var2 || var12.D != null) && var12.Q == var3 && !var12.p && (var12.q == null || !var12.q.read(var0))) {
               i var13 = var4[var11];
               if (!(var13.s <= 0.0F)) {
                  float var14 = var0.eq + var13.d;
                  if (var9 == null) {
                     var9 = var0.aN();
                  }

                  Paint var15 = var9;
                  float var16 = 1.0F;
                  if (var14 < -0.3F) {
                     var16 = var0.l(var14) * 0.003921569F;
                  }

                  if (var13.s < 1.0F) {
                     var16 *= var13.s;
                  }

                  if (var16 < 1.0F) {
                     int var17 = (int)(255.0F * var16);
                     if (var15.f() != var17) {
                        d.a(var15);
                        int var18 = d.f();
                        if (var18 < var17) {
                           var17 = var18;
                        }

                        d.c(var17);
                        var15 = d;
                     }
                  }

                  float var31 = var0.eo + var13.b - var7.cw;
                  float var32 = var0.ep + var13.c - var7.cx - var13.d - var0.eq;
                  com.corrodinggames.rts.gameFramework.m.y var19 = var7.bO;
                  if (var30 != 1.0F) {
                     var19.k();
                     var19.a(var30, var30, var31, var32);
                  }

                  if (var12.D != null && !var2 && var7.df && var13.d + var0.eq > 0.0F) {
                     float var20 = var32 + var13.d + var0.eq;
                     var19.a(var12.D, var31, var20, var13.i + var13.r + var12.R, var0.R());
                  }

                  if (var12.P == var2) {
                     com.corrodinggames.rts.gameFramework.m.e var33 = var12.B;
                     if (var12.C != null) {
                        var33 = var12.C[var0.bX.R()];
                     }

                     if (!var12.H && (var10 || var12.G) && var33 != null) {
                        var19.a(var33, var31, var32, var13.i + var13.r + var12.R, var15);
                     }

                     com.corrodinggames.rts.gameFramework.m.e var21 = var12.x;
                     if (var12.y != null) {
                        var21 = var12.y[var0.bX.R()];
                     }

                     if (var21 != null && (var10 || var12.F)) {
                        float var22 = var21.u;
                        float var23 = var22;
                        float var24 = com.corrodinggames.rts.gameFramework.f.k(var6);
                        float var25 = com.corrodinggames.rts.gameFramework.f.j(var6);
                        float var26 = var24 * var12.k - var25 * var12.j;
                        float var27 = var25 * var12.k + var24 * var12.j;
                        float var28 = com.corrodinggames.rts.gameFramework.f.d(var13.b, var13.c, var26, var27);
                        float var29 = com.corrodinggames.rts.gameFramework.f.a(var13.b, var13.c, var26, var27);
                        if (var29 < (var22 - 2.0F) * (var22 - 2.0F)) {
                           var23 = com.corrodinggames.rts.gameFramework.f.a((int)var29);
                        }

                        var19.k();
                        var19.a(var28 + 90.0F, var31, var32);
                        b.a(0, (int)(var22 - var23), var21.p, (int)(var22 + var23));
                        c.a(var31 - var21.r, var32 - var23, var31 + var21.r, var32 + var23);
                        var19.a(var21, b, c, var15);
                        var19.l();
                     }

                     if (var12.H && (var10 || var12.G) && var33 != null) {
                        var19.a(var33, var31, var32, var13.i + var13.r + var12.R, var15);
                     }
                  }

                  if (var30 != 1.0F) {
                     var19.l();
                  }
               }
            }
         }
      }
   }
}

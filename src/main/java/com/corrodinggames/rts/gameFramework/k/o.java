package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Paint;
import android.os.Debug;
import android.util.Log;
import com.corrodinggames.rts.game.units.ao;
import java.util.LinkedList;

public final class o implements Runnable {
   private final l C;
   boolean a = true;
   public byte[] b;
   public byte[] c;
   public byte[] d;
   public short[] e;
   public byte[] f;
   private k D;
   int g;
   int h;
   int i = 5;
   int j = 0;
   int k = 0;
   int[][] l;
   byte[][] m;
   i n;
   final m o = new m();
   final m p = new m();
   final p q = new p();
   final p r = new p();
   volatile boolean s = true;
   static LinkedList t = new LinkedList();
   static int u = 0;
   int v;
   Thread w;
   Object x = new Object();
   long y;
   long z;
   Object A = new Object();
   Paint B = new Paint();

   public strictfp void a(k var1) {
      if (!this.s) {
         throw new RuntimeException("setupNewPath: last path not yet finished");
      }

      this.s = false;
      this.a(var1.o, var1);
      var1.v = true;
      this.D = var1;
   }

   public strictfp void a() {
      if (this.w == null) {
         throw new RuntimeException("thread==null");
      }

      synchronized (this.x) {
         this.x.notifyAll();
      }
   }

   @Override
   public strictfp void run() {
      com.corrodinggames.rts.gameFramework.l.aq();

      while (this.a) {
         synchronized (this.x) {
            if (this.D == null) {
               try {
                  this.x.wait();
               } catch (InterruptedException var4) {
                  var4.printStackTrace();
               }
            }
         }

         if (this.D != null) {
            this.b();
         }
      }
   }

   public strictfp void b() {
      LinkedList var1;
      if (this.D instanceof f) {
         this.f();
         var1 = t;
      } else {
         var1 = this.e();
      }

      synchronized (this.C.G) {
         this.D.f();
         this.b = null;
         this.c = null;
         this.d = null;
         this.e = null;
         this.f = null;
         this.D.a(var1);
         this.D = null;
         this.s = true;
         this.C.G.notifyAll();
      }
   }

   strictfp o(l var1) {
      this.C = var1;
      this.v = u++;
   }

   public strictfp synchronized void c() {
      if (this.w != null) {
         throw new RuntimeException("thread!=null");
      }

      this.w = new Thread(this);
      this.w.setName("PathSolver-" + this.v);
      this.w.setPriority(10);
      this.w.setDaemon(true);
      this.w.start();
   }

   public strictfp void a(com.corrodinggames.rts.game.b.b var1) {
      this.g = var1.u.n;
      this.h = var1.u.o;
      this.l = new int[2][this.g * this.h];
      this.m = new byte[2][this.g * this.h];
      this.d();
   }

   public strictfp void d() {
      int var1 = this.g * this.h * 42 + 1;
      this.i += var1;
      boolean var2 = false;
      if (this.i > Integer.MAX_VALUE - var1 || this.i < 0 || var2) {
         this.i = 5;

         for (int var3 = 0; var3 < 2; var3++) {
            for (int var4 = 0; var4 < this.g; var4++) {
               for (int var5 = 0; var5 < this.h; var5++) {
                  this.l[var3][var4 * this.h + var5] = -1;
               }
            }
         }
      }
   }

   public final strictfp int a(int var1, int var2) {
      return this.b[var1 * this.h + var2] != -1 && this.c[var1 * this.h + var2] != -1 && this.d[var1 * this.h + var2] != -1
         ? this.b[var1 * this.h + var2] + this.c[var1 * this.h + var2] + this.d[var1 * this.h + var2] * 10
         : -1;
   }

   public strictfp void a(ao var1, k var2) {
      if (var1 == null) {
         throw new RuntimeException("MovementType is null");
      }

      i var3 = this.C.a(var1);
      if (var3 == null) {
         throw new RuntimeException("Could not get costs for:" + var1.toString());
      }

      this.n = var3;
      this.b = var2.y;
      this.c = var2.z;
      this.d = var2.A;
      this.e = var2.B;
      this.f = var2.C;
      if (this.b == null) {
         throw new RuntimeException("linkToPath failed mapCosts_mapCosts is null");
      }

      if (this.c == null) {
         throw new RuntimeException("linkToPath failed mapCosts_buildingCosts is null");
      }

      if (this.d == null) {
         throw new RuntimeException("linkToPath failed mapCosts_objectCosts is null");
      }
   }

   public strictfp void a(ao var1, short var2, short var3, Float var4) {
      if (com.corrodinggames.rts.gameFramework.k.l.a) {
         Log.d("RustedWarfare", "path start is:" + var2 + "," + var3);
      }

      p var5 = new p(var2, var3);
      var5.a(this, (byte)0, this.i);
      if (var4 == null) {
         var5.a(this, (byte)0, (byte)0);
         var5.b(this, (byte)0, true);
      } else {
         var5.a(this, (byte)0, var4);
         var5.b(this, (byte)0, true);
      }

      var5.a(this, (byte)0, false);
   }

   public strictfp void a(short var1, short var2, short var3) {
      if (com.corrodinggames.rts.gameFramework.k.l.a) {
         Log.d("RustedWarfare", "path end is:" + var1 + "," + var2 + " size:" + var3);
      }

      p var4 = new p(var1, var2);
      var4.a(this, (byte)1, (byte)0);
      var4.b(this, (byte)1, true);
      var4.a(this, (byte)1, this.i);
      var4.a(this, (byte)1, false);
   }

   static strictfp int b(int var0, int var1) {
      if (var0 == var1) {
         return 0;
      }

      int var2 = var0 - var1;
      if (var2 < 0) {
         var2 = -var2;
      }

      if (var2 > 4) {
         var2 = 8 - var2;
      }

      if (var2 == 1) {
         return 4;
      } else {
         return var2 == 2 ? 21 : 25;
      }
   }

   static strictfp int c(int var0, int var1) {
      if (var0 == var1) {
         return 0;
      }

      int var2 = Math.abs(var0 - var1);
      if (var2 > 4) {
         var2 = 8 - var2;
      }

      if (var2 == 1) {
         return 4;
      } else if (var2 == 2) {
         return 21;
      } else if (var2 == 3) {
         return 4;
      } else if (var2 == 4) {
         return 0;
      } else {
         return var2 == 5 ? 0 : 25;
      }
   }

   public strictfp LinkedList e() {
      if (com.corrodinggames.rts.gameFramework.k.l.l && !com.corrodinggames.rts.gameFramework.l.B().bH) {
         Debug.startMethodTracing("pathTrace", 110000000);
      }

      k var1 = this.D;
      int var2 = var1.p ? 7 : 1;
      int var3 = var1.q;
      if (com.corrodinggames.rts.gameFramework.k.l.a) {
         Log.d("RustedWarfare", "starting path for:" + this.n.a.toString());
      }

      p var4 = this.r;
      p var5 = this.q;
      int var6 = this.h;
      int var7 = this.g;
      this.y = com.corrodinggames.rts.gameFramework.l.V();
      short var8 = var1.h;
      short var9 = var1.i;
      boolean var10 = var1.k;
      this.d();
      this.a(var1.o, var1.h, var1.i, var1.j);
      short var11 = var1.l;
      short var12 = var1.m;
      short var13 = var1.n;
      LinkedList var14 = new LinkedList();
      if (var8 == var11 && var9 == var12) {
         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            Log.d("RustedWarfare", "no point pathing when start=end");
         }

         var14.clear();
         var14.add(new p(var11, var12));
         return var14;
      } else if (this.n.a.equals(ao.a)) {
         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            Log.d("RustedWarfare", "no point pathing for none");
         }

         var14.clear();
         return var14;
      } else {
         int var15 = 0;
         short var16 = var11;
         short var17 = var12;
         short var18 = var13;
         if (this.e != null) {
            short[] var19 = this.e;
            short var20 = var19[var8 * var6 + var9];
            boolean var21 = true;
            if (var20 == -1) {
               var21 = false;
            } else {
               for (short var22 = (short)(var11 - var13); var22 <= var11 + var13; var22++) {
                  for (short var23 = (short)(var12 - var13); var23 <= var12 + var13; var23++) {
                     if (var22 >= 0 && var22 < var7 && var23 >= 0 && var23 < var6 && var20 == var19[var22 * var6 + var23]) {
                        var21 = false;
                     }
                  }
               }
            }

            if (var21) {
               if (com.corrodinggames.rts.gameFramework.k.l.a) {
                  Log.d("RustedWarfare", "end is blocked on isolated groups");
               }

               short var52 = var16;
               short var55 = var17;
               float var24 = -1.0F;

               for (short var25 = (short)(var11 - 25); var25 <= var11 + 25; var25++) {
                  for (short var26 = (short)(var12 - 25); var26 <= var12 + 25; var26++) {
                     if (var25 >= 0 && var25 < var7 && var26 >= 0 && var26 < var6 && (var20 == var19[var25 * var6 + var26] || var19[var25 * var6 + var26] == 0)
                        )
                      {
                        float var27 = com.corrodinggames.rts.gameFramework.f.a(var25, var26, var11, var12);
                        if (var24 == -1.0F || var27 < var24) {
                           var24 = var27;
                           var52 = var25;
                           var55 = var26;
                           var18 = 0;
                        }
                     }
                  }
               }

               if (var24 == -1.0F) {
                  for (short var63 = 0; var63 < var7; var63++) {
                     for (short var68 = 0; var68 < var6; var68++) {
                        if (var20 == var19[var63 * var6 + var68] || var19[var63 * var6 + var68] == 0) {
                           float var70 = com.corrodinggames.rts.gameFramework.f.a(var63, var68, var11, var12);
                           if (var24 == -1.0F || var70 < var24) {
                              var24 = var70;
                              var52 = var63;
                              var55 = var68;
                              var18 = 0;
                           }
                        }
                     }
                  }
               }

               var16 = var52;
               var17 = var55;
               if (com.corrodinggames.rts.gameFramework.k.l.a) {
                  long var64 = System.currentTimeMillis() - this.y;
                  Log.d("RustedWarfare", "fakeNode search was:" + var64);
               }
            }
         }

         boolean var44 = true;

         label497:
         for (short var46 = (short)(var16 - var18); var46 <= var16 + var18; var46++) {
            for (short var49 = (short)(var17 - var18); var49 <= var17 + var18; var49++) {
               if (var46 >= 0 && var46 < var7 && var49 >= 0 && var49 < var6 && this.a(var46, var49) != -1) {
                  var44 = false;
                  break label497;
               }
            }
         }

         if (var44) {
            short var47 = var16;
            short var50 = var17;
            float var53 = -1.0F;
            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               Log.d("RustedWarfare", "end is blocked on non isolated groups");
            }

            for (short var56 = (short)(var16 - 9); var56 <= var16 + 9; var56++) {
               for (short var60 = (short)(var17 - 9); var60 <= var17 + 9; var60++) {
                  if (var56 >= 0 && var56 < var7 && var60 >= 0 && var60 < var6 && this.a(var56, var60) != -1) {
                     float var65 = com.corrodinggames.rts.gameFramework.f.a(var56, var60, var16, var17);
                     if (var53 == -1.0F || var65 < var53) {
                        var53 = var65;
                        var47 = var56;
                        var50 = var60;
                        var18 = 0;
                     }
                  }
               }
            }

            if (var53 == -1.0F) {
               for (short var57 = 0; var57 < var7; var57++) {
                  for (short var61 = 0; var61 < var6; var61++) {
                     if (this.a(var57, var61) != -1) {
                        float var66 = com.corrodinggames.rts.gameFramework.f.a(var57, var61, var16, var17);
                        if (var53 == -1.0F || var66 < var53) {
                           var53 = var66;
                           var47 = var57;
                           var50 = var61;
                           var18 = 0;
                        }
                     }
                  }
               }
            }

            var16 = var47;
            var17 = var50;
            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               long var58 = System.currentTimeMillis() - this.y;
               Log.d("RustedWarfare", "fakeNode search was:" + var58);
            }
         }

         if (com.corrodinggames.rts.gameFramework.k.l.a && (var16 != var11 || var17 != var12)) {
            Log.d("RustedWarfare", "Moved end to fakeEndX:" + var16 + " fakeEndY:" + var17);
         }

         this.o.a(var16, var17);
         this.o.a(0, var8, var9);
         this.p.a(var8, var9);
         this.a(var16, var17, var18);
         this.p.a(0, var16, var17);
         var44 = false;
         boolean var48 = false;
         short var51 = -1;
         short var54 = -1;
         short var59 = -1;
         short var62 = -1;
         int var67 = 400;
         int var69 = 0;

         while (!var44) {
            var69++;
            if (var1.w) {
               var14.clear();
               return var14;
            }

            var15++;
            if (var67 > 0) {
               var67--;
            } else {
               var48 = !var48;
            }

            byte var71 = 0;
            if (var48) {
               var71 = 1;
            }

            m var29;
            if (!var48) {
               var29 = this.o;
            } else {
               var29 = this.p;
            }

            n var30 = var29.c();
            if (var30 == null) {
               if (!var48) {
                  if (com.corrodinggames.rts.gameFramework.k.l.a) {
                     Log.d("RustedWarfare", "listNode==null for normal side ending path");
                  }
                  break;
               }
            } else {
               p var28 = var5.a(var30);
               int var31 = var28.a(this, var71);
               byte var32 = var28.c(this, var71);
               boolean var33 = var28.d(this, var71);
               boolean var34 = false;
               if (!var48) {
                  if (var28.a == var16 && var28.b == var17) {
                     if (com.corrodinggames.rts.gameFramework.k.l.a) {
                        Log.d("RustedWarfare", "Over goal: fakeEnd");
                     }

                     var34 = true;
                  }

                  if (com.corrodinggames.rts.gameFramework.f.d(var28.a - var11) <= var13 && com.corrodinggames.rts.gameFramework.f.d(var28.b - var12) <= var13) {
                     if (com.corrodinggames.rts.gameFramework.k.l.a) {
                        Log.d("RustedWarfare", "Over goal: real end");
                     }

                     var34 = true;
                  }
               }

               boolean var35 = var28.b(this, (byte)(1 - var71));
               if (var35 || var34) {
                  var4.a(var28);
                  if (!var35) {
                     if (com.corrodinggames.rts.gameFramework.k.l.a) {
                        Log.d("RustedWarfare", "Not closedOnOtherSide");
                     }

                     var51 = var5.a;
                     var54 = var5.b;
                     var44 = true;
                  } else {
                     p var36 = var4.f(this, var71);
                     if (var36 == null) {
                        Log.d("RustedWarfare", "findPath: otherConnection==null");
                        Log.d("RustedWarfare", "currentNode:" + var5.a + "," + var5.b);
                        Log.d("RustedWarfare", "currentNode cost normal:" + var5.a(this, (byte)0));
                        Log.d("RustedWarfare", "currentNode cost opposite:" + var5.a(this, (byte)1));
                        var14.clear();
                        return var14;
                     }

                     if (!var48) {
                        if (com.corrodinggames.rts.gameFramework.k.l.a) {
                           Log.d("RustedWarfare", "closing path runFromOppositeSide=false");
                        }

                        var59 = var5.a;
                        var62 = var5.b;
                        var51 = var36.a;
                        var54 = var36.b;
                     } else {
                        if (com.corrodinggames.rts.gameFramework.k.l.a) {
                           Log.d("RustedWarfare", "closing path runFromOppositeSide=true");
                        }

                        var59 = var36.a;
                        var62 = var36.b;
                        var51 = var5.a;
                        var54 = var5.b;
                     }

                     var44 = true;
                  }
                  break;
               }

               var28.a(this, var71, true);
               byte var84 = 0;
               byte var37 = 7;
               if (var33) {
                  var84 = 0;
                  var37 = 7;
               } else {
                  byte var38 = 2;
                  if (this.f != null && this.f[var28.a * var6 + var28.b] > 1) {
                     var38 = 1;
                  }

                  var84 = (byte)(var32 - var38);
                  var37 = (byte)(var32 + var38);
               }

               for (byte var87 = var84; var87 <= var37; var87++) {
                  var4.a(var28);
                  byte var39 = var87;
                  if (var39 > 7) {
                     var39 = (byte)(var39 - 8);
                  }

                  if (var39 < 0) {
                     var39 = (byte)(var39 + 8);
                  }

                  if (var39 == 0) {
                     var4.a++;
                  }

                  if (var39 == 1) {
                     var4.a++;
                     var4.b++;
                  }

                  if (var39 == 2) {
                     var4.b++;
                  }

                  if (var39 == 3) {
                     var4.b++;
                     var4.a--;
                  }

                  if (var39 == 4) {
                     var4.a--;
                  }

                  if (var39 == 5) {
                     var4.a--;
                     var4.b--;
                  }

                  if (var39 == 6) {
                     var4.b--;
                  }

                  if (var39 == 7) {
                     var4.b--;
                     var4.a++;
                  }

                  if (var4.a >= 0 && var4.a < var7 && var4.b >= 0 && var4.b < var6) {
                     int var40 = var4.a(this);
                     if (var40 != -1) {
                        int var41 = var4.a(this, var71);
                        if (!var4.b(this, var71)) {
                           int var42;
                           if (var4.a != var28.a && var4.b != var28.b) {
                              if (this.a(var4.a, var28.b) == -1 || this.a(var28.a, var4.b) == -1) {
                                 continue;
                              }

                              var42 = var31 + 14 + var40 + 1;
                           } else {
                              var42 = var31 + 10 + var40 + 1;
                           }

                           if (var32 != var39) {
                              if (!var33) {
                                 var42 += b(var32, var39);
                              } else if (!var48) {
                                 if (var10) {
                                    var42 += c(var32, var39);
                                 } else {
                                    var42 += b(var32, var39);
                                 }
                              }
                           }

                           if (this.f != null) {
                              var42 += (4 - this.f[var4.a * var6 + var4.b]) * var2;
                           }

                           if (var3 > 0 && this.f != null) {
                              byte var43 = this.f[var4.a * var6 + var4.b];
                              if (var43 <= var3) {
                                 var42 += 100;
                              }
                           }

                           if (var41 < this.i || var42 < var41) {
                              var4.a(this, var71, var39);
                              var4.a(this, var71, false);
                              var4.a(this, var71, var42);
                              var29.a(var42 - this.i, var4.a, var4.b);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            Log.d("RustedWarfare", "grid path finshed in :" + var69 + " ticks");
            long var72 = System.currentTimeMillis() - this.y;
            Log.d("RustedWarfare", "grid path done in:" + var72);
         }

         long var73 = System.currentTimeMillis();
         if (!var44) {
            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               Log.d("RustedWarfare", "could not find end node");
            }

            long var74 = System.currentTimeMillis();
            float var78 = -1.0F;
            p var79 = new p();

            for (short var80 = 0; var80 < var7; var80++) {
               for (short var82 = 0; var82 < var6; var82++) {
                  var79.a(var80, var82);
                  if (var79.e(this, (byte)0)) {
                     float var83 = com.corrodinggames.rts.gameFramework.f.a(var80, var82, var11, var12);
                     if (var78 == -1.0F || var83 < var78) {
                        var78 = var83;
                        var51 = var80;
                        var54 = var82;
                     }
                  }
               }
            }

            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               long var81 = System.currentTimeMillis() - var74;
               Log.d("RustedWarfare", "got closest node in:" + var81);
            }
         }

         var14.clear();
         if (var51 != -1 && var54 != -1) {
            LinkedList var75 = this.a((byte)0, var51, var54);
            var14.addAll(this.a(var75));
         }

         if (var59 != -1 && var62 != -1) {
            LinkedList var76 = this.a((byte)1, var59, var62);
            var14.addAll(var76);
         }

         if (var14.size() > 1) {
            var14.remove(0);
         }

         this.z = com.corrodinggames.rts.gameFramework.l.V();
         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            long var77 = this.z - this.y;
            Log.d("RustedWarfare", "path(" + var1.e + ") finished in:" + var77);
         }

         if (com.corrodinggames.rts.gameFramework.k.l.l && !com.corrodinggames.rts.gameFramework.l.B().bH) {
            Debug.stopMethodTracing();
            com.corrodinggames.rts.gameFramework.k.l.l = false;
         }

         return var14;
      }
   }

   public strictfp LinkedList a(byte var1, short var2, short var3) {
      LinkedList var4 = new LinkedList();
      p var5 = new p(var2, var3);
      var4.add(var5);

      while (true) {
         p var6 = var5.f(this, var1);
         if (var6 == null) {
            return var4;
         }

         var4.add(var6);
         var5 = var6;
      }
   }

   public strictfp LinkedList a(LinkedList var1) {
      LinkedList var2 = new LinkedList();

      for (p var4 : var1) {
         var2.addFirst(var4);
      }

      return var2;
   }

   public strictfp void f() {
      this.g();
   }

   public strictfp void g() {
      f var1 = (f)this.D;
      g var2 = new g(this.g, this.h);
      if (com.corrodinggames.rts.gameFramework.k.l.l && !com.corrodinggames.rts.gameFramework.l.B().bH) {
         Debug.startMethodTracing("pathTrace", 110000000);
      }

      byte var3 = 7;
      byte var4 = 0;
      if (com.corrodinggames.rts.gameFramework.k.l.a) {
         Log.d("RustedWarfare", "starting path for:" + this.n.a.toString());
      }

      p var5 = this.r;
      p var6 = this.q;
      int var7 = this.h;
      int var8 = this.g;
      this.y = com.corrodinggames.rts.gameFramework.l.V();
      short var9 = var1.h;
      short var10 = var1.i;
      boolean var11 = var1.k;
      this.d();
      this.a(var1.o, var1.h, var1.i, var1.j);
      short var12 = var1.l;
      short var13 = var1.m;
      short var14 = var1.n;
      new LinkedList();
      if (this.n.a.equals(ao.a)) {
         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            Log.d("RustedWarfare", "no point pathing for none");
         }
      } else {
         int var16 = 0;
         short var17 = var12;
         short var18 = var13;
         short var19 = var14;
         if (this.e != null) {
            short[] var20 = this.e;
            short var21 = var20[var9 * var7 + var10];
            boolean var22 = true;
            if (var21 == -1) {
               var22 = false;
            } else {
               for (short var23 = (short)(var12 - var14); var23 <= var12 + var14; var23++) {
                  for (short var24 = (short)(var13 - var14); var24 <= var13 + var14; var24++) {
                     if (var23 >= 0 && var23 < var8 && var24 >= 0 && var24 < var7 && var21 == var20[var23 * var7 + var24]) {
                        var22 = false;
                     }
                  }
               }
            }

            if (var22) {
               if (com.corrodinggames.rts.gameFramework.k.l.a) {
                  Log.d("RustedWarfare", "end is blocked on isolated groups");
               }

               short var51 = var17;
               short var54 = var18;
               float var25 = -1.0F;

               for (short var26 = (short)(var12 - 25); var26 <= var12 + 25; var26++) {
                  for (short var27 = (short)(var13 - 25); var27 <= var13 + 25; var27++) {
                     if (var26 >= 0 && var26 < var8 && var27 >= 0 && var27 < var7 && (var21 == var20[var26 * var7 + var27] || var20[var26 * var7 + var27] == 0)
                        )
                      {
                        float var28 = com.corrodinggames.rts.gameFramework.f.a(var26, var27, var12, var13);
                        if (var25 == -1.0F || var28 < var25) {
                           var25 = var28;
                           var51 = var26;
                           var54 = var27;
                           var19 = 0;
                        }
                     }
                  }
               }

               if (var25 == -1.0F) {
                  for (short var62 = 0; var62 < var8; var62++) {
                     for (short var67 = 0; var67 < var7; var67++) {
                        if (var21 == var20[var62 * var7 + var67] || var20[var62 * var7 + var67] == 0) {
                           float var72 = com.corrodinggames.rts.gameFramework.f.a(var62, var67, var12, var13);
                           if (var25 == -1.0F || var72 < var25) {
                              var25 = var72;
                              var51 = var62;
                              var54 = var67;
                              var19 = 0;
                           }
                        }
                     }
                  }
               }

               var17 = var51;
               var18 = var54;
               if (com.corrodinggames.rts.gameFramework.k.l.a) {
                  long var63 = System.currentTimeMillis() - this.y;
                  Log.d("RustedWarfare", "fakeNode search was:" + var63);
               }
            }
         }

         boolean var43 = true;

         label348:
         for (short var45 = (short)(var17 - var19); var45 <= var17 + var19; var45++) {
            for (short var48 = (short)(var18 - var19); var48 <= var18 + var19; var48++) {
               if (var45 >= 0 && var45 < var8 && var48 >= 0 && var48 < var7 && this.a(var45, var48) != -1) {
                  var43 = false;
                  break label348;
               }
            }
         }

         if (var43) {
            short var46 = var17;
            short var49 = var18;
            float var52 = -1.0F;
            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               Log.d("RustedWarfare", "end is blocked on non isolated groups");
            }

            for (short var55 = (short)(var17 - 9); var55 <= var17 + 9; var55++) {
               for (short var59 = (short)(var18 - 9); var59 <= var18 + 9; var59++) {
                  if (var55 >= 0 && var55 < var8 && var59 >= 0 && var59 < var7 && this.a(var55, var59) != -1) {
                     float var64 = com.corrodinggames.rts.gameFramework.f.a(var55, var59, var17, var18);
                     if (var52 == -1.0F || var64 < var52) {
                        var52 = var64;
                        var46 = var55;
                        var49 = var59;
                        var19 = 0;
                     }
                  }
               }
            }

            if (var52 == -1.0F) {
               for (short var56 = 0; var56 < var8; var56++) {
                  for (short var60 = 0; var60 < var7; var60++) {
                     if (this.a(var56, var60) != -1) {
                        float var65 = com.corrodinggames.rts.gameFramework.f.a(var56, var60, var17, var18);
                        if (var52 == -1.0F || var65 < var52) {
                           var52 = var65;
                           var46 = var56;
                           var49 = var60;
                           var19 = 0;
                        }
                     }
                  }
               }
            }

            var17 = var46;
            var18 = var49;
            if (com.corrodinggames.rts.gameFramework.k.l.a) {
               long var57 = System.currentTimeMillis() - this.y;
               Log.d("RustedWarfare", "fakeNode search was:" + var57);
            }
         }

         if (com.corrodinggames.rts.gameFramework.k.l.a && (var17 != var12 || var18 != var13)) {
            Log.d("RustedWarfare", "Moved end to fakeEndX:" + var17 + " fakeEndY:" + var18);
         }

         this.o.a(var17, var18);
         this.o.a(0, var9, var10);
         this.p.a(var9, var10);
         this.a(var17, var18, var19);
         this.p.a(0, var17, var18);
         var43 = false;
         boolean var47 = true;
         byte var50 = -1;
         byte var53 = -1;
         byte var58 = -1;
         byte var61 = -1;
         int var66 = 0;

         while (!var43) {
            var66++;
            if (var1.w) {
               return;
            }

            var16++;
            byte var68 = 0;
            var68 = 1;
            m var29 = this.p;
            n var30 = var29.c();
            if (var30 == null) {
               break;
            }

            p var73 = var6.a(var30);
            int var31 = var73.a(this, var68);
            byte var32 = (byte)(var2.a(var73) - 1);
            boolean var33 = var2.b(var73);
            boolean var34 = false;
            var2.a(var73, true);
            byte var35 = 0;
            byte var36 = 7;
            if (var33) {
               var35 = 0;
               var36 = 7;
            } else {
               byte var37 = 2;
               if (this.f != null && this.f[var73.a * var7 + var73.b] > 1) {
                  var37 = 1;
               }

               var35 = (byte)(var32 - var37);
               var36 = (byte)(var32 + var37);
            }

            for (byte var77 = var35; var77 <= var36; var77++) {
               var5.a(var73);
               byte var38 = var77;
               if (var38 > 7) {
                  var38 = (byte)(var38 - 8);
               }

               if (var38 < 0) {
                  var38 = (byte)(var38 + 8);
               }

               if (var38 == 0) {
                  var5.a++;
               }

               if (var38 == 1) {
                  var5.a++;
                  var5.b++;
               }

               if (var38 == 2) {
                  var5.b++;
               }

               if (var38 == 3) {
                  var5.b++;
                  var5.a--;
               }

               if (var38 == 4) {
                  var5.a--;
               }

               if (var38 == 5) {
                  var5.a--;
                  var5.b--;
               }

               if (var38 == 6) {
                  var5.b--;
               }

               if (var38 == 7) {
                  var5.b--;
                  var5.a++;
               }

               if (var5.a >= 0 && var5.a < var8 && var5.b >= 0 && var5.b < var7) {
                  int var39 = var5.a(this);
                  if (var39 != -1) {
                     int var40 = var5.a(this, var68);
                     if (!var2.c(var5)) {
                        int var41;
                        if (var5.a != var73.a && var5.b != var73.b) {
                           if (this.a(var5.a, var73.b) == -1 || this.a(var73.a, var5.b) == -1) {
                              continue;
                           }

                           var41 = var31 + 14 + var39 + 1;
                        } else {
                           var41 = var31 + 10 + var39 + 1;
                        }

                        if (var32 != var38 && !var33) {
                           var41 += b(var32, var38);
                        }

                        if (this.f != null) {
                           var41 += (4 - this.f[var5.a * var7 + var5.b]) * var3;
                        }

                        if (var4 > 0 && this.f != null) {
                           byte var42 = this.f[var5.a * var7 + var5.b];
                           if (var42 <= var4) {
                              var41 += 100;
                           }
                        }

                        if (var40 < this.i || var41 < var40) {
                           var2.a(var5, (byte)(var38 + 1));
                           var2.a(var5, false);
                           var5.a(this, var68, var41);
                           var29.a(var41 - this.i, var5.a, var5.b);
                        }
                     }
                  }
               }
            }
         }

         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            Log.d("RustedWarfare", "grid path finshed in :" + var66 + " ticks");
            long var70 = System.currentTimeMillis() - this.y;
            Log.d("RustedWarfare", "grid path done in:" + var70);
         }

         long var71 = System.currentTimeMillis();
         var2.c = var17;
         var2.d = var18;
         var1.b = var2;
         com.corrodinggames.rts.gameFramework.k.l.e = var1;
         this.z = com.corrodinggames.rts.gameFramework.l.V();
         if (com.corrodinggames.rts.gameFramework.k.l.a) {
            long var74 = this.z - this.y;
            Log.d("RustedWarfare", "path(" + var1.e + ") finished in:" + var74);
         }

         if (com.corrodinggames.rts.gameFramework.k.l.l && !com.corrodinggames.rts.gameFramework.l.B().bH) {
            Debug.stopMethodTracing();
            com.corrodinggames.rts.gameFramework.k.l.l = false;
         }
      }
   }

   static {
      t.add(new p((short)-9, (short)-9));
      t.add(new p((short)-9, (short)-9));
      t.add(new p((short)-9, (short)-9));
   }
}

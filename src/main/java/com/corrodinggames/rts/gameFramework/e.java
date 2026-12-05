package com.corrodinggames.rts.gameFramework;

import android.graphics.PointF;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;

public class e {
   public boolean a;
   public String b;
   public int c;
   public int d;
   public boolean e;
   public boolean f;
   public boolean g;
   public boolean h;
   public com.corrodinggames.rts.game.n i;
   public com.corrodinggames.rts.game.units.au j;
   public com.corrodinggames.rts.game.units.a.c k;
   public PointF l;
   public com.corrodinggames.rts.game.units.am m;
   public com.corrodinggames.rts.game.units.a n;
   private PointF z;
   public boolean o;
   public com.corrodinggames.rts.game.n p;
   public short q;
   public boolean r;
   public float s;
   public float t;
   public int u;
   private com.corrodinggames.rts.gameFramework.utility.m A;
   com.corrodinggames.rts.gameFramework.utility.m v;
   com.corrodinggames.rts.gameFramework.utility.m w;
   public boolean x;

   public strictfp e(c var1) {
      this.y = var1;
      this.e = false;
      this.f = false;
      this.g = false;
      this.h = false;
      this.k = com.corrodinggames.rts.game.units.a.s.i;
      this.o = false;
      this.A = new com.corrodinggames.rts.gameFramework.utility.m();
      this.v = new com.corrodinggames.rts.gameFramework.utility.m();
      this.w = new com.corrodinggames.rts.gameFramework.utility.m();
      this.x = false;
   }

   public strictfp boolean a() {
      for (d var2 : this.w) {
         if (var2.a.a() == null) {
            return false;
         }
      }

      return true;
   }

   public strictfp void b() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      this.x = true;
      ab var2 = var1.bV.c();

      for (com.corrodinggames.rts.game.units.y var4 : this.v) {
         var2.a.add(var4);
      }

      if (this.j != null) {
         float var15 = this.j.g();
         float var16 = this.j.h();
         if (this.j.d() != com.corrodinggames.rts.game.units.av.a
            && this.j.d() != com.corrodinggames.rts.game.units.av.h
            && this.j.d() != com.corrodinggames.rts.game.units.av.b) {
            return;
         }

         for (com.corrodinggames.rts.game.units.y var7 : var2.a(var15, var16, this.j.j)) {
            if (!var7.aK() && var7.I() && (!this.e || var7.ar() == null)) {
               float var8 = var15;
               float var9 = var16;
               int var10 = 0;
               if (this.j.d() == com.corrodinggames.rts.game.units.av.b) {
                  var10 = var7.q(this.j.i());
               }

               boolean var11 = true;
               d var12 = new d();
               var12.b = var7.eh;
               var12.c = var7.eo;
               var12.d = var7.ep;
               var12.e = var8;
               var12.f = var9;
               var12.g = var1.bx;
               var12.h = var7.h();
               boolean var13 = false;
               boolean var14 = false;
               var12.a = var7.a(var8, var9, var10, var11, var13, var14);
               var12.a.t = 120.0F;
               var12.a.s = var12.a.t;
               var12.a.u = true;
               this.w.add(var12);
            }
         }
      }
   }

   public strictfp com.corrodinggames.rts.game.n c() {
      return this.i;
   }

   public strictfp int d() {
      return this.A.size() + this.v.size();
   }

   public strictfp boolean e() {
      return com.corrodinggames.rts.game.units.a.s.c(this.k) ? false : this.d() == 0;
   }

   public strictfp synchronized e f() {
      try {
         com.corrodinggames.rts.gameFramework.j.as var1 = new com.corrodinggames.rts.gameFramework.j.as();
         this.a(var1);
         com.corrodinggames.rts.gameFramework.j.k var2 = new com.corrodinggames.rts.gameFramework.j.k(var1.d());
         e var3 = new e(this.y);
         var3.c = this.c;
         var3.a(var2);
         return var3;
      } catch (IOException var4) {
         throw new RuntimeException(var4);
      }
   }

   public strictfp void g() {
      if (this.j != null) {
         for (com.corrodinggames.rts.game.units.y var2 : this.v) {
            this.A.add(var2.eh);
         }

         this.v.clear();
         this.j.k();
      }
   }

   public strictfp synchronized void a(com.corrodinggames.rts.gameFramework.j.as var1) {
      var1.e("c");
      var1.c(this.i.k);
      var1.a(this.j != null);
      if (this.j != null) {
         this.j.a(var1);
      }

      var1.a(this.e);
      var1.a(this.g);
      var1.a(-1);
      var1.a(this.n);
      var1.a(this.z != null);
      if (this.z != null) {
         var1.a(this.z.a);
         var1.a(this.z.b);
      }

      var1.a(this.o);
      var1.a(this.v.size() + this.A.size());

      for (com.corrodinggames.rts.game.units.y var3 : this.v) {
         var1.a(var3.eh);
      }

      for (long var7 : this.A) {
         var1.a(var7);
      }

      var1.a(this.p != null);
      if (this.p != null) {
         var1.a(this.p);
      }

      var1.a(this.l != null);
      if (this.l != null) {
         var1.a(this.l.a);
         var1.a(this.l.b);
      }

      var1.a(this.m);
      var1.c(this.k.a());
      var1.a(this.f);
      var1.a(this.q);
      var1.a(this.r);
      if (this.r) {
         var1.c(0);
         var1.a(this.s);
         var1.a(this.t);
         var1.a(this.u);
      }

      var1.a(this.w.size());

      for (int var6 = 0; var6 < this.w.size(); var6++) {
         d var8 = (d)this.w.get(var6);
         var8.a(var1);
      }

      var1.a(this.h);
      var1.a("c");
   }

   public strictfp void a(com.corrodinggames.rts.gameFramework.j.k var1) {
      var1.b("c");
      this.i = com.corrodinggames.rts.game.n.k(var1.d());
      if (this.i == null) {
         throw new IOException("team==null");
      }

      boolean var2 = var1.e();
      if (var2) {
         this.j = new com.corrodinggames.rts.game.units.au();
         this.j.a(var1);
      }

      this.e = var1.e();
      this.g = var1.e();
      this.k = com.corrodinggames.rts.game.units.a.c.a(String.valueOf(var1.f()));
      this.n = (com.corrodinggames.rts.game.units.a)var1.b(com.corrodinggames.rts.game.units.a.class);
      boolean var3 = var1.e();
      if (var3) {
         this.z = new PointF();
         this.z.a = var1.g();
         this.z.b = var1.g();
      }

      this.o = var1.e();
      int var4 = var1.f();

      for (int var5 = 0; var5 < var4; var5++) {
         this.A.add(var1.n());
      }

      if (var1.b() >= 16) {
         this.p = null;
         if (var1.e()) {
            this.p = var1.s();
         }
      }

      if (var1.b() >= 29) {
         boolean var8 = var1.e();
         if (var8) {
            this.l = new PointF();
            this.l.a = var1.g();
            this.l.b = var1.g();
         }

         this.m = var1.o();
      }

      if (var1.b() >= 33) {
         this.k = com.corrodinggames.rts.game.units.a.c.a(var1.l());
      }

      if (var1.b() >= 37) {
         this.f = var1.e();
      }

      if (var1.b() >= 52) {
         this.q = var1.v();
      }

      if (var1.b() >= 53) {
         this.r = var1.e();
         if (this.r) {
            var1.d();
            this.s = var1.g();
            this.t = var1.g();
            this.u = var1.f();
         }

         int var9 = var1.f();
         this.w.clear();

         for (int var6 = 0; var6 < var9; var6++) {
            d var7 = new d();
            var7.a(var1);
            this.w.add(var7);
         }
      }

      if (var1.b() >= 80) {
         this.h = var1.e();
      }

      var1.d("c");
   }

   public strictfp void a(AbstractList var1) {
      for (com.corrodinggames.rts.game.units.y var3 : var1) {
         this.a(var3);
      }
   }

   public strictfp void a(com.corrodinggames.rts.game.units.y var1) {
      if (var1 == null) {
         throw new RuntimeException("unit cannot be null");
      }

      if (var1.bX != this.i) {
      }

      if (this.i.w) {
         if (var1.bX != this.i && com.corrodinggames.rts.gameFramework.l.B().bs != this.i) {
            com.corrodinggames.rts.gameFramework.l.b(
               "CommandController", "Warning AI: " + this.i.k + " gave an order to unit with team:" + var1.bX.k + " type:" + var1.r().i()
            );
            com.corrodinggames.rts.gameFramework.l.g("");
         }

         if (var1.cW()) {
            com.corrodinggames.rts.gameFramework.l.b(
               "CommandController", "Warning AI: " + this.i.k + " gave an order to unit with canNotBeGivenOrdersByPlayer: " + var1.r().i()
            );
         }
      }

      this.v.add(var1);
   }

   public strictfp void h() {
      this.o = true;
   }

   public strictfp void a(float var1, float var2) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.a(var1, var2);
   }

   public strictfp void b(float var1, float var2) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.b(var1, var2);
   }

   public strictfp void a(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.a(var1);
   }

   public strictfp void a(float var1, float var2, boolean var3) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.b(var1, var2);
      this.j.j = var3;
   }

   public strictfp void a(com.corrodinggames.rts.game.units.am var1, boolean var2) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.a(var1);
      this.j.j = var2;
   }

   public strictfp void a(float var1, float var2, com.corrodinggames.rts.game.units.as var3, int var4) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.a(var1, var2, var3, var4);
   }

   public strictfp void b(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.b(var1);
   }

   public strictfp void c(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.c(var1);
   }

   public strictfp void c(float var1, float var2) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.c(var1, var2);
   }

   public strictfp void d(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.f(var1);
   }

   public strictfp void e(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.g(var1);
   }

   public strictfp void f(com.corrodinggames.rts.game.units.am var1) {
      this.j = new com.corrodinggames.rts.game.units.au();
      this.j.h(var1);
   }

   public strictfp void a(com.corrodinggames.rts.game.units.a.c var1) {
      this.k = var1;
   }

   public strictfp void a(com.corrodinggames.rts.game.units.a.c var1, PointF var2, com.corrodinggames.rts.game.units.am var3) {
      this.k = var1;
      this.l = var2;
      this.m = var3;
   }

   public strictfp void a(com.corrodinggames.rts.game.units.a var1) {
      this.n = var1;
   }

   public strictfp void a(PointF var1) {
      this.z = var1;
   }

   public strictfp synchronized void i() {
      for (Long var2 : this.A) {
         com.corrodinggames.rts.game.units.y var3 = com.corrodinggames.rts.gameFramework.w.b(var2, true);
         if (var3 != null) {
            this.v.add(var3);
         }
      }

      this.A.clear();
      Iterator var4 = this.v.iterator();

      while (var4.hasNext()) {
         com.corrodinggames.rts.game.units.y var5 = (com.corrodinggames.rts.game.units.y)var4.next();
         if (var5.bV) {
            var4.remove();
         }
      }
   }

   public strictfp void j() {
      if (com.corrodinggames.rts.game.units.a.s.c(this.k)) {
         for (com.corrodinggames.rts.game.units.y var2 : this.v) {
            var2.b(var2.a(this.k), this.g);
         }
      }
   }

   public strictfp void k() {
      l var1 = com.corrodinggames.rts.gameFramework.l.B();
      if (!var1.cb.j() || this.a) {
         this.i();
         if (this.r) {
            if (this.s != 0.0F) {
               com.corrodinggames.rts.gameFramework.l.e("issueCommand: changeStepRate:" + this.s);
               var1.bX.a(this.s, "command");
            } else if (this.u != 0) {
               com.corrodinggames.rts.gameFramework.l.e("system action:" + this.u);
               if (this.u == 1) {
                  com.corrodinggames.rts.gameFramework.l.e("new DebugDesyncDetector");
                  com.corrodinggames.rts.game.units.g var18 = new com.corrodinggames.rts.game.units.g(false);
                  var18.b(com.corrodinggames.rts.game.n.i);
               } else if (this.u == 2) {
                  com.corrodinggames.rts.gameFramework.l.e("new DebugDesyncDetector (stress test)");
                  com.corrodinggames.rts.game.units.g var17 = new com.corrodinggames.rts.game.units.g(false);
                  var17.b(com.corrodinggames.rts.game.n.i);
                  var17.a = true;
               } else if (this.u == 100) {
                  com.corrodinggames.rts.gameFramework.l.e("team surrender");
                  if (this.i == null) {
                     com.corrodinggames.rts.gameFramework.l.e("team not found");
                  } else {
                     if (var1.bX.C) {
                        var1.bX.j("'" + this.i.v + "' has surrendered");
                     }

                     this.i.E = true;

                     for (com.corrodinggames.rts.game.units.am var26 : com.corrodinggames.rts.game.units.am.bE) {
                        if (var26.bX == this.i && var26 instanceof com.corrodinggames.rts.game.units.y) {
                           com.corrodinggames.rts.game.units.y var32 = (com.corrodinggames.rts.game.units.y)var26;
                           var32.c(false);
                        }
                     }
                  }
               } else if (this.u == 200) {
                  com.corrodinggames.rts.gameFramework.l.e("queue quick resync");
                  var1.bX.N = true;
               } else if (this.u == 5) {
                  com.corrodinggames.rts.gameFramework.l.e("system command spawn");
                  if (this.j != null && this.j.d() == com.corrodinggames.rts.game.units.av.c && this.j.a() != null) {
                     int var15 = this.j.b();
                     com.corrodinggames.rts.game.units.as var25 = this.j.a();
                     boolean var31 = false;
                     if (this.i != null && this.i == var1.bs && var1.bs.a(false, false) == 0) {
                        var31 = true;
                     }

                     com.corrodinggames.rts.game.units.am var37 = var25.a();
                     var37.eo = this.j.g();
                     var37.ep = this.j.h();
                     if (this.i != null) {
                        var37.f(this.i);
                     } else {
                        var37.f(com.corrodinggames.rts.game.n.i);
                     }

                     var37.B(null);
                     if (var15 != 1 && var37 instanceof com.corrodinggames.rts.game.units.y) {
                        ((com.corrodinggames.rts.game.units.y)var37).a(var15);
                     }

                     var37.cP();
                     if (var37 instanceof com.corrodinggames.rts.game.units.y) {
                        com.corrodinggames.rts.game.units.y var38 = (com.corrodinggames.rts.game.units.y)var37;
                        var38.br();
                        if (var37.bI()) {
                           var1.bU.a(var38);
                        }
                     }

                     com.corrodinggames.rts.game.n.c(var37);
                     if (var1.bs == var37.bX && var37.bX != com.corrodinggames.rts.game.n.i && !var37.u() && var31) {
                        var1.b(var37.eo, var37.ep);
                        var1.bS.j(var37);
                     }
                  } else {
                     com.corrodinggames.rts.gameFramework.l.e("system command spawn - failed");
                  }
               } else {
                  com.corrodinggames.rts.gameFramework.l.e("issueCommand: unknown system action:" + this.u);
               }
            } else {
               com.corrodinggames.rts.gameFramework.l.e("issueCommand: Null System action");
            }
         } else {
            if (this.p != null) {
               this.p.Y = System.currentTimeMillis();
               this.p.Z = var1.by;
            }

            if (this.p != null) {
               String var2 = null;
               com.corrodinggames.rts.game.units.y var3 = null;
               Iterator var4 = this.v.iterator();

               while (var4.hasNext()) {
                  com.corrodinggames.rts.game.units.y var5 = (com.corrodinggames.rts.game.units.y)var4.next();
                  if (var5.bX != this.p && !this.a(this.p, var5.bX)) {
                     if (var2 == null) {
                        var2 = "";
                     } else {
                        var2 = var2 + ", ";
                     }

                     if (var3 == null) {
                        var3 = var5;
                     }

                     var2 = var2 + var5.eh;
                     var4.remove();
                  } else if (var5.cW()) {
                     com.corrodinggames.rts.gameFramework.c.a("Warning unit: " + var5.eh + " has canNotBeGivenOrdersByPlayer set");
                     var4.remove();
                  }
               }

               if (var2 != null) {
                  com.corrodinggames.rts.gameFramework.j.ad.a("Player(" + this.p.k + ") " + this.p.v + " cannot control units: " + var2, true);
                  if (var3 != null) {
                     String var33 = "";
                     if (var3.bX != null) {
                        var33 = var33 + " targetUnitTeamId: " + var3.bX.k + " targetUnitTeamName: " + var3.bX.v;
                     }

                     com.corrodinggames.rts.gameFramework.c.a(var33);
                  }
               }
            }

            if (this.o) {
               for (com.corrodinggames.rts.game.units.y var19 : this.v) {
                  var19.az();
                  var19.R = null;
               }
            }

            if (this.j != null) {
               this.j.c();
               ab var14 = var1.bV.b();
               var14.g = this.w;

               for (int var23 = 0; var23 <= 1; var23++) {
                  boolean var29 = var23 == 1;

                  for (com.corrodinggames.rts.game.units.y var6 : this.v) {
                     if (var6.ae == var29) {
                        if (this.f) {
                           var6.aA();
                        } else if (!this.e) {
                           var6.az();
                        } else if (this.h && this.j != null) {
                           com.corrodinggames.rts.game.units.au var7 = var6.at();
                           if (var7 != null
                              && this.j.a(var7)
                              && (var7.d() == com.corrodinggames.rts.game.units.av.h || var7.d() == com.corrodinggames.rts.game.units.av.a)
                              && (this.j.d() == com.corrodinggames.rts.game.units.av.h || this.j.d() == com.corrodinggames.rts.game.units.av.a)) {
                              var6.au();
                           }
                        }
                     }
                  }
               }

               for (com.corrodinggames.rts.game.units.y var30 : this.v) {
                  if (!var30.a(this.j, com.corrodinggames.rts.gameFramework.c.e < 5)) {
                     String var35 = "";
                     if (this.p != null) {
                        var35 = "Player(" + this.p.k + ") " + this.p.v + ": ";
                     }

                     com.corrodinggames.rts.gameFramework.c.a(var35 + "isValidNewWaypoint==false on: " + var30.c());
                  } else {
                     com.corrodinggames.rts.game.units.au var36 = var30.d(this.j);
                     var14.a(var30, var36);
                     var30.a(var36);
                  }
               }

               var14.b();
            } else {
               if (com.corrodinggames.rts.game.units.a.s.c(this.k)) {
                  for (com.corrodinggames.rts.game.units.y var20 : this.v) {
                     com.corrodinggames.rts.game.units.a.s var27 = var20.a(this.k);
                     if (var27 == null) {
                        com.corrodinggames.rts.gameFramework.c.a("Could not find specialAction:" + this.k.a() + " on " + var20.r().i());
                     } else if (!var27.b(var20)) {
                        com.corrodinggames.rts.gameFramework.c.a(
                           "!isAvailable specialAction:" + this.k.a() + " on " + var20.r().i() + " (action being skipped)"
                        );
                        if (com.corrodinggames.rts.gameFramework.c.a) {
                           com.corrodinggames.rts.gameFramework.c.a("Command source:" + this.b);
                        }
                     } else {
                        var20.a(var27);
                        com.corrodinggames.rts.gameFramework.f.an.a(var20, var27);
                        var20.a(var27, this.g, this.l, this.m);
                     }
                  }

                  com.corrodinggames.rts.game.units.a.j var11 = com.corrodinggames.rts.game.units.a.j.a(this.k);
                  if (var11 != null) {
                     if (var1.bs == null || this.i == null) {
                        com.corrodinggames.rts.gameFramework.c.a("PingMapAction failed: game.playerTeam==null or this.team==null");
                     } else if (this.i.d(var1.bs)) {
                        var1.bS.a(this.l.a, this.l.b, this.i, var11);
                     }
                  }
               }

               if (this.n != null) {
                  for (com.corrodinggames.rts.game.units.y var21 : this.v) {
                     var21.P = this.n;
                  }
               }

               if (this.z != null) {
                  for (com.corrodinggames.rts.game.units.y var22 : this.v) {
                     if (var22 instanceof com.corrodinggames.rts.game.units.d.l) {
                        com.corrodinggames.rts.game.units.d.l var28 = (com.corrodinggames.rts.game.units.d.l)var22;
                        var28.a(this.z);
                     }
                  }
               }
            }
         }
      }
   }

   public strictfp boolean a(com.corrodinggames.rts.game.n var1, com.corrodinggames.rts.game.n var2) {
      if (var1 == null || var2 == null) {
         return false;
      } else {
         return !var2.d(var1) ? false : (this.q & 1 << var2.k) != 0;
      }
   }

   public strictfp boolean l() {
      this.q = 0;

      for (int var1 = 0; var1 < com.corrodinggames.rts.game.n.c; var1++) {
         com.corrodinggames.rts.game.n var2 = com.corrodinggames.rts.game.n.k(var1);
         if (var2 != null && var2.p()) {
            this.q = (short)(this.q | 1 << var1);
         }
      }

      l var4 = com.corrodinggames.rts.gameFramework.l.B();
      if (var4.c(true) < 127 && this.j != null && this.j.d() == com.corrodinggames.rts.game.units.av.c) {
         com.corrodinggames.rts.game.units.as var5 = this.j.a();
         if (var5 != null) {
            com.corrodinggames.rts.game.units.am var3 = com.corrodinggames.rts.game.units.am.a(var5);
            if (var3 != null && !(var3 instanceof com.corrodinggames.rts.game.units.y)) {
               com.corrodinggames.rts.gameFramework.l.e("Rejecting non OrderableUnit build order: " + var5.i());
               return false;
            }
         }
      }

      if (this.j != null && this.j.n) {
         com.corrodinggames.rts.gameFramework.l.e("Rejecting waypoint with addedByAction true");
         return false;
      } else {
         return true;
      }
   }
}

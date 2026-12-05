package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Properties;

public class ac {
   public static aj a = new al();
   public static ai b = new ai();
   public ad c;
   public ad d;
   public ad e;
   public ad f;
   public ad g;
   public ad h;
   public ad i;
   public ad j;
   public ad k;
   public ad l = this.a("Debug Left");
   public ad m = this.a("Debug Right");
   public ad n = this.b("Camera Up");
   public ad o = this.b("Camera Down");
   public ad p = this.b("Camera Left");
   public ad q = this.b("Camera Right");
   public ad r = this.b("Zoom In");
   public ad s = this.b("Zoom Out");
   public ad t = this.b("Send Chat");
   public ad u = this.b("Send Team Chat");
   public ad v = this.b("Ping Map");
   public ad w = this.b("Show Menu");
   public ad x = this.b("Save Game");
   public ad y = this.b("Deselect units");
   public ad z = this.b("Go to notification");
   public ad A = this.b("Select Whole Army");
   public ad B = this.b("Select Command Center");
   public ad C = this.b("Cycle Builders");
   public ad D = this.b("Cycle Extractors");
   public ad E = this.b("Cycle Upgradable Fabricators");
   public ad F = this.b("Cycle Land Factories");
   public ad G = this.b("Cycle Air Factories");
   public ad H = this.b("Next Music Track");
   public ae I = this.c("Game Speed (Single player)");
   public ad J = this.b("Slower");
   public ad K = this.b("Faster");
   public ad L = this.b("Pause Game");
   public ae M = this.c("Unit Actions");
   public ad N = this.b("Attack Move");
   public ad O = this.b("Stop");
   public ad P = this.b("Guard Unit");
   public ad Q = this.b("Patrol");
   public ad R = this.b("Reclaim");
   public ad S = this.b("Action - Upgrade");
   public ad T = this.b("Action - Set Rally");
   public ad U = this.a("Debug Editor");
   public ad V = this.a("Debug Pause");
   public ad W = this.a("Debug Slow");
   public ad X = this.a("Debug HideInterface");
   public ad Y = this.a("Debug HideInterface Temp");
   public ad Z = this.a("Debug InvincibleUnits");
   public ad aa = this.a("debugPrintSelectedUnit");
   public ad ab = this.a("debugDevModeSwitch");
   public ad ac = this.a("debugAIViewSwitch");
   public ad ad = this.a("debugMapSwitch");
   public ad ae = this.a("Debug Take Screenshot");
   public ad af = this.a("Debug Take Screenshot High");
   public ad[] ag;
   public ae ah;
   public ad[] ai;
   public ad[] aj;
   public ad[] ak;
   public ArrayList al;
   Properties am;
   int an;
   int ao;

   public ac() {
      this.n.a("UP").a("NUMPAD8");
      this.o.a("DOWN").a("NUMPAD2");
      this.p.a("LEFT").a("NUMPAD4");
      this.q.a("RIGHT").a("NUMPAD6");
      this.l.a("F5");
      this.m.a("F6");
      this.x.a("CTRL+S");
      this.t.a("ENTER").a("T");
      this.u.a("SHIFT+ENTER").a("Y");
      this.v.a("CTRL+M").a("CTRL+P");
      this.w.a("ESCAPE").a("F10");
      this.y.a("SPACE");
      this.z.a("CTRL+SPACE");
      this.A.a("CTRL+A");
      this.C.a("CTRL+B");
      this.D.a("CTRL+E");
      this.E.a("CTRL+F");
      this.F.a("CTRL+L");
      this.G.a("CTRL+K");
      this.B.a("CTRL+C");
      this.H.a("CTRL+N");
      this.N.a("A");
      this.L.a("BREAK");
      this.O.a("S");
      this.P.a("G");
      this.Q.a("P");
      this.S.a("U");
      this.T.a("R");
      this.U.a("CTRL+SHIFT+E");
      this.V.a("CTRL+SHIFT+P");
      this.W.a("CTRL+SHIFT+S");
      this.X.a("CTRL+SHIFT+H");
      this.Y.a("CTRL+H");
      this.Z.a("CTRL+SHIFT+I");
      this.aa.a("CTRL+SHIFT+L");
      this.ab.a("CTRL+SHIFT+D");
      this.ac.a("SHIFT+F3");
      this.ad.a("SHIFT+F4");
      this.ae.a("CTRL+SHIFT+ALT+S");
      this.af.a("CTRL+SHIFT+ALT+D");
      this.J.a("minus").a("NUMPADSUBTRACT");
      this.K.a("equals").a("NUMPADADD");
      int[] var1 = new int[]{54, 52, 31, 50, 30, 42, 41, 38, 39, 40, 37, 43};
      this.ag = new ad[10];

      for (int var2 = 0; var2 < this.ag.length; var2++) {
         this.ag[var2] = this.b("unit action " + (var2 + 1));
         this.ag[var2].c(var1[var2]);
      }

      this.ah = this.c("Unit Groups");
      this.ak = new ad[10];

      for (int var5 = 0; var5 < this.ak.length; var5++) {
         this.ak[var5] = this.b("create group " + (var5 + 1));
         int var3 = this.a(var5 == 9 ? 0 : var5 + 1);
         byte var4 = 1;
         this.ak[var5].a(var3, 0, var4, false);
      }

      this.ai = new ad[10];

      for (int var6 = 0; var6 < this.ai.length; var6++) {
         this.ai[var6] = this.b("select group " + (var6 + 1));
         int var8 = this.a(var6 == 9 ? 0 : var6 + 1);
         this.ai[var6].c(var8);
      }

      this.aj = new ad[10];

      for (int var7 = 0; var7 < this.aj.length; var7++) {
         this.aj[var7] = this.b("Add group to selection " + (var7 + 1));
         int var9 = this.a(var7 == 9 ? 0 : var7 + 1);
         byte var10 = 2;
         this.aj[var7].a(var9, 0, var10, false);
      }

      this.am = new Properties();
      this.an = 0;
      this.ao = 0;
   }

   public int a(int var1) {
      if (var1 >= 10) {
         throw new RuntimeException("number:" + var1 + " too high");
      } else {
         return var1 == 0 ? 7 : 8 + (var1 - 1);
      }
   }

   public ad a(String var1) {
      if (this.al == null) {
         this.al = new ArrayList();
      }

      ad var2 = new ad();
      var2.a = var1;
      var2.b = false;
      this.al.add(var2);
      return var2;
   }

   public ad b(String var1) {
      if (this.al == null) {
         this.al = new ArrayList();
      }

      ad var2 = new ad();
      var2.a = var1;
      var2.b = true;
      this.al.add(var2);
      return var2;
   }

   public ae c(String var1) {
      if (this.al == null) {
         this.al = new ArrayList();
      }

      ae var2 = new ae();
      var2.a = var1;
      var2.b = true;
      this.al.add(var2);
      return var2;
   }

   public void a(String var1, String var2) {
      var1 = var1.toLowerCase(Locale.ENGLISH).trim();
      ad var3 = null;

      for (ad var5 : this.al) {
         if (var5.a != null && var5.e().equals(var1)) {
            var3 = var5;
         }
      }

      if (var3 == null) {
         com.corrodinggames.rts.gameFramework.l.b("loadKey: could not find:" + var1);
      } else {
         String[] var8 = var2.split(",");

         for (int var9 = 0; var9 <= 1 && var9 < var8.length; var9++) {
            String var6 = var8[var9];
            if (!var6.equalsIgnoreCase("DEFAULT")) {
               var3.a(var6, var9);
               if (var3.c.size() > var9 && var3.c.get(var9) != null) {
                  ((af)var3.c.get(var9)).d = true;
               } else {
                  com.corrodinggames.rts.gameFramework.l.g("out of range");
               }
            }
         }
      }
   }

   public String a(ad var1) {
      String var2 = "";
      boolean var3 = true;

      for (af var5 : var1.c) {
         if (var3) {
            var3 = false;
         } else {
            var2 = var2 + ",";
         }

         if (var5.d) {
            if (var5.d()) {
               var2 = var2 + "CLEARED";
            } else {
               var2 = var2 + var5.c();
            }
         } else {
            var2 = var2 + "DEFAULT";
         }
      }

      return var2;
   }

   public boolean a(ad var1, int var2) {
      l var3 = com.corrodinggames.rts.gameFramework.l.B();
      af var4 = var1.a(var2);
      if (var4 == null) {
         return false;
      }

      ArrayList var5 = var3.bT.al;

      for (int var6 = 0; var6 < var5.size(); var6++) {
         ad var7 = (ad)var5.get(var6);
         if (var7 != var1) {
            for (af var9 : var7.c) {
               if (var4.a(var9)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void a() {
      this.c = this.a("shoot");
      this.d = this.a("move up");
      this.e = this.a("move down");
      this.f = this.a("move left");
      this.g = this.a("move right");
      this.h = this.a("aim up");
      this.i = this.a("aim down");
      this.j = this.a("aim left");
      this.k = this.a("aim right");
      byte var1 = 0;
      this.c.a(var1, "enter", -1);
      this.c.a(var1, "space", -1);
      this.d.a(var1, "w", -1);
      this.e.a(var1, "s", -1);
      this.f.a(var1, "a", -1);
      this.g.a(var1, "d", -1);
      this.h.a(var1, "UP", -1);
      this.i.a(var1, "DOWN", -1);
      this.j.a(var1, "LEFT", -1);
      this.k.a(var1, "RIGHT", -1);
      com.corrodinggames.rts.gameFramework.l.e("getControllerCount:" + b.a());
      byte var2 = 1;
      this.d.b(var1, var2, 0, true);
      this.e.b(var1, var2, 0, false);
      this.f.b(var1, var2, 1, true);
      this.g.b(var1, var2, 1, false);
      this.h.b(var1, var2, 2, true);
      this.i.b(var1, var2, 2, false);
      this.j.b(var1, var2, 3, true);
      this.k.b(var1, var2, 3, false);
      this.c.b(var1, var2, 4, true);
   }

   public void b() {
      if (b.a() != this.ao) {
         this.ao = b.a();
         com.corrodinggames.rts.gameFramework.l.e("Number of controllers changed, now:" + this.ao);
      }
   }

   public static int d(String var0) {
      return var0.equalsIgnoreCase("CLEARED") ? 0 : SlickToAndroidKeycodes.a(var0);
   }
}

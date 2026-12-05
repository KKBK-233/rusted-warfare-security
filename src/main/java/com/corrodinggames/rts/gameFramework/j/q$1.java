package com.corrodinggames.rts.gameFramework.j;

import java.io.BufferedReader;

class q$1 extends s {
   q$1(q var1, int var2, com.corrodinggames.rts.gameFramework.l var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   @Override
   void a(BufferedReader var1, int var2, String var3) {
      com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
      String var5 = var1.readLine();
      if (var5 != null && var5.contains("CORRODINGGAMES")) {
         com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var2 + ": Starting load");
         int var45 = 0;

         String var47;
         while ((var47 = var1.readLine()) != null) {
            String[] var49 = var47.split(",", -1);
            if (var49.length <= 21) {
               com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var2 + ": columns.length too short at:" + var49.length);
               com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var2 + ": short line is:" + var47);
            } else {
               String var9 = var49[0];
               String var10 = var49[1];
               String var11 = var49[2];
               String var12 = var49[3];
               String var13 = var49[4];
               String var14 = var49[5];
               String var15 = var49[6];
               String var16 = var49[7];
               String var17 = var49[8];
               String var18 = var49[9];
               String var19 = var49[10];
               String var20 = var49[11];
               String var21 = var49[12];
               String var22 = var49[13];
               String var23 = var49[15];
               String var24 = var49[16];
               String var25 = var49[17];
               String var26 = var49[18];
               String var27 = var49[19];
               String var28 = var49[20];
               String var29 = var49[21];
               String var30 = null;
               String var31 = null;
               if (var12 != null && var12.startsWith("url:") && Boolean.parseBoolean(var25)) {
                  var30 = var12.substring(4);
                  var31 = var10;
                  String var32 = var30 + ";" + var31;
                  String var33 = com.corrodinggames.rts.gameFramework.f.c(var32);
                  if (!var33.equals(var13)) {
                     com.corrodinggames.rts.gameFramework.l.e("Skipping " + var26);
                     continue;
                  }
               }

               if (var26 == null || var26.trim().length() == 0) {
                  var26 = var9;
               }

               try {
                  String var50 = var26;
                  synchronized (n.f) {
                     g var34 = n.c(var50);
                     var34.c = var12;
                     var34.d = var13;
                     var34.e = var30;
                     var34.f = var31;
                     var34.g = Integer.valueOf(var14);
                     var34.h = Boolean.parseBoolean(var15);
                     var34.m = Boolean.parseBoolean(var17);
                     var34.j = var11;

                     try {
                        var34.l = Integer.parseInt(var34.j);
                     } catch (NumberFormatException var41) {
                        com.corrodinggames.rts.gameFramework.l.b("game_version_int:" + var41.getMessage());
                     }

                     var34.n = var16;
                     var34.q = var18;
                     var34.r = var19;
                     var34.s = var20;
                     var34.k = var21;
                     var34.a = Boolean.parseBoolean(var22);
                     var34.t = var23;
                     var34.u = var24;
                     var34.y = Boolean.parseBoolean(var27);
                     if ("".equals(var28)) {
                        var28 = null;
                     }

                     var34.z = var28;
                     if (!var29.trim().equals("")) {
                        var34.A = Integer.valueOf(var29);
                     }

                     try {
                        var34.v = Integer.parseInt(var34.t);
                     } catch (NumberFormatException var40) {
                        com.corrodinggames.rts.gameFramework.l.b("game_player_count_int:" + var40.getMessage());
                     }

                     try {
                        var34.w = Integer.parseInt(var34.u);
                     } catch (NumberFormatException var39) {
                        com.corrodinggames.rts.gameFramework.l.b("game_max_player_count_int:" + var39.getMessage());
                     }

                     var34.x = Boolean.parseBoolean(var25);
                     if (var34.p < this.a) {
                        var34.p = this.a;
                     }

                     if (n.b(var34.b) == null) {
                        var4.bX.bi.add(var34);
                     }

                     var45++;
                  }
               } catch (NumberFormatException var43) {
                  com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var2 + ": failed to load server");
                  var43.printStackTrace();
               }
            }
         }

         com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", "[" + var2 + "]: Found " + var45 + " servers");
         if (var45 == 0) {
            try {
               Thread.sleep(2000L);
            } catch (InterruptedException var38) {
               var38.printStackTrace();
            }
         }

         this.e = true;
         this.c.a.run();

         try {
            Thread.sleep(2000L);
         } catch (InterruptedException var37) {
            var37.printStackTrace();
         }

         n.a(this.a, var2);
         com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var2 + ": Completed load from master server without error");
      } else {
         String var6 = var2 + ": Unknown header from the master server: '" + com.corrodinggames.rts.gameFramework.f.a(var5, 30) + "'";
         com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", var6);
         this.d = var6;

         try {
            String var7 = "";
            var7 = var7 + var5 + "\n";
            com.corrodinggames.rts.gameFramework.l.e("----------- Full response ----------");
            com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", "line:" + var5);
            String var8 = "";

            while ((var8 = var1.readLine()) != null) {
               com.corrodinggames.rts.gameFramework.l.b("LoadFromMasterServer", "line:" + var8);
               var7 = var7 + var8 + "\n";
            }

            com.corrodinggames.rts.gameFramework.l.e("------------------------------------");
            n.g = var7;
         } catch (Exception var44) {
            var44.printStackTrace();
         }
      }
   }

   @Override
   void a() {
      if (!this.e) {
         this.b.bX.bh = this.d;
         this.c.a.run();
      }
   }
}

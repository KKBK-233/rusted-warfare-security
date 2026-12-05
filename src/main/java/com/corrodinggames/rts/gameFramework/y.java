package com.corrodinggames.rts.gameFramework;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;

public class y {
   public static boolean a = false;
   final boolean b;
   int c;
   int d;

   public strictfp y() {
      if (!l.as) {
      }

      this.b = false;
      this.c = -9999;
      this.d = -9999;
   }

   public strictfp File a(String var1, boolean var2) {
      return a(var1, "saves/", var2);
   }

   public static strictfp File a(String var0, String var1, boolean var2) {
      return com.corrodinggames.rts.gameFramework.e.a.a(var0, var1, var2);
   }

   public strictfp void b(String var1, boolean var2) {
      l var3 = l.B();
      String var4 = var1;
      if (var4 != null && !var4.endsWith(".rwsave")) {
         var4 = var4 + ".rwsave";
      }

      String var5 = "SD card";
      File var6 = null;
      boolean var7 = false;

      try {
         var6 = this.a(var4 + ".tmp", true);
         if (var6.exists()) {
            var6 = this.a(var4 + ".tmp2", true);
         }

         File var8 = this.a(var4, true);
         var5 = var8.getAbsolutePath();
         l.e("Saving game to: " + var5);
         OutputStream var28 = com.corrodinggames.rts.gameFramework.e.a.a(var6, false);
         BufferedOutputStream var29 = new BufferedOutputStream(var28);
         if (!a) {
            DataOutputStream var11 = new DataOutputStream(var29);
            com.corrodinggames.rts.gameFramework.j.as var12 = new com.corrodinggames.rts.gameFramework.j.as(var11);

            try {
               this.a(var12);
            } finally {
               var11.close();
               var29.close();
               var28.close();
            }
         } else {
            PrintStream var30 = new PrintStream(var29);
            com.corrodinggames.rts.gameFramework.j.aw var33 = new com.corrodinggames.rts.gameFramework.j.aw(var30);

            try {
               this.a(var33);
            } finally {
               var30.close();
               var29.close();
               var28.close();
            }

            l.n("DEBUG plain text save created");
         }

         if (var2 && l.at() && com.corrodinggames.rts.gameFramework.e.a.i(var8.getAbsolutePath())) {
            l.e("Autosave file already exists: " + var8.getAbsolutePath());
            boolean var31 = com.corrodinggames.rts.gameFramework.e.a.b(var8);
            if (!var31) {
               l.e("Old autosave failed to delete");
            }
         }

         l.e("Finished writing save, renaming to final filename");
         boolean var32 = com.corrodinggames.rts.gameFramework.e.a.b(var6, var8);
         if (!var32) {
            l.e("Failed to rename to final file");
            throw new IOException("Failed to rename to final file. Check file permissions of storage.");
         }

         com.corrodinggames.rts.gameFramework.e.a.c(var8);
         var7 = true;
      } catch (Exception var25) {
         if (var2) {
            l.e("Auto save failed: " + var25.getMessage());
            return;
         }

         var25.printStackTrace();
         String var27 = f.b(var25);
         String var10 = "Error saving game, please check permissions, disk space, etc. (" + var27 + ")";
         var3.a(var10, 1);
         if (var6 != null && com.corrodinggames.rts.gameFramework.e.a.i(var6.getAbsolutePath())) {
            l.e("saveGame: Removing temp save file after crash");
            com.corrodinggames.rts.gameFramework.e.a.b(var6);
         }
      } catch (OutOfMemoryError var26) {
         var26.printStackTrace();
         String var9 = "Error. Run out of memory error while saving game to " + var5 + ".";
         var3.a(var9, 1);
         if (var6 != null && com.corrodinggames.rts.gameFramework.e.a.i(var6.getAbsolutePath())) {
            l.e("saveGame: Removing temp save file after crash");
            com.corrodinggames.rts.gameFramework.e.a.b(var6);
         }
      }

      if (var7) {
         if (var2) {
            var3.bS.i.a("Auto Saved", 1000);
         } else {
            var3.bS.h.a(null, "Game saved");
         }
      }
   }

   public strictfp void a(com.corrodinggames.rts.gameFramework.j.as var1) {
      l var2 = l.B();
      long var3 = System.currentTimeMillis();
      l.b("GameSaver", "saveCurrentMap took:" + (System.currentTimeMillis() - var3));
      long var5 = System.currentTimeMillis();

      try {
         var1.c("rustedWarfareSave");
         int var7 = var2.c(true);
         var1.a(var7);
         var1.a(96);
         var1.a(var2.ar);
         var1.a("saveCompression", true);
         var1.e("customUnitsBlock");
         com.corrodinggames.rts.game.units.custom.l.a(var1);
         var1.a("customUnitsBlock");
         var1.e("gameSetup");
         boolean var8 = var2.bX.B || var2.bX.F;
         var1.a(var2.bX.B);
         var1.a(var2.bX.F);
         var1.a(var8);
         if (var8) {
            var2.bX.a(var1);
         }

         var1.a("gameSetup");
         var1.c(var2.dl);
         boolean var9 = var2.dm != null;
         var1.a(var9);
         if (var9) {
            l.e("Writing remote map steam into save");
            var1.a(var2.dm);
         }

         var1.a(var2.by);
         var1.a(var2.cy + var2.cI);
         var1.a(var2.cz + var2.cJ);
         var1.a(var2.cV);
         var1.a(var2.bV.a);
         var1.a(0);
         var1.e();
         var2.bL.a(var1);
         var1.a(var2.bv);
         var1.a(var2.bL.E);
         var1.a(var2.bL.F);
         var1.a(var2.bL.G);
         var1.a(var2.ce != null);
         if (var2.ce != null) {
            var2.ce.a(var1);
         }

         var1.e();
         int var10 = -1;
         if (var2.bs != null) {
            var10 = var2.bs.k;
         }

         var1.a(var10);
         var1.a(com.corrodinggames.rts.game.n.c);

         for (int var11 = 0; var11 < com.corrodinggames.rts.game.n.c; var11++) {
            com.corrodinggames.rts.game.n var12 = com.corrodinggames.rts.game.n.k(var11);
            var1.a(var12 instanceof com.corrodinggames.rts.game.a.a);
            var1.a(var12 instanceof com.corrodinggames.rts.game.c);
            var1.a(var12 != null);
            if (var12 != null) {
               var12.b(var1);
            }
         }

         if (!var2.bS.e) {
         }

         var1.d("Section: unit shells");
         var1.a(w.er.size());

         for (w var19 : w.er) {
            if (var19 == null) {
               throw new RuntimeException("Found null in fastGameObjectList");
            }

            if (var19 instanceof com.corrodinggames.rts.game.units.am) {
               com.corrodinggames.rts.game.units.am var13 = (com.corrodinggames.rts.game.units.am)var19;
               if (var13.r() instanceof com.corrodinggames.rts.game.units.ar) {
                  var1.c(1);
                  var1.a((com.corrodinggames.rts.game.units.ar)var13.r());
               } else {
                  if (!(var13.r() instanceof com.corrodinggames.rts.game.units.custom.l)) {
                     throw new IOException("Unhandled getUnitType on save:" + var13.r().getClass().toString());
                  }

                  var1.c(3);
                  String var14 = ((com.corrodinggames.rts.game.units.custom.l)var13.r()).M;
                  var1.c(var14);
               }
            } else {
               var1.c(2);
               if (var19 instanceof com.corrodinggames.rts.game.l) {
                  var1.c(1);
               } else if (var19 instanceof com.corrodinggames.rts.game.f) {
                  var1.c(2);
               } else {
                  if (!(var19 instanceof com.corrodinggames.rts.gameFramework.d.f)) {
                     String var22 = null;
                     if (var19.getClass() != null) {
                        var22 = var19.getClass().toString();
                     }

                     throw new IOException("Unhandled class on save: " + var22);
                  }

                  var1.c(3);
               }
            }

            var1.a(var19.eh);
         }

         var1.d("Section: CurrentUnitId");
         var1.a(var2.bX.z());
         var2.bV.a(var1);
         var2.bS.a(var1);
         var2.bY.a(var1);

         for (int var17 = 0; var17 < com.corrodinggames.rts.game.n.c; var17++) {
            com.corrodinggames.rts.game.n var20 = com.corrodinggames.rts.game.n.k(var17);
            if (var20 != null) {
               var20.a(var1);
            }
         }

         var1.e();

         for (w var21 : w.er) {
            if (var1.f()) {
               String var23 = var21.getClass().getSimpleName();
               if (var21 instanceof com.corrodinggames.rts.game.units.am) {
                  var23 = ((com.corrodinggames.rts.game.units.am)var21).r().i();
               }

               var1.d("Saving unit:" + var23 + " (id" + var21.eh + ")");
            }

            var21.a(var1);
            var1.e();
         }

         var1.a("saveCompression");
         var1.e();
         var1.c("<SAVE END>");
      } catch (IOException var15) {
         var15.printStackTrace();
         throw var15;
      }

      l.b("GameSaver", "saveGame took:" + (System.currentTimeMillis() - var5));
   }

   public strictfp String a(String var1) {
      if (var1 == null) {
         return null;
      } else if (var1.equals("maps/normal/l010;mission_1__-__Dividing_River.tmx")) {
         return "maps/normal/l010;[demo]mission_1__-__Dividing_River.tmx";
      } else {
         return var1.equals("maps/normal/l030;mission_3__-__Crossfire.tmx") ? "maps/normal/l030;[demo]mission_3__-__Crossfire.tmx" : var1;
      }
   }

   public strictfp boolean c(String var1, boolean var2) {
      l var3 = l.B();

      try {
         File var4 = this.a(var1, false);
         if (var4.isDirectory()) {
            var3.a("Could not load, is a directory", 1);
            return false;
         }

         com.corrodinggames.rts.gameFramework.utility.j var5 = com.corrodinggames.rts.gameFramework.e.a.k(var4.getAbsolutePath());
         if (var5 == null) {
            var3.a("Could not load, failed to open: " + com.corrodinggames.rts.gameFramework.e.a.d(var4.getAbsolutePath()), 1);
            return false;
         }

         BufferedInputStream var6 = new BufferedInputStream(var5);
         DataInputStream var7 = new DataInputStream(var6);
         com.corrodinggames.rts.gameFramework.j.k var8 = new com.corrodinggames.rts.gameFramework.j.k(var7);

         try {
            return this.a(var8, var2, false, false);
         } finally {
            var7.close();
            var6.close();
            var5.close();
         }
      } catch (Exception var14) {
         throw new RuntimeException(var14);
      }
   }

   public strictfp void a(String var1, com.corrodinggames.rts.gameFramework.j.as var2) {
      File var3 = this.a(var1, false);
      if (var3 == null) {
         throw new IOException("Failed to get game save: " + var1);
      }

      var2.a(var3);
   }

   public strictfp synchronized boolean a(com.corrodinggames.rts.gameFramework.j.k var1, boolean var2, boolean var3, boolean var4) {
      l var5 = l.B();

      try {
         br var6 = var5.cd;
         if (this.b) {
            var6.a(bs.y);
         }

         ArrayList var41 = null;
         if (var4) {
            var41 = new ArrayList();

            for (com.corrodinggames.rts.game.units.am var44 : var5.bS.bZ) {
               var41.add(var44.eh);
            }
         }

         String var43;
         try {
            var43 = var1.l();
         } catch (EOFException var37) {
            var37.printStackTrace();
            String var47 = "Failed to load save. (End of file trying to read header)";
            l.b(var47);
            var5.a(var47, 1);
            return false;
         } catch (IOException var38) {
            var38.printStackTrace();
            String var10 = "Failed to load save. (Failed to read header: " + var38.getMessage() + ")";
            l.b(var10);
            var5.a(var10, 1);
            return false;
         }

         if (!var43.equals("rustedWarfareSave")) {
            l.b("Map Load: Header is not correct:" + var43.substring(0, Math.min(var43.length(), 50)));
            String var46 = "Failed to load save. (Could not find correct header)";
            if (var43.equals("rustedWarfareReplay")) {
               var46 = "Failed to load save. (This file appears to be a replay file, not a save file)";
            }

            l.b(var46);
            var5.a(var46, 1);
            return false;
         } else {
            var1.f();
            int var45 = var1.f();
            l.b("gameSaver", "Loading save from version: " + var45);
            var1.a(var45);
            if (var45 > 96) {
               var5.a("Cannot load: This save was made with a newer game", 1);
               return false;
            }

            if (var45 >= 5) {
               var1.e();
            }

            if (var45 >= 23) {
               var6.a(bs.B);
               var1.a("saveCompression", true);
               var6.b(bs.B);
            }

            if (var45 >= 54) {
               var1.b("customUnitsBlock");
               if (var5.cb.j() && !var4) {
                  l.e("Loading mods from replay");

                  try {
                     com.corrodinggames.rts.game.units.custom.l.a(var1);
                     com.corrodinggames.rts.game.units.custom.ag.d();
                  } catch (com.corrodinggames.rts.game.units.custom.bd var36) {
                     l.e("Replay load: Missing unit:" + var36.getMessage() + " d:" + var36.b);
                     var5.i(var36.getMessage() + ", this is likely to cause the replay to desync (reverting to default units & mods)");
                     com.corrodinggames.rts.game.units.custom.ag.b(true);
                  }
               }

               var1.d("customUnitsBlock");
            }

            Integer var48 = null;
            Integer var11 = null;
            if (var5.cb.j() && var4) {
               var48 = var5.bB;
               var11 = var5.bC;
            }

            if (var45 >= 56) {
               var1.b("gameSetup");
               boolean var12 = var1.e();
               boolean var13 = var12;
               boolean var14 = false;
               if (var45 >= 94) {
                  var14 = var1.e();
                  var13 = var1.e();
               }

               boolean var15 = var5.cb.j() || !var5.bX.B;
               if (var15 && !var4 && var13) {
                  l.e("Using game rules from save");
                  var5.cb.O = true;
                  var5.bX.a(var1);
                  var48 = var5.bB;
                  var11 = var5.bC;
                  if ((var12 || var14) && !var5.bX.F && !var5.bX.B && !var5.cb.j()) {
                     l.e("Enabling use of singlePlayer rules from saved game.");
                     var5.bX.F = true;
                  }
               }

               var1.d("gameSetup");
            }

            var5.dm = null;
            String var50 = var1.l();
            var50 = com.corrodinggames.rts.gameFramework.e.a.o(var50);
            var5.dl = this.a(var50);
            boolean var52 = false;
            if (var45 >= 72) {
               var52 = var1.e();
               if (var52) {
                  l.e("Reading remote map stream");
                  var5.dm = var1.u();
               }
            }

            if (var5.bX.B && !var5.bX.C && var4 && var5.bX.aB != null && !var52) {
               var5.dl = "";
               var5.dm = var5.bX.aB;
            }

            var6.a(bs.z);
            if (var4) {
               var5.a(true, true, s.c);
               if (l.at()) {
                  var5.dv = true;
               }
            } else {
               var5.a(true, s.c);
            }

            if (!var5.bL.W) {
               l.e("Not loading save because map failed to load");
               return false;
            }

            if (var48 != null) {
               var5.bB = var48;
            }

            if (var11 != null) {
               var11 = var5.bC;
            }

            synchronized (var5) {
               var6.b(bs.z);
               var5.by = var1.f();
               float var53 = var1.g();
               float var16 = var1.g();
               float var17 = var1.g();
               if (!var4) {
                  var5.b(var53, var16);
                  var5.cV = var17;
               }

               if (var45 >= 18) {
                  var5.bV.a = var1.f();
               }

               var1.f();
               if (var45 >= 19) {
                  var1.a("end of setup");
               }

               var5.bL.a(var1);
               if (var45 >= 86) {
                  boolean var18 = var1.e();
                  boolean var19 = var1.e();
                  boolean var20 = var1.e();
                  boolean var21 = var1.e();
                  if (!var2 && !var18) {
                     var5.bL.E = var19;
                     var5.bL.F = var20;
                     var5.bL.G = var21;
                  }
               }

               boolean var54 = var1.e();
               if (var54) {
                  if (var5.ce == null) {
                     l.b("gameSaver", "making new mission engine on load, this shouldn't happen");
                     var5.ce = new com.corrodinggames.rts.gameFramework.n.f();
                     var5.ce.a(false);
                  }

                  var5.ce.a(var1);
               }

               if (var45 >= 19) {
                  var1.a("start of teams");
               }

               l.b("gameSaver", "loading teams");
               com.corrodinggames.rts.game.n[] var55 = new com.corrodinggames.rts.game.n[com.corrodinggames.rts.game.n.e];
               int var56 = -1;
               if (var45 >= 36) {
                  var56 = var1.f();
               }

               int var57 = 8;
               if (var45 >= 49) {
                  var57 = var1.f();
                  com.corrodinggames.rts.game.n.b(var57, false);

                  for (int var22 = 0; var22 < com.corrodinggames.rts.game.n.c; var22++) {
                     if (var22 >= var57 && !var2) {
                        com.corrodinggames.rts.game.n var23 = com.corrodinggames.rts.game.n.k(var22);
                        if (var23 != null) {
                           var23.I();
                        }
                     }
                  }
               }

               for (int var58 = 0; var58 < var57; var58++) {
                  com.corrodinggames.rts.game.n var60 = com.corrodinggames.rts.game.n.k(var58);
                  com.corrodinggames.rts.game.n var24 = var60;
                  boolean var25 = var1.e();
                  boolean var26 = false;
                  if (var45 >= 7) {
                     var26 = var1.e();
                  }

                  boolean var27 = var1.e();
                  if (var27) {
                     if (var25) {
                        if (var60 == null || !(var60 instanceof com.corrodinggames.rts.game.a.a)) {
                           if (var2 && !var4 && var60 != null) {
                              l.b("Would replace team:" + var58 + " with AI, writing to dummy AI");
                              var60 = new com.corrodinggames.rts.game.a.a(var58, false);
                              var55[var58] = var60;
                           } else {
                              if (var4) {
                                 l.b("Adding new AI " + var58 + " on resync");
                              }

                              var60 = new com.corrodinggames.rts.game.a.a(var58);
                           }
                        }
                     } else if (var26) {
                        if (var60 == null || !(var60 instanceof com.corrodinggames.rts.game.c)) {
                           if (var2) {
                              l.b("Replacing team:" + var58 + " with NetworkedPlayer");
                           }

                           var60 = new com.corrodinggames.rts.game.c(var58);
                        }
                     } else if (var60 == null || !(var60 instanceof com.corrodinggames.rts.game.e)) {
                        if (var2) {
                           l.b("Replacing team:" + var58 + " with Player");
                           if (var60 != null) {
                              var60.c("Existing");
                           }
                        }

                        var60 = new com.corrodinggames.rts.game.e(var58);
                     }

                     Integer var28 = var60.z;
                     if (var45 >= 2) {
                        var60.b(var1);
                     } else {
                        var60.c(var1);
                     }

                     if (!var4) {
                        var60.i();
                        if (var2) {
                           var60.z = var28;
                           var60.c("networkLoad aiDifficultyOverride=" + var28);
                           var5.bX.a(var60);
                           var5.bX.b(var60);
                        }

                        if (var24 != null && var60 != var24) {
                           var24.c("Transfering team stats");
                           var24.o = var60.o;
                           var24.V().a(var60.V());
                        }
                     }
                  } else if (var2 && !var5.cb.j()) {
                     l.b("GameSaver: Would normally remove team:" + var58 + "");
                     var55[var58] = com.corrodinggames.rts.game.n.g;
                  } else {
                     com.corrodinggames.rts.game.n var84 = com.corrodinggames.rts.game.n.k(var58);
                     if (var84 != null) {
                        var84.I();
                     }
                  }
               }

               boolean var59 = false;
               boolean var61 = false;
               var5.bX.aq();
               if (var5.cb.j()) {
                  var5.bs = com.corrodinggames.rts.game.n.i;
               } else if (var5.bX.B) {
                  if (var5.bX.z != null) {
                     int var63 = var5.bX.z.k;
                     if (var63 != -3) {
                        com.corrodinggames.rts.game.n var68 = com.corrodinggames.rts.game.n.k(var63);
                        if (var68 == null) {
                           throw new RuntimeException("GameSaver: Cannot relink player team: " + var63);
                        }

                        var5.bs = var68;
                     }
                  }
               } else if (var56 != -1 && var56 != -3) {
                  var5.bs = com.corrodinggames.rts.game.n.k(var56);
               } else {
                  for (int var64 = 0; var64 < com.corrodinggames.rts.game.n.c; var64++) {
                     if (com.corrodinggames.rts.game.n.k(var64) instanceof com.corrodinggames.rts.game.e) {
                        var5.bs = com.corrodinggames.rts.game.n.k(var64);
                     }
                  }
               }

               for (w var72 : w.dK()) {
                  var72.a();
               }

               if (var5.aa()) {
                  for (w var73 : w.dK()) {
                     if (var73.eh == 0L) {
                        if (var73 instanceof com.corrodinggames.rts.game.units.am) {
                           l.e("object: " + ((com.corrodinggames.rts.game.units.am)var73).c());
                        }

                        throw new RuntimeException("GameLoad preload: Found object in list with id:0");
                     }
                  }
               }

               boolean var67 = false;
               int var71 = var1.f();

               for (int var74 = 0; var74 < var71; var74++) {
                  com.corrodinggames.rts.game.units.h var78 = null;
                  byte var85 = var1.d();
                  if (var85 == 1) {
                     com.corrodinggames.rts.game.units.ar var29 = (com.corrodinggames.rts.game.units.ar)var1.b(com.corrodinggames.rts.game.units.ar.class);
                     if (var29 == com.corrodinggames.rts.game.units.ar.Y) {
                        if (!var5.cb.j() && !var5.bv) {
                           l.e("Creating DebugEditorBuilder for load");
                           var78 = new com.corrodinggames.rts.game.units.h(false);
                           var59 = true;
                        } else {
                           l.e("Creating DebugEditorBuilder for replay");
                           var78 = new com.corrodinggames.rts.game.units.h(false);
                           com.corrodinggames.rts.game.units.h var30 = var5.bS.i();
                           if (var30 == null || var30.ej) {
                              l.e("Relinking editor");
                              var5.bS.a(var78);
                           }
                        }
                     } else {
                        var78 = var29.a();
                     }
                  } else if (var85 == 3) {
                     String var90 = var1.l();
                     com.corrodinggames.rts.game.units.custom.l var99 = com.corrodinggames.rts.game.units.custom.l.n(var90);
                     if (var99 == null) {
                        String var31 = "Could not find custom unit:" + var90;
                        l.e(var31);
                        if (!var67) {
                           var67 = true;
                           com.corrodinggames.rts.gameFramework.j.ad.g(var31);
                        }

                        var99 = com.corrodinggames.rts.game.units.custom.l.b;
                        if (var99 == null) {
                           throw new RuntimeException("Could not find custom unit:" + var90 + " and missingPlaceHolder is null");
                        }
                     }

                     com.corrodinggames.rts.game.units.as var107 = com.corrodinggames.rts.game.units.custom.l.c(var99);
                     if (var107 != null) {
                        if (var107 instanceof com.corrodinggames.rts.game.units.custom.l) {
                           var99 = (com.corrodinggames.rts.game.units.custom.l)var107;
                        } else {
                           l.b("replacement not a custom unit:" + var107.i());
                        }
                     }

                     var78 = var99.a();
                  } else {
                     if (var85 != 2) {
                        throw new IOException("Unhandled basic type on load:" + var85);
                     }

                     byte var91 = var1.d();
                     if (var91 == 1) {
                        var78 = new com.corrodinggames.rts.game.l();
                     } else if (var91 == 2) {
                        var78 = new com.corrodinggames.rts.game.f(false);
                     } else {
                        if (var91 != 3) {
                           throw new IOException("Unhandled gameType on load:" + var91);
                        }

                        var78 = new com.corrodinggames.rts.gameFramework.d.f(var5.bR);
                     }
                  }

                  var78.eh = var1.i();
                  if (var78.eh == 0L) {
                     l.b("GameSaver: Adding object with id==0");
                     if (var78 instanceof com.corrodinggames.rts.game.units.am) {
                        l.b(var78.cC());
                     }

                     var61 = true;
                  }

                  w.dL();
               }

               if (var45 >= 3) {
                  long var75 = var1.i();
                  if (var75 <= 0L) {
                     l.a("GameLoad: Trying to set next unit id <= 0: " + var75);
                     var75 = 100000L;
                  }

                  var5.bX.a(var75);
               } else {
                  var5.bX.a(100000L);
               }

               if (var45 >= 24) {
                  var5.bV.a(var1);
               }

               if (var45 >= 4) {
                  var5.bS.a(var1, var4);
               }

               if (var45 >= 57) {
                  var5.bY.a(var1, var4);
               }

               if (var45 >= 7) {
                  for (int var76 = 0; var76 < var57; var76++) {
                     com.corrodinggames.rts.game.n var80 = com.corrodinggames.rts.game.n.k(var76);
                     if (var55[var76] != null) {
                        var80 = var55[var76];
                        if (var80 == com.corrodinggames.rts.game.n.g) {
                           var80 = null;
                        }
                     }

                     if (var80 != null) {
                        Integer var86 = var80.z;
                        var80.c(var1);
                        if (!var4) {
                           if (var2) {
                              var80.z = var86;
                              var80.c("networkLoad2 aiDifficultyOverride=" + var86);
                           }

                           var5.bX.a(var80);
                           var5.bX.b(var80);
                        }
                     }
                  }
               } else if (var45 >= 2) {
               }

               if (var45 >= 10) {
                  var1.a("Pre-unit data");
               }

               var6.a(bs.A);
               com.corrodinggames.rts.gameFramework.utility.o var77 = w.dK();
               l.b("gameSaver", "Loading unit data for " + var77.size() + " objects.");

               for (w var87 : var77) {
                  var87.a(var1);
                  if (var45 >= 10) {
                     var1.a("post unit: " + var87.getClass().toString() + " with id:" + var87.eh);
                  }
               }

               l.b("gameSaver", "Loading unit data done.");
               var6.b(bs.A);
               if (var59) {
                  for (w var92 : w.dK()) {
                     if (var92 instanceof com.corrodinggames.rts.game.units.am) {
                        com.corrodinggames.rts.game.units.am var100 = (com.corrodinggames.rts.game.units.am)var92;
                        if (!var5.cb.j() && !var5.bv && var100.r() == com.corrodinggames.rts.game.units.ar.Y) {
                           var100.ci();
                        }
                     }
                  }
               }

               if (var45 >= 23) {
                  var1.d("saveCompression");
               }

               if (var45 >= 19) {
                  var1.a("End of Save");
                  var1.l();
               }

               l.b("gameSaver", "Checking for ID overlaps");
               int var83 = 0;
               boolean var89 = true;
               if (var89) {
                  w[] var93 = w.er.a();
                  int var101 = w.er.size();

                  for (int var108 = 0; var108 < var101; var108++) {
                     w var32 = var93[var108];
                     if (var32.eh == 0L) {
                        l.b("GameSaver: Fixing object with zero id.");
                        var32.eh = var5.bX.y();
                     }

                     for (int var33 = var108 + 1; var33 < var101; var33++) {
                        w var34 = var93[var33];
                        if (var32 != var34 && var32.eh == var34.eh) {
                           var83++;
                           var34.eh = var5.bX.y();
                        }
                     }
                  }
               }

               l.b("gameSaver", "clearing out dead units.");
               l.e("Unit.fastLiveUnitList before:" + com.corrodinggames.rts.game.units.am.bE.size());
               Iterator var94 = com.corrodinggames.rts.game.units.am.bE.iterator();

               while (var94.hasNext()) {
                  com.corrodinggames.rts.game.units.am var102 = (com.corrodinggames.rts.game.units.am)var94.next();
                  if (var102.bV) {
                     var94.remove();
                  }
               }

               l.e("Unit.fastLiveUnitList after:" + com.corrodinggames.rts.game.units.am.bE.size());
               if (var83 > 0) {
                  if (var45 <= 2) {
                     var5.a("Warning: " + var83 + " errors were found in this save, this is due to a bug in the old version", 1);
                  } else {
                     var5.a("Warning: " + var83 + " errors were found in this save", 1);
                  }
               }

               l.b("gameSaver", "Fixing map cost.");
               var5.bU.a((com.corrodinggames.rts.game.units.y)null);
               var5.bU.b();
               l.b("gameSaver", "Fixing map cost done.");
               com.corrodinggames.rts.game.n.O();

               for (int var95 = 0; var95 < com.corrodinggames.rts.game.n.c; var95++) {
                  com.corrodinggames.rts.game.n var103 = com.corrodinggames.rts.game.n.k(var95);
                  if (var103 != null) {
                     var103.d(false);
                  }
               }

               com.corrodinggames.rts.game.n.e();
               l.b("gameSaver", "Rebuilt unit caches");
               com.corrodinggames.rts.game.n.O();
               com.corrodinggames.rts.game.n.Y();
               com.corrodinggames.rts.game.n.i.d(false);
               com.corrodinggames.rts.game.n.h.d(false);

               for (int var96 = 0; var96 < com.corrodinggames.rts.game.n.c; var96++) {
                  com.corrodinggames.rts.game.n var104 = com.corrodinggames.rts.game.n.k(var96);
                  if (var104 != null && var104 instanceof com.corrodinggames.rts.game.a.a) {
                     com.corrodinggames.rts.game.a.a var109 = (com.corrodinggames.rts.game.a.a)var104;
                     var109.aq();
                  }
               }

               if (var41 != null) {
                  var5.bS.y();

                  for (long var105 : var41) {
                     com.corrodinggames.rts.game.units.am var111 = w.a(var105, true);
                     if (var111 != null) {
                        var5.bS.k(var111);
                     }
                  }
               }

               if (var5.aa()) {
                  for (w var110 : w.dK()) {
                     if (var110.eh == 0L) {
                        if (var110 instanceof com.corrodinggames.rts.game.units.am) {
                           l.e("object: " + ((com.corrodinggames.rts.game.units.am)var110).c());
                        }

                        throw new RuntimeException("GameLoad postload: Found object in list with id:0");
                     }
                  }
               }

               l.e("--- Save file load complete ---");
               l.e("GameObject.fastGameObjectList:" + w.er.size());
               l.e("Unit.fastLiveUnitList:" + com.corrodinggames.rts.game.units.am.bE.size());
               if (!var4) {
                  var5.cb.a(var4);
               }

               if (this.b) {
                  var6.b(bs.y);
                  var6.a(true, true);
               }

               return true;
            }
         }
      } catch (Exception var40) {
         var40.printStackTrace();
         l.e("Save load error, clearing all units");

         for (w var9 : w.dK()) {
            if (var9.eh == 0L) {
               var9.eh = var5.bX.y();
            }

            var9.a();
         }

         throw new RuntimeException(var40);
      }
   }

   public strictfp boolean b(String var1) {
      l.e("Deleting: " + var1);
      String var2 = com.corrodinggames.rts.gameFramework.e.a.o(var1);
      if (!var2.contains("\\") && !var2.contains("/")) {
         File var4 = this.a(var1, true);
         boolean var3 = com.corrodinggames.rts.gameFramework.e.a.b(var4);
         File var5 = this.a(var1 + ".map", true);
         com.corrodinggames.rts.gameFramework.e.a.b(var5);
         if (!var3) {
            l.e("Failed to delete: " + var4.getAbsolutePath());
            l.B().i("Failed to delete: " + var4.getAbsolutePath());
         }

         return true;
      } else {
         l.e("Cannot get save with path: " + var1);
         return false;
      }
   }

   public strictfp void a(boolean var1) {
      l var2 = l.B();
      if (!var1) {
         this.c = -9999;
         this.d = -9999;
      }
   }

   public strictfp boolean a() {
      l var1 = l.B();
      if (!var1.bQ.autosaving) {
         return false;
      } else if (l.ax()) {
         return false;
      } else {
         return !var1.bG || var1.bH || var1.cb.j() ? false : !var1.M();
      }
   }

   public strictfp void b() {
      int var1 = 300000;
      l var2 = l.B();
      if (this.a()) {
         if (this.d == -9999) {
            this.c = var2.by;
            this.d = var2.by;
         }

         if (this.d + var1 < var2.by) {
            this.d = var2.by;
            long var3 = br.a();
            this.c();
            double var5 = br.a(var3);
            l.e("Autosaved (" + br.a(var5) + ")");
         }
      }
   }

   public strictfp void c() {
      this.b("autosave", true);
   }
}

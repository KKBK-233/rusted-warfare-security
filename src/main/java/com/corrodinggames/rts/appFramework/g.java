package com.corrodinggames.rts.appFramework;

import android.app.ProgressDialog;
import android.app.AlertDialog.Builder;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.corrodinggames.rts.R$id;
import com.corrodinggames.rts.R$layout;

public class g extends b {
   f c;
   final Handler d = new Handler(Looper.b());
   ProgressDialog e;
   boolean f = true;

   @Override
   public void b() {
      com.corrodinggames.rts.gameFramework.l.e("IngameActivity: finish");
      super.b();
      com.corrodinggames.rts.appFramework.c.a(this, true);
   }

   @Override
   public void onWindowFocusChanged(boolean var1) {
      super.onWindowFocusChanged(var1);
      if (var1) {
         com.corrodinggames.rts.appFramework.c.a(this, false, true);
      }

      this.c.a(var1);
   }

   @Override
   public boolean a(Menu var1) {
      super.a(var1);
      var1.clear();
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      var1.add(0, 12, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.save")).setIcon(17301582);
      if (var2.bv && !com.corrodinggames.rts.gameFramework.l.aZ) {
         var1.add(0, 18, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.exportMap")).setIcon(17301582);
      }

      var1.add(0, 2, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.settings")).setIcon(17301577);
      if (!var2.N()) {
      }

      if (var2.cb != null && var2.cb.j()) {
         var1.add(0, 22, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.hideInterface")).setIcon(17301584);
      }

      if (var2.N()) {
         var1.add(0, 13, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.chat")).setIcon(17301584);
         var1.add(0, 14, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.players")).setIcon(17301661);
         if (var2.bX.C && com.corrodinggames.rts.gameFramework.o.a.a().e()) {
            var1.add(0, 17, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.steam_reinvite")).setIcon(17301584);
         }

         boolean var3 = false;
         if (var2.bs != null && var2.bs.G) {
            var3 = true;
         }

         if (!var3 && !var2.dq) {
            var1.add(0, 19, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.surrender")).setIcon(17301552);
         }

         if (!var2.bX.C) {
            var1.add(0, 10, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.disconnect")).setIcon(17301552);
         } else {
            var1.add(0, 10, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.exitGame")).setIcon(17301552);
         }
      } else {
         if (var2.ce != null && var2.ce.h != null) {
            var1.add(0, 11, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.briefing")).setIcon(17301659);
         }

         var1.add(0, 15, 0, com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.exitGame")).setIcon(17301552);
      }

      if (var2 != null && var2.bQ.allowGameRecording) {
         if (!var2.bo) {
            var1.add(0, 9, 0, "Start Recording");
         } else {
            var1.add(0, 9, 0, "Stop Recording");
         }
      }

      return true;
   }

   public void c(int var1) {
      com.corrodinggames.rts.gameFramework.l.e("outer selectMenuOption: " + var1);
      g$1 var2 = new g$1(this, var1);
      this.d.a(var2);
   }

   public void d(int var1) {
      switch (var1) {
         case 2:
            Intent var2 = new Intent(this.k(), s.class);
            this.a(var2, 0);
            break;
         case 3:
            new Builder(this)
               .setIcon(17301543)
               .setTitle("Skip?")
               .setMessage("Are you sure you want to skip this level?")
               .setPositiveButton("Yes", new g$9(this))
               .setNegativeButton("No", null)
               .show();
            break;
         case 4:
            com.corrodinggames.rts.gameFramework.l.B().ch = !com.corrodinggames.rts.gameFramework.l.B().ch;
            break;
         case 5:
            new Builder(this)
               .setIcon(17301543)
               .setTitle("Restart?")
               .setMessage("Are you sure you want to restart this level?")
               .setPositiveButton("Yes", new g$10(this))
               .setNegativeButton("No", null)
               .show();
            break;
         case 6:
            com.corrodinggames.rts.gameFramework.l var13 = com.corrodinggames.rts.gameFramework.l.B();
            var13.bl = !var13.bl;
         case 7:
         case 8:
         case 17:
         default:
            break;
         case 9:
            com.corrodinggames.rts.gameFramework.l var12 = com.corrodinggames.rts.gameFramework.l.B();
            if (!var12.bo) {
               var12.bo = true;
            } else {
               var12.bo = false;
            }
            break;
         case 10:
            com.corrodinggames.rts.gameFramework.l var11 = com.corrodinggames.rts.gameFramework.l.B();
            String var14 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.titleDisconnect");
            String var5 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.messageDisconnect");
            String var6 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.disconnectButton");
            if (var11.bX.C) {
               var14 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.title");
               var5 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.messageEndGame");
               var6 = com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.exitGame");
            }

            Builder var7 = new Builder(this)
               .setIcon(17301543)
               .setTitle(var14)
               .setMessage(var5)
               .setPositiveButton(var6, new g$13(this))
               .setNegativeButton(com.corrodinggames.rts.gameFramework.h.a.a("menus.common.back"), null);
            if (var11.bX.C) {
               var7.setNeutralButton(com.corrodinggames.rts.gameFramework.h.a.a("menus.ingame.multiplayerClose.returnToBattleroom"), new g$14(this));
            }

            var7.show();
            break;
         case 11:
            com.corrodinggames.rts.gameFramework.l var10 = com.corrodinggames.rts.gameFramework.l.B();
            if (var10.ce != null && var10.ce.h != null) {
               var10.a("Briefing", var10.ce.h);
            }
            break;
         case 12:
            g var9 = this;
            g$11 var4 = new g$11(this, var9);
            if (!com.corrodinggames.rts.appFramework.c.a(this, var4)) {
               var4.run();
            }
            break;
         case 13:
            this.a(false);
            break;
         case 14:
            com.corrodinggames.rts.gameFramework.l var8 = com.corrodinggames.rts.gameFramework.l.B();
            if (var8.bX != null) {
               var8.bX.H();
            }
            break;
         case 15:
            new Builder(this)
               .setIcon(17301543)
               .setTitle("Exit?")
               .setMessage("Are you sure you want to exit this game?")
               .setPositiveButton("Yes", new g$15(this))
               .setNegativeButton("No", null)
               .show();
            break;
         case 16:
            this.a(true);
            break;
         case 18:
            if (com.corrodinggames.rts.appFramework.c.b(this)) {
               this.e(null);
            }
            break;
         case 19:
            new Builder(this)
               .setIcon(17301543)
               .setTitle("Disconnect?")
               .setMessage("Are you sure you want to surrender this game?")
               .setPositiveButton("Surrender", new g$12(this))
               .setNegativeButton("No", null)
               .show();
            break;
         case 20:
            this.b();
            break;
         case 21:
            this.b();
            n.o();
            n.m();
            break;
         case 22:
            com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
            var3.cU = true;
            var3.bS.u = false;
            break;
         case 23:
            com.corrodinggames.rts.gameFramework.l.e("TODO display leaderboard settings");
      }
   }

   private void a(boolean var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      Builder var3 = new Builder(this);
      if (!var1) {
         var3.setTitle("Send Message");
      } else {
         var3.setTitle("Send Team Message");
      }

      LayoutInflater var4 = LayoutInflater.from(this);
      View var5 = var4.inflate(R$layout.alert_chat, null);
      var3.setView(var5);
      TextView var6 = (TextView)var5.findViewById(R$id.chat_messages);
      EditText var7 = (EditText)var5.findViewById(R$id.chat_text);
      var6.setText(var2.bX.aC.a());
      var7.setText("");
      var7.requestFocus();
      var3.setPositiveButton(var1 ? "Send Team" : "Send", new g$16(this, var7, var1));
      var3.setNeutralButton("Send & Ping Map", new g$2(this, var7, var1));
      var3.setNegativeButton("Cancel", new g$3(this));
      var3.show();
   }

   private void e(String var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      Builder var3 = new Builder(this);
      var3.setTitle("Export Map");
      var3.setMessage("Enter a name to export the map as");
      EditText var4 = new EditText(this);
      if (var1 == null) {
         String var5 = com.corrodinggames.rts.gameFramework.f.a("d MMM yyyy");
         var5 = var5.replace(".", "");
         String var6 = "New " + var2.al() + " (" + var5 + " " + com.corrodinggames.rts.gameFramework.f.a("HH.mm.ss") + ")";
         var6 = var6.replace("  ", " ");
         var4.setText(var6);
      } else {
         var4.setText(var1);
      }

      var3.setView(var4);
      var3.setPositiveButton("Ok", new g$4(this, var4, var2));
      var3.setNegativeButton("Cancel", new g$5(this));
      var3.show();
   }

   private void f(String var1) {
      com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
      Builder var3 = new Builder(this);
      var3.setTitle("Save Game");
      var3.setMessage("Enter a name to save the game under");
      EditText var4 = new EditText(this);
      if (var1 == null) {
         String var5 = com.corrodinggames.rts.gameFramework.f.a("d MMM yyyy");
         var5 = var5.replace(".", "");
         var4.setText(var2.al() + " (" + var5 + " " + com.corrodinggames.rts.gameFramework.f.a("HH.mm.ss") + ")");
      } else {
         var4.setText(var1);
      }

      var3.setView(var4);
      var3.setPositiveButton("Ok", new g$6(this, var4));
      var3.setNegativeButton("Cancel", new g$7(this));
      var3.show();
   }

   public void d(String var1) {
      this.a(0);
      h var2 = new h(this);
      var2.a = var1;
      new Thread(var2).start();
   }

   public void l() {
      g$8 var1 = new g$8(this);
      this.d.a(var1);
   }

   private void n() {
      try {
         Intent var1 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.corrodinggames.rts"));
         this.a(var1);
      } catch (ActivityNotFoundException var5) {
         String var2 = "Failed to open Android Market";
         byte var3 = 0;
         Toast var4 = Toast.makeText(this.g(), var2, var3);
         var4.show();
      }
   }

   public void m() {
   }
}

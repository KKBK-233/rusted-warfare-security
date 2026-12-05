package com.corrodinggames.rts.java;

import com.corrodinggames.librocket.scripts.ScriptEngine;

public class h extends com.corrodinggames.rts.appFramework.g {
   @Override
   public void c(int var1) {
      com.corrodinggames.rts.gameFramework.l.e("InGameActivityJava selectMenuOption: " + var1);
      this.d(var1);
   }

   private void e(String var1) {
      ScriptEngine.getInstance().getRoot().makeSaveGamePopup(var1);
   }

   private void f(String var1) {
      ScriptEngine.getInstance().getRoot().makeExportMapGamePopup(var1);
   }

   @Override
   public void d(int var1) {
      switch (var1) {
         case 2:
            com.corrodinggames.librocket.a.a().d();
            break;
         case 3:
            com.corrodinggames.rts.gameFramework.l.e("TODO");
            break;
         case 4:
            com.corrodinggames.rts.gameFramework.l.B().ch = !com.corrodinggames.rts.gameFramework.l.B().ch;
            break;
         case 5:
            com.corrodinggames.rts.gameFramework.l.e("TODO");
            break;
         case 6:
            com.corrodinggames.rts.gameFramework.l var6 = com.corrodinggames.rts.gameFramework.l.B();
            var6.bl = !var6.bl;
         case 7:
         case 8:
         default:
            break;
         case 9:
            com.corrodinggames.rts.gameFramework.l var5 = com.corrodinggames.rts.gameFramework.l.B();
            if (!var5.bo) {
               var5.bo = true;
            } else {
               var5.bo = false;
            }
            break;
         case 10:
            ScriptEngine.getInstance().addScriptToQueue("mp.multiplayerExitPrompt();");
            break;
         case 11:
            com.corrodinggames.rts.gameFramework.l var4 = com.corrodinggames.rts.gameFramework.l.B();
            if (var4.ce != null && var4.ce.h != null) {
               var4.a("Briefing", var4.ce.h);
            }
            break;
         case 12:
            this.e(null);
            break;
         case 13:
            ScriptEngine.getInstance().addScriptToQueue("makeSendMessagePopup();");
            break;
         case 14:
            com.corrodinggames.rts.gameFramework.l var3 = com.corrodinggames.rts.gameFramework.l.B();
            if (var3.bX != null) {
               var3.bX.H();
            }
            break;
         case 15:
            ScriptEngine.getInstance().addScriptToQueue("showMainMenu();");
            break;
         case 16:
            ScriptEngine.getInstance().addScriptToQueue("makeSendTeamMessagePopup();");
            break;
         case 17:
            ScriptEngine.getInstance().addScriptToQueue("mp.reinviteAsk();");
            break;
         case 18:
            this.f(null);
            break;
         case 19:
            ScriptEngine.getInstance().addScriptToQueue("mp.surrenderPrompt();");
            break;
         case 20:
            ScriptEngine.getInstance().addScriptToQueue("showMainMenu();");
            break;
         case 21:
            ScriptEngine.getInstance().addScriptToQueue("showBattleroom();");
            break;
         case 22:
            com.corrodinggames.rts.gameFramework.l var2 = com.corrodinggames.rts.gameFramework.l.B();
            var2.cU = true;
            var2.bS.u = false;
            break;
         case 23:
            com.corrodinggames.librocket.a.a().e();
      }
   }

   @Override
   public void m() {
      ScriptEngine.getInstance().addScriptToQueue("showMainMenu();");
   }
}

package com.corrodinggames.rts.java.c;

import com.codedisaster.steamworks.SteamID;
import com.corrodinggames.librocket.scripts.Root;
import com.corrodinggames.librocket.scripts.ScriptEngine;
import java.io.IOException;

class b$1 implements Runnable {
   b$1(b var1, SteamID var2) {
      this.b = var1;
      this.a = var2;
   }

   @Override
   public void run() {
      com.corrodinggames.rts.gameFramework.l var1 = com.corrodinggames.rts.gameFramework.l.B();

      try {
         this.b.a("connectTo runnable start");
         Root var2 = ScriptEngine.getInstance().getRoot();
         var1.bX.b("starting new");
         this.b.n = this.a;
         this.b.p = this.b.d.getLobbyOwner(this.b.n);
         String var9 = var1.bQ.lastNetworkPlayerName;
         String var4 = com.corrodinggames.rts.gameFramework.o.a.a().c();
         if (var4 != null && var9 == null) {
            var9 = var4;
            var9 = var9.replace(" ", "_");
            var9 = com.corrodinggames.rts.gameFramework.f.a(var9, 20);
         }

         var1.bX.y = var9;
         k var5 = new k(this.b, this.b.p);
         this.b.l.put(this.b.p, var5);
         var1.bX.a(var5);

         for (com.corrodinggames.rts.gameFramework.j.c var7 : var1.bX.aM) {
            var7.i = true;
         }

         this.b.a("connected");
         var2.showBattleroom();
         this.b.a("connectTo runnable end");
      } catch (IOException var8) {
         String var3 = var8.getMessage();
         var1.c(var3, "Connection failed");
         var8.printStackTrace();
      }
   }
}

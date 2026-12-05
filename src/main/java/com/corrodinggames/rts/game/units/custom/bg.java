package com.corrodinggames.rts.game.units.custom;

public final class bg {
   String a;
   g b;
   h c;
   com.corrodinggames.rts.game.q d;
   float e;
   float f;
   float g;
   float h;
   boolean i;
   boolean j;
   int k;
   int l;
   boolean m;
   boolean n;
   bb o;
   boolean p;

   public boolean a() {
      return this.n || this.m;
   }

   public void a(l var1, com.corrodinggames.rts.gameFramework.utility.ab var2, String var3) {
      this.b = var2.a(var3, "anyRuleInGroup", (g)null);
      this.c = var2.a(var1, var3, "searchTags", (h)null);
      this.d = (com.corrodinggames.rts.game.q)var2.a(var3, "searchTeam", com.corrodinggames.rts.game.q.a, com.corrodinggames.rts.game.q.class);
      this.e = var2.i(var3, "searchDistance");
      this.f = this.e * this.e;
      this.g = var2.a(var3, "searchOffsetX", 0.0F);
      this.h = var2.a(var3, "searchOffsetY", 0.0F);
      this.i = var2.a(var3, "excludeIncompleteBuildings", false);
      this.j = var2.a(var3, "excludeNonBuildings", false);
      this.k = var2.b(var3, "minCount", Integer.MIN_VALUE);
      this.l = var2.b(var3, "maxCount", Integer.MAX_VALUE);
      this.p = var2.a(var3, "checkEachTile", true);
      this.m = var2.a(var3, "aiSuggestionOnly", false);
      this.n = var2.a(var3, "blocksPlacement", !this.m);
      if (this.m && this.n) {
         throw new bo("[" + var3 + "]: Cannot use aiSuggestionOnly and blocksPlacement at the same time");
      }

      this.o = ag.a(var2, var3, "cannotPlaceMessage", null);
   }
}

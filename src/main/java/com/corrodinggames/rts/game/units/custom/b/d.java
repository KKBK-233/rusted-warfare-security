package com.corrodinggames.rts.game.units.custom.b;

import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.m.ag;

public class d implements Comparable {
   String a;
   boolean b = false;
   boolean c;
   boolean d;
   boolean e;
   boolean f;
   boolean g;
   q h = com.corrodinggames.rts.game.q.f;
   boolean i;
   public float j;
   public boolean k;
   public boolean l;
   public boolean m;
   public boolean n;
   public int o = -1;
   public float p = 1.0F;
   public boolean q;
   public LogicBoolean r;
   public LogicBoolean s;
   public LogicBoolean t;
   public boolean u;
   public e v;
   public e[] w;
   public float x;
   public int y;
   public boolean z;
   LogicBoolean A;
   LogicBoolean B;
   public com.corrodinggames.rts.gameFramework.m.e C;
   public float D;
   public float E;
   public LogicBoolean F;
   public f G;
   public float H;
   public boolean I;
   public int J = -1;
   public int K = -1;
   public int L = -1;
   public boolean M;
   public LogicBoolean N;
   public int O;
   public int P;
   public float Q;
   public float R;
   public float S;
   public float T;
   public float U;
   public float V;
   public LogicBoolean W;
   public LogicBoolean X;
   public boolean Y;
   public boolean Z;
   public float aa;
   public float ab;
   public LogicBoolean ac;
   public LogicBoolean ad;
   public int ae = -1;
   public boolean af;
   public int ag = -1;
   public ag ah;
   public LogicBoolean ai;

   public strictfp int a(d var1) {
      if (var1 == null) {
         return 0;
      } else {
         float var2 = this.H - var1.H;
         if (var2 < 0.0F) {
            return -1;
         } else {
            return var2 > 0.0F ? 1 : 0;
         }
      }
   }
}

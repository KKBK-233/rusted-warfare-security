package a.a;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class h extends Socket {
   protected DatagramSocket c;
   protected SocketAddress d;
   protected o e;
   protected q f;
   private byte[] a;
   private boolean b = false;
   private boolean i = false;
   private boolean j = false;
   private boolean k = true;
   private int l = 0;
   private int m = 0;
   private boolean n = false;
   private boolean o = false;
   private int p = -1;
   private Object q = new Object();
   private Object r = new Object();
   private ArrayList s = new ArrayList();
   private ArrayList t = new ArrayList();
   protected r g = a.a.r.a;
   private ArrayList u = new ArrayList();
   private ArrayList v = new ArrayList();
   private ArrayList w = new ArrayList();
   private Object x = new Object();
   private i y = new i();
   private Thread z;
   private int A = 32;
   private int B = 32;
   private int C;
   private int D;
   public boolean h = false;
   private a.a.a.i E = new a.a.a.i("rudp-NullSegmentTimer", new l(this, null));
   private a.a.a.i F = new a.a.a.i("rudp-RetransmissionTimer", new n(this, null));
   private a.a.a.i G = new a.a.a.i("rudp-CumulativeAckTimer", new j(this, null));
   private a.a.a.i H = new a.a.a.i("rudp-KeepAliveTimer", new k(this, null));
   private static final boolean I = Boolean.getBoolean("net.rudp.debug");

   public h() {
      this(new r());
   }

   public h(r var1) {
      this(new DatagramSocket(), var1);
   }

   protected h(DatagramSocket var1) {
      this(var1, new r());
   }

   protected h(DatagramSocket var1, r var2) {
      if (var1 == null) {
         throw new NullPointerException("sock");
      }

      this.a(var1, var2);
   }

   protected void a(DatagramSocket var1, r var2) {
      this.c = var1;
      this.g = var2;
      this.C = (this.g.a() - 6) * 32;
      this.D = (this.g.a() - 6) * 32;
      if (this.z == null) {
         this.z = new m(this);
         this.z.start();
      }
   }

   @Override
   public void bind(SocketAddress var1) {
      this.c.bind(var1);
   }

   @Override
   public void connect(SocketAddress var1) {
      this.connect(var1, 0);
   }

   @Override
   public void connect(SocketAddress var1, int var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("connect: The address can't be null");
      }

      if (var2 < 0) {
         throw new IllegalArgumentException("connect: timeout can't be negative");
      }

      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (this.isConnected()) {
         throw new SocketException("already connected");
      }

      if (!(var1 instanceof InetSocketAddress)) {
         throw new IllegalArgumentException("Unsupported address type");
      }

      this.d = (InetSocketAddress)var1;
      this.f();
      this.l = 2;
      Random var3 = new Random(System.currentTimeMillis());
      a.a.a.g var4 = new a.a.a.g(
         this.y.a(var3.nextInt(255)), this.g.b(), this.g.a(), this.g.h(), this.g.i(), this.g.g(), this.g.c(), this.g.d(), this.g.e(), this.g.f()
      );
      this.e(var4);
      boolean var5 = false;
      synchronized (this) {
         if (!this.isConnected()) {
            try {
               if (var2 == 0) {
                  this.wait();
               } else {
                  long var7 = System.currentTimeMillis();
                  this.wait(var2);
                  if (System.currentTimeMillis() - var7 >= var2) {
                     var5 = true;
                  }
               }
            } catch (InterruptedException var12) {
               var12.printStackTrace();
            }
         }
      }

      if (this.l != 3) {
         synchronized (this.u) {
            this.u.clear();
            this.u.notifyAll();
         }

         this.y.l();
         this.F.e();
         switch (this.l) {
            case 0:
            case 4:
               this.l = 0;
               throw new SocketException("Socket closed");
            case 1:
            case 3:
            default:
               return;
            case 2:
               this.k();
               this.l = 0;
               if (var5) {
                  throw new SocketTimeoutException();
               } else {
                  throw new SocketException("Connection refused");
               }
         }
      }
   }

   @Override
   public SocketChannel getChannel() {
      return null;
   }

   @Override
   public InetAddress getInetAddress() {
      return !this.isConnected() ? null : ((InetSocketAddress)this.d).getAddress();
   }

   @Override
   public int getPort() {
      return !this.isConnected() ? 0 : ((InetSocketAddress)this.d).getPort();
   }

   @Override
   public SocketAddress getRemoteSocketAddress() {
      return !this.isConnected() ? null : new InetSocketAddress(this.getInetAddress(), this.getPort());
   }

   public SocketAddress c() {
      return this.d;
   }

   @Override
   public InetAddress getLocalAddress() {
      return this.c.getLocalAddress();
   }

   @Override
   public int getLocalPort() {
      return this.c.getLocalPort();
   }

   @Override
   public SocketAddress getLocalSocketAddress() {
      return this.c.getLocalSocketAddress();
   }

   @Override
   public synchronized InputStream getInputStream() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         throw new SocketException("Socket is not connected");
      }

      if (this.isInputShutdown()) {
         throw new SocketException("Socket input is shutdown");
      }

      if (this.e == null) {
         this.e = new o(this);
      }

      return this.e;
   }

   @Override
   public synchronized OutputStream getOutputStream() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         throw new SocketException("Socket is not connected");
      }

      if (this.isOutputShutdown()) {
         throw new SocketException("Socket output is shutdown");
      }

      if (this.f == null) {
         this.f = new q(this);
      }

      return this.f;
   }

   public void d() {
      this.b = true;
      this.l = 0;
      this.c.close();
   }

   @Override
   public synchronized void close() {
      synchronized (this.q) {
         if (!this.isClosed()) {
            this.g();
            switch (this.l) {
               case 0:
                  this.c.close();
                  break;
               case 1:
               case 3:
               case 4:
                  this.a(new a.a.a.d(this.y.a()));
                  this.e();
                  break;
               case 2:
                  synchronized (this) {
                     this.notify();
                  }
            }

            if (this.l != 0) {
               this.p = this.l;
            }

            this.b = true;
            this.l = 0;
            this.l();
            synchronized (this.u) {
               this.u.notify();
            }

            synchronized (this.w) {
               this.w.notify();
            }
         }
      }
   }

   @Override
   public boolean isBound() {
      return this.c.isBound();
   }

   @Override
   public boolean isConnected() {
      return this.i;
   }

   @Override
   public boolean isClosed() {
      synchronized (this.q) {
         return this.b;
      }
   }

   @Override
   public void setSoTimeout(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException("timeout < 0");
      }

      this.m = var1;
   }

   @Override
   public synchronized void setSendBufferSize(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException("negative receive size");
      }

      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         this.C = var1;
      }
   }

   @Override
   public synchronized int getSendBufferSize() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else {
         return this.C;
      }
   }

   @Override
   public synchronized void setReceiveBufferSize(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException("negative send size");
      }

      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         this.D = var1;
      }
   }

   @Override
   public synchronized int getReceiveBufferSize() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else {
         return this.D;
      }
   }

   @Override
   public void setTcpNoDelay(boolean var1) {
   }

   @Override
   public boolean getTcpNoDelay() {
      return false;
   }

   @Override
   public synchronized void setKeepAlive(boolean var1) {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (this.k ^ var1) {
         this.k = var1;
         if (this.isConnected()) {
            if (this.k) {
               this.H.a(this.g.g() * 6, this.g.g() * 6);
            } else {
               this.H.e();
            }
         }
      }
   }

   @Override
   public synchronized boolean getKeepAlive() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else {
         return this.k;
      }
   }

   @Override
   public void shutdownInput() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         throw new SocketException("Socket is not connected");
      }

      if (this.isInputShutdown()) {
         throw new SocketException("Socket input is already shutdown");
      }

      this.n = true;
      synchronized (this.x) {
         this.x.notify();
      }
   }

   @Override
   public void shutdownOutput() {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isConnected()) {
         throw new SocketException("Socket is not connected");
      }

      if (this.isOutputShutdown()) {
         throw new SocketException("Socket output is already shutdown");
      }

      this.o = true;
      synchronized (this.u) {
         this.u.notifyAll();
      }
   }

   @Override
   public boolean isInputShutdown() {
      return this.n;
   }

   @Override
   public boolean isOutputShutdown() {
      return this.o;
   }

   protected void a(byte[] var1, int var2, int var3) {
      this.a(var1, var2, var3, false);
   }

   public void a(byte[] var1, int var2, int var3, boolean var4) {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (this.isOutputShutdown()) {
         throw new IOException("Socket output is shutdown");
      }

      if (!this.isConnected()) {
         throw new SocketException("Connection reset");
      }

      int var5 = 0;

      while (var5 < var3) {
         synchronized (this.r) {
            while (this.j) {
               try {
                  this.r.wait();
               } catch (InterruptedException var10) {
                  var10.printStackTrace();
               }
            }

            int var7 = Math.min(this.g.a() - 6, var3 - var5);
            a.a.a.b var8 = new a.a.a.b(this.y.a(), this.y.b(), var1, var2 + var5, var7);
            this.e(var8);
            if (var4) {
               this.a(var8);
            }

            var5 += var7;
         }
      }
   }

   protected int b(byte[] var1, int var2, int var3) {
      int var4 = 0;
      synchronized (this.x) {
         while (true) {
            while (!this.w.isEmpty()) {
               Iterator var6 = this.w.iterator();

               while (true) {
                  if (var6.hasNext()) {
                     a.a.a.h var7 = (a.a.a.h)var6.next();
                     if (var7 instanceof a.a.a.f) {
                        var6.remove();
                     } else if (var7 instanceof a.a.a.d) {
                        if (var4 <= 0) {
                           var6.remove();
                           return -1;
                        }
                     } else {
                        if (!(var7 instanceof a.a.a.b)) {
                           continue;
                        }

                        byte[] var8 = ((a.a.a.b)var7).c();
                        if (var8.length + var4 <= var3) {
                           System.arraycopy(var8, 0, var1, var2 + var4, var8.length);
                           var4 += var8.length;
                           var6.remove();
                           continue;
                        }

                        if (var4 <= 0) {
                           throw new IOException("insufficient buffer space");
                        }
                     }
                  }

                  if (var4 > 0) {
                     return var4;
                  }
                  break;
               }
            }

            if (this.isClosed()) {
               throw new SocketException("Socket is closed");
            }

            if (this.isInputShutdown()) {
               throw new EOFException();
            }

            if (!this.isConnected()) {
               throw new SocketException("Connection reset");
            }

            try {
               if (this.m == 0) {
                  this.x.wait();
               } else {
                  long var12 = System.currentTimeMillis();
                  this.x.wait(this.m);
                  if (System.currentTimeMillis() - var12 >= this.m) {
                     throw new SocketTimeoutException();
                  }
               }
            } catch (InterruptedException var10) {
               if (I) {
                  var10.printStackTrace();
               }
            }
         }
      }
   }

   public void a(s var1) {
      if (var1 == null) {
         throw new NullPointerException("stateListener");
      }

      synchronized (this.t) {
         if (!this.t.contains(var1)) {
            this.t.add(var1);
         }
      }
   }

   private void a(a.a.a.h var1) {
      if (var1 instanceof a.a.a.b || var1 instanceof a.a.a.f || var1 instanceof a.a.a.d || var1 instanceof a.a.a.e) {
         this.h(var1);
      }

      if (var1 instanceof a.a.a.b || var1 instanceof a.a.a.f || var1 instanceof a.a.a.d) {
         this.E.d();
      }

      if (I) {
         this.a("sent " + var1);
      }

      this.d(var1);
   }

   private a.a.a.h i() {
      a.a.a.h var1;
      if ((var1 = this.a()) != null) {
         if (I) {
            this.a("recv " + var1);
         }

         if (var1 instanceof a.a.a.b || var1 instanceof a.a.a.e || var1 instanceof a.a.a.f || var1 instanceof a.a.a.d || var1 instanceof a.a.a.g) {
            this.y.c();
         }

         if (this.k) {
            this.H.d();
         }
      }

      return var1;
   }

   private void e(a.a.a.h var1) {
      synchronized (this.u) {
         while (this.u.size() >= this.A || this.y.j() > this.g.b()) {
            if (this.b) {
               throw new SocketException("Socket is closed");
            }

            try {
               this.u.wait(10000L);
            } catch (InterruptedException var8) {
               var8.printStackTrace();
            }
         }

         this.y.i();
         this.u.add(var1);
      }

      if (this.b) {
         throw new SocketException("Socket is closed");
      }

      if (!(var1 instanceof a.a.a.c) && !(var1 instanceof a.a.a.a)) {
         synchronized (this.F) {
            if (this.F.c()) {
               this.F.a(this.g.h(), this.g.h());
            }
         }
      }

      this.a(var1);
      if (var1 instanceof a.a.a.b) {
         synchronized (this.s) {
            for (p var4 : this.s) {
               var4.a();
            }
         }
      }
   }

   private void f(a.a.a.h var1) {
      if (this.g.c() > 0) {
         var1.b(var1.o() + 1);
      }

      if (this.g.c() != 0 && var1.o() > this.g.c()) {
         this.m();
      } else {
         this.a(var1);
         if (var1 instanceof a.a.a.b) {
            synchronized (this.s) {
               for (p var4 : this.s) {
                  var4.b();
               }
            }
         }
      }
   }

   private void j() {
      if (this.isConnected()) {
         this.E.e();
         if (this.k) {
            this.H.e();
         }

         synchronized (this.r) {
            this.j = false;
            this.r.notify();
         }
      } else {
         synchronized (this) {
            this.f();
            this.i = true;
            this.l = 3;
            this.notify();
         }

         synchronized (this.t) {
            for (s var3 : this.t) {
               var3.a(this);
            }
         }
      }

      this.E.a(0L, this.g.g());
      if (this.k) {
         this.H.a(this.g.g() * 6, this.g.g() * 6);
      }
   }

   private void k() {
      synchronized (this.t) {
         for (s var3 : this.t) {
            var3.b(this);
         }
      }
   }

   private void l() {
      synchronized (this.t) {
         for (s var3 : this.t) {
            var3.c(this);
         }
      }
   }

   private void m() {
      synchronized (this.q) {
         if (this.isClosed()) {
            return;
         }

         switch (this.l) {
            case 1:
            case 3:
            case 4:
               this.i = false;
               synchronized (this.u) {
                  this.u.notifyAll();
               }

               synchronized (this.x) {
                  this.x.notify();
               }

               this.e();
               break;
            case 2:
               synchronized (this) {
                  this.notify();
               }
         }

         this.l = 0;
         this.b = true;
      }

      synchronized (this.t) {
         for (s var3 : this.t) {
            var3.d(this);
         }
      }
   }

   private void n() {
      synchronized (this.t) {
         for (s var3 : this.t) {
            var3.e(this);
         }
      }
   }

   protected void a(a.a.a.g var1) {
      switch (this.l) {
         case 0:
            this.l = 1;
            this.g = new r(this.A, this.B, var1.e(), var1.c(), var1.i(), var1.j(), var1.k(), var1.l(), var1.h(), var1.f(), var1.g());
            this.y.b(var1.m());
            Random var9 = new Random(System.currentTimeMillis());
            a.a.a.g var10 = new a.a.a.g(
               this.y.a(var9.nextInt(255)), this.g.b(), this.g.a(), this.g.h(), this.g.i(), this.g.g(), this.g.c(), this.g.d(), this.g.e(), this.g.f()
            );
            var10.a(var1.m());
            this.e(var10);
            break;
         case 1:
            synchronized (this.u) {
               for (a.a.a.h var4 : this.u) {
                  try {
                     this.f(var4);
                  } catch (IOException var7) {
                     var7.printStackTrace();
                  }
               }
               break;
            }
         case 2:
            this.y.b(var1.m());
            this.l = 3;
            this.o();
            this.j();
      }
   }

   private void a(a.a.a.c var1) {
      int[] var3 = var1.c();
      int var4 = var1.n();
      int var5 = var3[var3.length - 1];
      synchronized (this.u) {
         Iterator var2 = this.u.iterator();

         while (var2.hasNext()) {
            a.a.a.h var7 = (a.a.a.h)var2.next();
            if (this.a(var7.m(), var4) <= 0) {
               var2.remove();
            } else {
               for (int var8 = 0; var8 < var3.length; var8++) {
                  if (this.a(var7.m(), var3[var8]) == 0) {
                     var2.remove();
                     break;
                  }
               }
            }
         }

         for (a.a.a.h var13 : this.u) {
            if (this.a(var4, var13.m()) < 0 && this.a(var5, var13.m()) > 0) {
               try {
                  this.f(var13);
               } catch (IOException var10) {
                  var10.printStackTrace();
               }
            }
         }

         this.u.notifyAll();
      }
   }

   private void g(a.a.a.h var1) {
      if (var1 instanceof a.a.a.f) {
         synchronized (this.r) {
            this.j = true;
         }

         this.n();
      }

      if (var1 instanceof a.a.a.d) {
         switch (this.l) {
            case 0:
               break;
            case 2:
               synchronized (this) {
                  this.notify();
                  break;
               }
            default:
               this.l = 4;
         }
      }

      boolean var17 = false;
      synchronized (this.x) {
         if (this.a(var1.m(), this.y.b()) > 0) {
            if (this.a(var1.m(), b(this.y.b())) == 0) {
               var17 = true;
               if (this.w.size() == 0 || this.w.size() + this.v.size() < this.B) {
                  this.y.b(var1.m());
                  if (var1 instanceof a.a.a.b || var1 instanceof a.a.a.f || var1 instanceof a.a.a.d) {
                     this.w.add(var1);
                  }

                  if (var1 instanceof a.a.a.b) {
                     synchronized (this.s) {
                        for (p var6 : this.s) {
                           var6.c();
                        }
                     }
                  }

                  this.r();
               }
            } else if (this.w.size() + this.v.size() < this.B) {
               boolean var18 = false;

               for (int var20 = 0; var20 < this.v.size() && !var18; var20++) {
                  a.a.a.h var22 = (a.a.a.h)this.v.get(var20);
                  int var7 = this.a(var1.m(), var22.m());
                  if (var7 == 0) {
                     var18 = true;
                  } else if (var7 < 0) {
                     this.v.add(var20, var1);
                     var18 = true;
                  }
               }

               if (!var18) {
                  this.v.add(var1);
               }

               this.y.f();
               if (var1 instanceof a.a.a.b) {
                  synchronized (this.s) {
                     for (p var24 : this.s) {
                        var24.d();
                     }
                  }
               }
            }
         }

         if (!var17 || !(var1 instanceof a.a.a.f) && !(var1 instanceof a.a.a.e) && !(var1 instanceof a.a.a.d)) {
            if (this.y.g() <= 0 || this.g.e() != 0 && this.y.g() <= this.g.e()) {
               if (this.y.d() <= 0 || this.g.d() != 0 && this.y.d() <= this.g.d()) {
                  synchronized (this.G) {
                     if (this.G.c()) {
                        this.G.a(this.g.i());
                     }
                  }
               } else {
                  this.q();
               }
            } else {
               this.p();
            }
         } else {
            this.o();
         }
      }
   }

   private void o() {
      synchronized (this.x) {
         if (!this.v.isEmpty()) {
            this.p();
         } else {
            this.q();
         }
      }
   }

   private void p() {
      synchronized (this.x) {
         if (!this.v.isEmpty()) {
            this.y.e();
            this.y.h();
            int[] var2 = new int[this.v.size()];

            for (int var3 = 0; var3 < var2.length; var3++) {
               a.a.a.h var4 = (a.a.a.h)this.v.get(var3);
               var2[var3] = var4.m();
            }

            try {
               int var8 = this.y.b();
               this.a((a.a.a.h)(new a.a.a.c(b(var8), var8, var2)));
            } catch (IOException var6) {
               var6.printStackTrace();
            }
         }
      }
   }

   private void q() {
      if (this.y.e() != 0) {
         try {
            int var1 = this.y.b();
            this.a(new a.a.a.a(b(var1), var1));
         } catch (IOException var2) {
            var2.printStackTrace();
         }
      }
   }

   private void h(a.a.a.h var1) {
      if (this.y.e() != 0) {
         var1.a(this.y.b());
      }
   }

   protected boolean b(a.a.a.h var1) {
      int var2 = var1.n();
      if (var2 < 0) {
         return false;
      }

      for (a.a.a.h var4 : this.u) {
         if (this.a(var4.m(), var2) <= 0) {
            return true;
         }
      }

      return false;
   }

   protected void c(a.a.a.h var1) {
      int var2 = var1.n();
      if (var2 >= 0) {
         this.y.k();
         synchronized (this.u) {
            Iterator var4 = this.u.iterator();

            while (var4.hasNext()) {
               a.a.a.h var5 = (a.a.a.h)var4.next();
               if (this.a(var5.m(), var2) <= 0) {
                  var4.remove();
               }
            }

            if (this.l == 1) {
               boolean var9 = false;
               if (!this.u.isEmpty()) {
                  for (a.a.a.h var6 : this.u) {
                     if (var6 instanceof a.a.a.g) {
                        var9 = true;
                     }
                  }
               }

               if (var9) {
                  this.a("Bad first ack: " + var2);
                  return;
               }

               this.l = 3;
               this.j();
            }

            if (this.u.isEmpty()) {
               this.F.e();
            }

            this.u.notifyAll();
         }
      }
   }

   private void r() {
      synchronized (this.x) {
         Iterator var2 = this.v.iterator();

         while (var2.hasNext()) {
            a.a.a.h var3 = (a.a.a.h)var2.next();
            if (this.a(var3.m(), b(this.y.b())) == 0) {
               this.y.b(var3.m());
               if (var3 instanceof a.a.a.b || var3 instanceof a.a.a.f || var3 instanceof a.a.a.d) {
                  this.w.add(var3);
               }

               var2.remove();
            }
         }

         this.x.notify();
      }
   }

   protected void d(a.a.a.h var1) {
      try {
         DatagramPacket var2 = new DatagramPacket(var1.d(), var1.b(), this.d);
         this.c.send(var2);
      } catch (IOException var3) {
         if (!this.isClosed()) {
            var3.printStackTrace();
         }
      }
   }

   protected a.a.a.h a() {
      try {
         if (this.a == null) {
            this.a = new byte[65535];
         }

         DatagramPacket var1 = new DatagramPacket(this.a, this.a.length);
         this.c.receive(var1);
         return a.a.a.h.b(var1.getData(), 0, var1.getLength());
      } catch (IOException var2) {
         if (!this.isClosed()) {
            var2.printStackTrace();
         }

         return null;
      }
   }

   protected void b() {
      this.c.close();
   }

   protected void e() {
      this.E.e();
      this.H.e();
      this.l = 4;
      h$1 var1 = new h$1(this);
      var1.setName("ReliableSocket-Closing");
      var1.setDaemon(true);
      var1.start();
   }

   protected synchronized void a(String var1) {
      System.out.println(this.getLocalPort() + ": " + var1);
   }

   private static int b(int var0) {
      return (var0 + 1) % 255;
   }

   private int a(int var1, int var2) {
      if (var1 == var2) {
         return 0;
      } else {
         return (var1 >= var2 || var2 - var1 <= 127) && (var1 <= var2 || var1 - var2 >= 127) ? -1 : 1;
      }
   }

   public synchronized void f() {
      if (!this.h) {
         this.h = true;
         this.E.a();
         this.F.a();
         this.G.a();
         this.H.a();
      }
   }

   public synchronized void g() {
      if (this.h) {
         this.h = false;
         this.F.f();
         this.G.f();
         this.H.f();
         this.E.f();
      }
   }
}

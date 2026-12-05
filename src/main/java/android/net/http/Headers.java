package android.net.http;

import java.util.ArrayList;

public final class Headers {
   private long a;
   private long b;
   private int c;
   private ArrayList d = new ArrayList(2);
   private String[] e = new String[19];
   private static final String[] f = new String[]{
      "transfer-encoding",
      "content-length",
      "content-type",
      "content-encoding",
      "connection",
      "location",
      "proxy-connection",
      "www-authenticate",
      "proxy-authenticate",
      "content-disposition",
      "accept-ranges",
      "expires",
      "cache-control",
      "last-modified",
      "etag",
      "set-cookie",
      "pragma",
      "refresh",
      "x-permitted-cross-domain-policies"
   };
   private ArrayList g = new ArrayList(4);
   private ArrayList h = new ArrayList(4);

   public Headers() {
      this.a = 0L;
      this.b = -1L;
      this.c = 0;
   }
}

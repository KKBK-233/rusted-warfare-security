package android.net.http;

import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

class a implements HttpRequestInterceptor {
   private a(AndroidHttpClient var1) {
      this.a = var1;
   }

   public void process(HttpRequest var1, HttpContext var2) {
      b var3 = AndroidHttpClient.a(this.a);
      if (var3 != null && b.a(var3) && var1 instanceof HttpUriRequest) {
         b.a(var3, AndroidHttpClient.a((HttpUriRequest)var1, false));
      }
   }
}

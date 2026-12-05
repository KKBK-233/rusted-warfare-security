package android.view;

import android.os.Parcel;
import android.os.Parcelable.Creator;

final class KeyEvent$1 implements Creator {
   public KeyEvent a(Parcel var1) {
      var1.readInt();
      return KeyEvent.a(var1);
   }

   public KeyEvent[] a(int var1) {
      return new KeyEvent[var1];
   }
}

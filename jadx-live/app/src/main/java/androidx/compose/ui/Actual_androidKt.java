package androidx.compose.ui;

import android.os.Handler;
import android.os.Looper;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Actual_androidKt {
    private static final Handler handler = new Handler(Looper.getMainLooper());

    public static final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public static final Object postDelayed(long j10, a aVar) {
        androidx.compose.material.ripple.a aVar2 = new androidx.compose.material.ripple.a(aVar, 1);
        handler.postDelayed(aVar2, j10);
        return aVar2;
    }

    public static final void removePost(Object obj) {
        if ((obj instanceof Runnable ? (Runnable) obj : null) == null) {
            return;
        }
        handler.removeCallbacks((Runnable) obj);
    }
}

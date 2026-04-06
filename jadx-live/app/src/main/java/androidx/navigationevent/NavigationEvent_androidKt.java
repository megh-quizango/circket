package androidx.navigationevent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.window.BackEvent;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigationEvent_androidKt {
    @RequiresApi(34)
    @SuppressLint({"WrongConstant"})
    public static final NavigationEvent NavigationEvent(BackEvent backEvent) {
        s.g(backEvent, "backEvent");
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new NavigationEvent(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }
}

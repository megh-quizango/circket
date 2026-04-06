package c5;

import android.app.Activity;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a implements d {
    @Override // c5.d
    public void onActivityAvailable(Activity activity) {
        s.g(activity, "activity");
    }

    @Override // c5.d
    public void onActivityStopped(Activity activity) {
        s.g(activity, "activity");
    }
}

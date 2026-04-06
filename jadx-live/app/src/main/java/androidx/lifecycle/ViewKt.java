package androidx.lifecycle;

import android.view.View;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewKt {
    @d9.e
    public static final /* synthetic */ LifecycleOwner findViewTreeLifecycleOwner(View view) {
        s.g(view, "view");
        return ViewTreeLifecycleOwner.get(view);
    }
}

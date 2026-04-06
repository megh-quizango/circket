package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewKt {
    public static final <F extends Fragment> F findFragment(View view) {
        s.g(view, "<this>");
        F f = (F) FragmentManager.findFragment(view);
        s.f(f, "findFragment(this)");
        return f;
    }
}

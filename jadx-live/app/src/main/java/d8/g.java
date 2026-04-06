package d8;

import android.view.View;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    public static final void a(View view, int i10) {
        s.g(view, "<this>");
        view.getLayoutParams().width = i10;
        view.requestLayout();
    }
}

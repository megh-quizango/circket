package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import e9.a0;
import e9.d0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(34)
final class EditorInfoApi34 {
    public static final EditorInfoApi34 INSTANCE = new EditorInfoApi34();

    private EditorInfoApi34() {
    }

    @DoNotInline
    public final void setHandwritingGestures(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(d0.i(androidx.activity.a.k(), androidx.activity.a.z(), androidx.activity.a.t(), androidx.activity.a.x(), androidx.activity.a.B(), androidx.activity.a.C(), androidx.activity.a.D()));
        editorInfo.setSupportedHandwritingGesturePreviews(a0.L(new Class[]{androidx.activity.a.k(), androidx.activity.a.z(), androidx.activity.a.t(), androidx.activity.a.x()}));
    }
}

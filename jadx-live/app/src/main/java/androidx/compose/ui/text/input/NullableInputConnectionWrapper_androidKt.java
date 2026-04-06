package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NullableInputConnectionWrapper_androidKt {
    public static final NullableInputConnectionWrapper NullableInputConnectionWrapper(InputConnection inputConnection, c cVar) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 34 ? new NullableInputConnectionWrapperApi34(inputConnection, cVar) : i10 >= 25 ? new NullableInputConnectionWrapperApi25(inputConnection, cVar) : new NullableInputConnectionWrapperApi24(inputConnection, cVar);
    }
}

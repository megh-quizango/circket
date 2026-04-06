package androidx.savedstate;

import android.os.Bundle;
import java.util.Map;
import s9.c;

/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateKt {
    public static final <T> T read(Bundle bundle, c cVar) {
        return (T) SavedStateKt__SavedStateKt.read(bundle, cVar);
    }

    public static final Bundle savedState(Bundle bundle, c cVar) {
        return SavedStateKt__SavedState_androidKt.savedState(bundle, cVar);
    }

    public static final <T> T write(Bundle bundle, c cVar) {
        return (T) SavedStateKt__SavedStateKt.write(bundle, cVar);
    }

    public static final Bundle savedState(Map<String, ? extends Object> map, c cVar) {
        return SavedStateKt__SavedState_androidKt.savedState(map, cVar);
    }
}

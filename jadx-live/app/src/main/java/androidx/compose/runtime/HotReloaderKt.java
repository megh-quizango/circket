package androidx.compose.runtime;

import androidx.annotation.RestrictTo;
import d9.q;
import e9.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HotReloaderKt {
    public static final void clearCompositionErrors() {
        HotReloader.Companion.clearErrors();
    }

    @d9.e
    public static final List<q> currentCompositionErrors() {
        List<q> currentCompositionErrors = getCurrentCompositionErrors();
        ArrayList arrayList = new ArrayList();
        for (q qVar : currentCompositionErrors) {
            Throwable th = (Throwable) qVar.f1832j;
            Boolean bool = (Boolean) qVar.k;
            bool.booleanValue();
            Exception exc = th instanceof Exception ? (Exception) th : null;
            q qVar2 = exc != null ? new q(exc, bool) : null;
            if (qVar2 != null) {
                arrayList.add(qVar2);
            }
        }
        return arrayList;
    }

    public static final void disableHotReloadMode() {
        Recomposer.Companion.setHotReloadEnabled$runtime(false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final List<q> getCurrentCompositionErrors() {
        List<RecomposerErrorInfo> currentErrors = HotReloader.Companion.getCurrentErrors();
        ArrayList arrayList = new ArrayList(e0.n(currentErrors, 10));
        for (RecomposerErrorInfo recomposerErrorInfo : currentErrors) {
            arrayList.add(new q(recomposerErrorInfo.getCause(), Boolean.valueOf(recomposerErrorInfo.getRecoverable())));
        }
        return arrayList;
    }

    public static final void invalidateGroupsWithKey(int i10) {
        HotReloader.Companion.invalidateGroupsWithKey(i10);
    }

    public static final void simulateHotReload(Object obj) {
        HotReloader.Companion.simulateHotReload$runtime(obj);
    }
}

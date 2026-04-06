package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
public interface TabIndicatorScope {
    static /* synthetic */ Modifier tabIndicatorOffset$default(TabIndicatorScope tabIndicatorScope, Modifier modifier, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tabIndicatorOffset");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return tabIndicatorScope.tabIndicatorOffset(modifier, i10, z10);
    }

    Modifier tabIndicatorLayout(Modifier modifier, g gVar);

    Modifier tabIndicatorOffset(Modifier modifier, int i10, boolean z10);
}

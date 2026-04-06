package androidx.compose.foundation;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import d9.r0;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalFoundationApi
public interface OverscrollEffect {
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    Object mo213applyToFlingBMRW4eQ(long j10, e eVar, i9.e<? super r0> eVar2);

    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    long mo214applyToScrollRhakbz0(long j10, int i10, c cVar);

    Modifier getEffectModifier();

    boolean isInProgress();
}

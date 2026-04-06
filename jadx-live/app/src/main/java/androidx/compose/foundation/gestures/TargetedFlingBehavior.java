package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Stable;
import i9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface TargetedFlingBehavior extends FlingBehavior {
    static /* synthetic */ Object performFling$suspendImpl(TargetedFlingBehavior targetedFlingBehavior, ScrollScope scrollScope, float f, e<? super Float> eVar) {
        return targetedFlingBehavior.performFling(scrollScope, f, TargetedFlingBehaviorKt.NoOnReport, eVar);
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    default Object performFling(ScrollScope scrollScope, float f, e<? super Float> eVar) {
        return performFling$suspendImpl(this, scrollScope, f, eVar);
    }

    Object performFling(ScrollScope scrollScope, float f, c cVar, e<? super Float> eVar);
}

package androidx.compose.foundation.layout;

import androidx.compose.runtime.Immutable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@LayoutScopeMarker
@Immutable
@ExperimentalLayoutApi
public interface FlowColumnOverflowScope extends FlowColumnScope {
    @ExperimentalLayoutApi
    static /* synthetic */ void getShownItemCount$annotations() {
    }

    @ExperimentalLayoutApi
    static /* synthetic */ void getTotalItemCount$annotations() {
    }

    int getShownItemCount();

    int getTotalItemCount();
}

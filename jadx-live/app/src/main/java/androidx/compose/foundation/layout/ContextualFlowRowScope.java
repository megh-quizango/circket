package androidx.compose.foundation.layout;

import androidx.compose.runtime.Immutable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@LayoutScopeMarker
@Immutable
@ExperimentalLayoutApi
public interface ContextualFlowRowScope extends FlowRowScope {
    int getIndexInLine();

    int getLineIndex();

    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    float mo613getMaxHeightD9Ej5fM();

    /* JADX INFO: renamed from: getMaxWidthInLine-D9Ej5fM, reason: not valid java name */
    float mo614getMaxWidthInLineD9Ej5fM();
}

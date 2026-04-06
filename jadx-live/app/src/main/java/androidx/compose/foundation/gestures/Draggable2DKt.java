package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import d9.e;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Draggable2DKt {
    private static final f NoOpOnDragStarted = new Draggable2DKt$NoOpOnDragStarted$1(null);
    private static final c NoOpOnDragStart = Draggable2DKt$NoOpOnDragStart$1.INSTANCE;
    private static final f NoOpOnDragStopped = new Draggable2DKt$NoOpOnDragStopped$1(null);
    private static final c NoOpOnDragStop = Draggable2DKt$NoOpOnDragStop$1.INSTANCE;

    @ExperimentalFoundationApi
    public static final Draggable2DState Draggable2DState(c cVar) {
        return new DefaultDraggable2DState(cVar);
    }

    @Stable
    @ExperimentalFoundationApi
    public static final Modifier draggable2D(Modifier modifier, Draggable2DState draggable2DState, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, c cVar, c cVar2, boolean z12) {
        return modifier.then(new Draggable2DElement(draggable2DState, z10, mutableInteractionSource, z11, cVar, cVar2, z12));
    }

    @Composable
    @ExperimentalFoundationApi
    public static final Draggable2DState rememberDraggable2DState(c cVar, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1150277615, i10, -1, "androidx.compose.foundation.gestures.rememberDraggable2DState (Draggable2D.kt:120)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(cVar, composer, i10 & 14);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = Draggable2DState(new Draggable2DKt$rememberDraggable2DState$1$1(stateRememberUpdatedState));
            composer.updateRememberedValue(objRememberedValue);
        }
        Draggable2DState draggable2DState = (Draggable2DState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return draggable2DState;
    }

    @Stable
    @e
    @ExperimentalFoundationApi
    public static final /* synthetic */ Modifier draggable2D(Modifier modifier, Draggable2DState draggable2DState, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, f fVar, f fVar2, boolean z12) {
        return modifier.then(new Draggable2DCompatElement(draggable2DState, z10, mutableInteractionSource, z11, fVar, fVar2, z12));
    }
}

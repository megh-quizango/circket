package androidx.compose.foundation.gestures;

import k9.c;
import k9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {967}, m = "awaitHorizontalDragOrCancellation-rnUCldI")
public final class DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(i9.e<? super DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1> eVar) {
        super(eVar);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m413awaitHorizontalDragOrCancellationrnUCldI(null, 0L, this);
    }
}

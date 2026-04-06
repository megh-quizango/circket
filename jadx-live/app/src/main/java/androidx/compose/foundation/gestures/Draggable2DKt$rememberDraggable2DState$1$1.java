package androidx.compose.foundation.gestures;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Draggable2DKt$rememberDraggable2DState$1$1 extends t implements c {
    final /* synthetic */ State<c> $onDeltaState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Draggable2DKt$rememberDraggable2DState$1$1(State<? extends c> state) {
        super(1);
        this.$onDeltaState = state;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m449invokek4lQ0M(((Offset) obj).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
    public final void m449invokek4lQ0M(long j10) {
        this.$onDeltaState.getValue().invoke(Offset.m3877boximpl(j10));
    }
}

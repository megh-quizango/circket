package androidx.compose.foundation.gestures;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransformableStateKt$rememberTransformableState$1$1 extends t implements f {
    final /* synthetic */ State<f> $lambdaState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TransformableStateKt$rememberTransformableState$1$1(State<? extends f> state) {
        super(3);
        this.$lambdaState = state;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m528invoked4ec7I(((Number) obj).floatValue(), ((Offset) obj2).m3898unboximpl(), ((Number) obj3).floatValue());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final void m528invoked4ec7I(float f, long j10, float f8) {
        this.$lambdaState.getValue().invoke(Float.valueOf(f), Offset.m3877boximpl(j10), Float.valueOf(f8));
    }
}

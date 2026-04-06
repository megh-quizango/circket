package androidx.compose.animation.core;

import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$IntOffsetToVector$1 extends t implements c {
    public static final VectorConvertersKt$IntOffsetToVector$1 INSTANCE = new VectorConvertersKt$IntOffsetToVector$1();

    public VectorConvertersKt$IntOffsetToVector$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m191invokegyyYBs(((IntOffset) obj).m6976unboximpl());
    }

    /* JADX INFO: renamed from: invoke--gyyYBs, reason: not valid java name */
    public final AnimationVector2D m191invokegyyYBs(long j10) {
        return new AnimationVector2D(IntOffset.m6967getXimpl(j10), IntOffset.m6968getYimpl(j10));
    }
}

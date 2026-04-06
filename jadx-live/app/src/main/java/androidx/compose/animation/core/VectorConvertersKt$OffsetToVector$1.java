package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$OffsetToVector$1 extends t implements c {
    public static final VectorConvertersKt$OffsetToVector$1 INSTANCE = new VectorConvertersKt$OffsetToVector$1();

    public VectorConvertersKt$OffsetToVector$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m195invokek4lQ0M(((Offset) obj).m3898unboximpl());
    }

    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
    public final AnimationVector2D m195invokek4lQ0M(long j10) {
        return new AnimationVector2D(Offset.m3888getXimpl(j10), Offset.m3889getYimpl(j10));
    }
}

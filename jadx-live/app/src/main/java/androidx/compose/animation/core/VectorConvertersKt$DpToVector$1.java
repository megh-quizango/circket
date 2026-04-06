package androidx.compose.animation.core;

import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$DpToVector$1 extends t implements c {
    public static final VectorConvertersKt$DpToVector$1 INSTANCE = new VectorConvertersKt$DpToVector$1();

    public VectorConvertersKt$DpToVector$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m189invoke0680j_4(((Dp) obj).m6853unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0680j_4, reason: not valid java name */
    public final AnimationVector1D m189invoke0680j_4(float f) {
        return new AnimationVector1D(f);
    }
}

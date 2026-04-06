package androidx.compose.animation.core;

import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$DpToVector$2 extends t implements c {
    public static final VectorConvertersKt$DpToVector$2 INSTANCE = new VectorConvertersKt$DpToVector$2();

    public VectorConvertersKt$DpToVector$2() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Dp.m6837boximpl(m190invokeu2uoSUM((AnimationVector1D) obj));
    }

    /* JADX INFO: renamed from: invoke-u2uoSUM, reason: not valid java name */
    public final float m190invokeu2uoSUM(AnimationVector1D animationVector1D) {
        return Dp.m6839constructorimpl(animationVector1D.getValue());
    }
}

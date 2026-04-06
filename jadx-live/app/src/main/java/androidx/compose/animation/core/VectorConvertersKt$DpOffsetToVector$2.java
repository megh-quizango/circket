package androidx.compose.animation.core;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpOffset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$DpOffsetToVector$2 extends t implements c {
    public static final VectorConvertersKt$DpOffsetToVector$2 INSTANCE = new VectorConvertersKt$DpOffsetToVector$2();

    public VectorConvertersKt$DpOffsetToVector$2() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return DpOffset.m6894boximpl(m188invokegVRvYmI((AnimationVector2D) obj));
    }

    /* JADX INFO: renamed from: invoke-gVRvYmI, reason: not valid java name */
    public final long m188invokegVRvYmI(AnimationVector2D animationVector2D) {
        return DpKt.m6860DpOffsetYgX7TsA(Dp.m6839constructorimpl(animationVector2D.getV1()), Dp.m6839constructorimpl(animationVector2D.getV2()));
    }
}

package androidx.compose.animation.core;

import androidx.compose.ui.unit.DpOffset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$DpOffsetToVector$1 extends t implements c {
    public static final VectorConvertersKt$DpOffsetToVector$1 INSTANCE = new VectorConvertersKt$DpOffsetToVector$1();

    public VectorConvertersKt$DpOffsetToVector$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m187invokejoFl9I(((DpOffset) obj).m6908unboximpl());
    }

    /* JADX INFO: renamed from: invoke-jo-Fl9I, reason: not valid java name */
    public final AnimationVector2D m187invokejoFl9I(long j10) {
        return new AnimationVector2D(DpOffset.m6900getXD9Ej5fM(j10), DpOffset.m6902getYD9Ej5fM(j10));
    }
}

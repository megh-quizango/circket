package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Size;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorConvertersKt$SizeToVector$1 extends t implements c {
    public static final VectorConvertersKt$SizeToVector$1 INSTANCE = new VectorConvertersKt$SizeToVector$1();

    public VectorConvertersKt$SizeToVector$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m197invokeuvyYCjk(((Size) obj).m3962unboximpl());
    }

    /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
    public final AnimationVector2D m197invokeuvyYCjk(long j10) {
        return new AnimationVector2D(Size.m3957getWidthimpl(j10), Size.m3954getHeightimpl(j10));
    }
}

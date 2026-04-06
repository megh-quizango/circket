package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.ui.graphics.TransformOrigin;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionKt$TransformOriginVectorConverter$1 extends t implements c {
    public static final EnterExitTransitionKt$TransformOriginVectorConverter$1 INSTANCE = new EnterExitTransitionKt$TransformOriginVectorConverter$1();

    public EnterExitTransitionKt$TransformOriginVectorConverter$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m68invoke__ExYCQ(((TransformOrigin) obj).m4538unboximpl());
    }

    /* JADX INFO: renamed from: invoke-__ExYCQ, reason: not valid java name */
    public final AnimationVector2D m68invoke__ExYCQ(long j10) {
        return new AnimationVector2D(TransformOrigin.m4534getPivotFractionXimpl(j10), TransformOrigin.m4535getPivotFractionYimpl(j10));
    }
}

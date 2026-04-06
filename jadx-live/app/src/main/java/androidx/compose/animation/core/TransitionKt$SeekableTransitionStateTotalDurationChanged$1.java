package androidx.compose.animation.core;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$SeekableTransitionStateTotalDurationChanged$1 extends t implements c {
    public static final TransitionKt$SeekableTransitionStateTotalDurationChanged$1 INSTANCE = new TransitionKt$SeekableTransitionStateTotalDurationChanged$1();

    public TransitionKt$SeekableTransitionStateTotalDurationChanged$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SeekableTransitionState<?>) obj);
        return r0.f1833a;
    }

    public final void invoke(SeekableTransitionState<?> seekableTransitionState) {
        seekableTransitionState.onTotalDurationChanged$animation_core_release();
    }
}

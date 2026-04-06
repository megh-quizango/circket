package androidx.compose.animation;

import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedContentKt$AnimatedContent$6$1$3$1 extends t implements c {
    final /* synthetic */ S $stateForContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedContentKt$AnimatedContent$6$1$3$1(S s10) {
        super(1);
        this.$stateForContent = s10;
    }

    @Override // s9.c
    public final Boolean invoke(S s10) {
        return Boolean.valueOf(s.b(s10, this.$stateForContent));
    }
}

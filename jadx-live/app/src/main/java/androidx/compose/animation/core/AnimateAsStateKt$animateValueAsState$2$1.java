package androidx.compose.animation.core;

import d9.r0;
import ga.h;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimateAsStateKt$animateValueAsState$2$1 extends t implements s9.a {
    final /* synthetic */ h $channel;
    final /* synthetic */ T $targetValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateAsStateKt$animateValueAsState$2$1(h hVar, T t2) {
        super(0);
        this.$channel = hVar;
        this.$targetValue = t2;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m130invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m130invoke() {
        this.$channel.h(this.$targetValue);
    }
}

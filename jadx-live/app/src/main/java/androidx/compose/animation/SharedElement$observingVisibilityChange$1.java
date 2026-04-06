package androidx.compose.animation;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SharedElement$observingVisibilityChange$1 extends t implements s9.a {
    final /* synthetic */ SharedElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedElement$observingVisibilityChange$1(SharedElement sharedElement) {
        super(0);
        this.this$0 = sharedElement;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m97invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m97invoke() {
        this.this$0.hasVisibleContent();
    }
}

package androidx.compose.ui.viewinterop;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewFactoryHolder$releaseBlock$1 extends t implements s9.a {
    final /* synthetic */ ViewFactoryHolder<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewFactoryHolder$releaseBlock$1(ViewFactoryHolder<T> viewFactoryHolder) {
        super(0);
        this.this$0 = viewFactoryHolder;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m7095invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m7095invoke() {
        this.this$0.getReleaseBlock().invoke(((ViewFactoryHolder) this.this$0).typedView);
        this.this$0.unregisterSaveStateProvider();
    }
}

package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$2$1 extends t implements s9.a {
    final /* synthetic */ AccessibilityManager $accessibilityManager;
    final /* synthetic */ Listener $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$2$1(Listener listener, AccessibilityManager accessibilityManager) {
        super(0);
        this.$listener = listener;
        this.$accessibilityManager = accessibilityManager;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m2657invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m2657invoke() {
        this.$listener.unregister(this.$accessibilityManager);
    }
}

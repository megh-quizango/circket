package androidx.compose.material3;

import androidx.compose.ui.focus.FocusRequester;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1 extends t implements s9.a {
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ FocusRequester $focusRequester;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1(boolean z10, FocusRequester focusRequester) {
        super(0);
        this.$expanded = z10;
        this.$focusRequester = focusRequester;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1842invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1842invoke() {
        if (this.$expanded) {
            this.$focusRequester.requestFocus();
        }
    }
}

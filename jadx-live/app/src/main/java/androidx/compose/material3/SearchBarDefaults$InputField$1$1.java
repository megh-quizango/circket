package androidx.compose.material3;

import androidx.compose.ui.focus.FocusState;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarDefaults$InputField$1$1 extends t implements s9.c {
    final /* synthetic */ s9.c $onExpandedChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarDefaults$InputField$1$1(s9.c cVar) {
        super(1);
        this.$onExpandedChange = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FocusState) obj);
        return r0.f1833a;
    }

    public final void invoke(FocusState focusState) {
        if (focusState.isFocused()) {
            this.$onExpandedChange.invoke(Boolean.TRUE);
        }
    }
}

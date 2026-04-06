package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusPropertiesKt {

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusPropertiesKt$toUsingEnterExitScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ c $this_toUsingEnterExitScope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar) {
            super(1);
            this.$this_toUsingEnterExitScope = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FocusEnterExitScope) obj);
            return r0.f1833a;
        }

        public final void invoke(FocusEnterExitScope focusEnterExitScope) {
            FocusRequester focusRequester = (FocusRequester) this.$this_toUsingEnterExitScope.invoke(FocusDirection.m3761boximpl(focusEnterExitScope.mo3760getRequestedFocusDirectiondhqQ8s()));
            FocusRequester.Companion companion = FocusRequester.Companion;
            if (focusRequester == companion.getCancel()) {
                focusEnterExitScope.cancelFocusChange();
            } else if (focusRequester != companion.getDefault()) {
                FocusRequester.m3793requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
            }
        }
    }

    public static final Modifier focusProperties(Modifier modifier, c cVar) {
        return modifier.then(new FocusPropertiesElement(new FocusPropertiesKt$sam$androidx_compose_ui_focus_FocusPropertiesScope$0(cVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c toUsingEnterExitScope(c cVar) {
        return new AnonymousClass1(cVar);
    }
}

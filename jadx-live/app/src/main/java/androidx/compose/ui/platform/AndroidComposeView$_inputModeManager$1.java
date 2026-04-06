package androidx.compose.ui.platform;

import androidx.compose.ui.input.InputMode;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$_inputModeManager$1 extends t implements s9.c {
    final /* synthetic */ AndroidComposeView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$_inputModeManager$1(AndroidComposeView androidComposeView) {
        super(1);
        this.this$0 = androidComposeView;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m5964invokeiuPiT84(((InputMode) obj).m4937unboximpl());
    }

    /* JADX INFO: renamed from: invoke-iuPiT84, reason: not valid java name */
    public final Boolean m5964invokeiuPiT84(int i10) {
        InputMode.Companion companion = InputMode.Companion;
        return Boolean.valueOf(InputMode.m4934equalsimpl0(i10, companion.m4939getTouchaOaMEAU()) ? this.this$0.isInTouchMode() : InputMode.m4934equalsimpl0(i10, companion.m4938getKeyboardaOaMEAU()) ? this.this$0.isInTouchMode() ? this.this$0.requestFocusFromTouch() : true : false);
    }
}

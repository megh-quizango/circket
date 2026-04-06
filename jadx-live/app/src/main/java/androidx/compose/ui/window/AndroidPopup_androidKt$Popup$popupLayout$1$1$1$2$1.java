package androidx.compose.ui.window;

import androidx.compose.ui.unit.IntSize;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1 extends t implements c {
    final /* synthetic */ PopupLayout $this_apply;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1(PopupLayout popupLayout) {
        super(1);
        this.$this_apply = popupLayout;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m7102invokeozmzZPI(((IntSize) obj).m7014unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
    public final void m7102invokeozmzZPI(long j10) {
        this.$this_apply.m7105setPopupContentSizefhxjrPA(IntSize.m7002boximpl(j10));
        this.$this_apply.updatePosition();
    }
}

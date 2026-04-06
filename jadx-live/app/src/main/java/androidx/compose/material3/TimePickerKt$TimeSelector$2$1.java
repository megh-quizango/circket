package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$TimeSelector$2$1 extends t implements s9.a {
    final /* synthetic */ int $selection;
    final /* synthetic */ TimePickerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimeSelector$2$1(int i10, TimePickerState timePickerState) {
        super(0);
        this.$selection = i10;
        this.$state = timePickerState;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m2501invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m2501invoke() {
        if (TimePickerSelectionMode.m2514equalsimpl0(this.$selection, this.$state.mo1494getSelectionyecRtBI())) {
            return;
        }
        this.$state.mo1495setSelection6_8s6DQ(this.$selection);
    }
}

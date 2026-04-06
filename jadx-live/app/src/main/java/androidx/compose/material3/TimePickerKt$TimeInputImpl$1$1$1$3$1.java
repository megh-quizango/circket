package androidx.compose.material3;

import androidx.compose.foundation.text.KeyboardActionScope;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$TimeInputImpl$1$1$1$3$1 extends t implements s9.c {
    final /* synthetic */ TimePickerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$TimeInputImpl$1$1$1$3$1(TimePickerState timePickerState) {
        super(1);
        this.$state = timePickerState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((KeyboardActionScope) obj);
        return r0.f1833a;
    }

    public final void invoke(KeyboardActionScope keyboardActionScope) {
        this.$state.mo1495setSelection6_8s6DQ(TimePickerSelectionMode.Companion.m2519getMinuteyecRtBI());
    }
}

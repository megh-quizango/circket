package androidx.compose.material3;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$rememberTimePickerState$state$1$1 extends t implements s9.a {
    final /* synthetic */ int $initialHour;
    final /* synthetic */ int $initialMinute;
    final /* synthetic */ boolean $is24Hour;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$rememberTimePickerState$state$1$1(int i10, int i11, boolean z10) {
        super(0);
        this.$initialHour = i10;
        this.$initialMinute = i11;
        this.$is24Hour = z10;
    }

    @Override // s9.a
    public final TimePickerStateImpl invoke() {
        return new TimePickerStateImpl(this.$initialHour, this.$initialMinute, this.$is24Hour);
    }
}
